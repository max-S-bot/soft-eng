    package io.github.mxz_schwarz.web_server;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;
import io.github.mxz_schwarz.parser.*;
import static io.github.mxz_schwarz.web_server.Util.*;

@SuppressWarnings({ "rawtypes", "unchecked" })
class Server {

    private Server() {}

    static final List<Arr<Str>> stuff;
    private static final byte[] startHTML;
    static final String mainHTML;

    static { 
        try { 
            stuff = new ArrayList<>((List<Arr<Str>>) (List) JSON.parse(Path.of("./json/messages.json/")).toList());
            startHTML = Files.readAllBytes(Path.of("./html/start.html/"));
            mainHTML = Files.readString(Path.of("./html/main.html/"));
        } catch (JSONException | IOException e) {
            throw new RuntimeException(e);
        }
    }

    static void main(String... args) throws IOException {
        var server = HttpServer.create(new InetSocketAddress(6000), 0);
        server.createContext("/", Server::handleExchange);
        server.start();
    }

    private static void handleExchange(HttpExchange e) throws IOException {
        var headers = e.getRequestHeaders();
        var cookie = headers.getFirst("Cookie");
        if (headers.containsKey("Hx-request"))
            handleHX(e, cookie);
        else if (cookie != null && cookie.contains("name")) // the second operand of the 'and' doesn't currently do anything, but I think it's better practice to have it there 
            handleRefresh(e, cookie);
        else if (e.getRequestMethod().equals("POST"))
            handleStart(e);
        else sendHTML(e, startHTML);
    }

    private static void sendHTML(HttpExchange e, byte[] html) throws IOException {
        e.getResponseHeaders().add("content-type", "text/html");
        e.sendResponseHeaders(200, html.length);
        e.getResponseBody().write(html);
        e.close();
    }

    private static void handleHX(HttpExchange e, String cookie) throws IOException {
        if (e.getRequestMethod().equals("POST"))
            handleHXPost(e, cookie);
        else 
            sendHTML(e, formatStuff().getBytes());
    }

    private static void handleHXPost(HttpExchange e, String cookie) throws IOException {
        var body = new String(e.getRequestBody().readAllBytes());
        var message = parseURI(body.substring(body.indexOf("message=") + 8));
        var name = cookie.substring(cookie.indexOf("name=") + 5);
        stuff.add(new Arr<>(List.of(new Str(name), new Str(message))));
        Files.writeString(Path.of("./json/messages.json/"), JSON.stringify(new Arr<Arr<Str>>(stuff)));
        sendHTML(e, "<input type=\"text\" name=\"message\" hx-post=\"/\" hx-swap=\"outerHTML\" hx-trigger=\"click from:#send\">".getBytes());
    }

    private static void handleRefresh(HttpExchange e, String cookie) throws IOException {
        sendHTML(e, html(cookie.substring(cookie.indexOf("name=") + 5)));
    }

    private static void handleStart(HttpExchange e) throws IOException {
        var form = objify(e.getRequestBody().readAllBytes());
        e.getResponseHeaders().add("Set-Cookie", "name=" + form.get("name") + ";");
        sendHTML(e, formatStuff().getBytes());
    }

}