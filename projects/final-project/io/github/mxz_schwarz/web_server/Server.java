package io.github.mxz_schwarz.web_server;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;
import java.util.HashMap;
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
    private static final Map<String, String> users = new HashMap<>();

    
    static { 
        try { 
            stuff = new ArrayList<>((List<Arr<Str>>) (List) JSON.parse(Path.of("./messages.json/")).toList());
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
        var isPost = e.getRequestMethod().equals("POST");
        var cookie = e.getRequestHeaders().getFirst("Cookie");
        if (isPost) handlePost(e);
        else if (cookie != null && cookie.contains("name")) // the two operands of the and are currently always equal to each other, but it seems like good practice to keep both
            sendPage(e, htmlWithContent(users.get(cookie.substring(cookie.indexOf("=") + 1, cookie.indexOf(";")))));
        else sendPage(e, startHTML);
    }

    private static void sendPage(HttpExchange e, byte[] html) throws IOException {
        e.getResponseHeaders().add("content-type", "text/html");
        e.sendResponseHeaders(200, html.length);
        e.getResponseBody().write(html);
        e.close();
    }

    private static void handlePost(HttpExchange e) throws IOException {
        var form = objify(e.getRequestBody().readAllBytes());
        if (form.containsKey("start"))
            handleStart(e, form);
        else
            handleMain(form);
        sendPage(e, htmlWithContent(users.get(form.get("name"))));
    }

    private static void handleStart(HttpExchange e, Map<String, String> form) {
        e.getResponseHeaders().add("Set-Cookie", "name=" + form.get("name") + ";");      
        users.put(form.get("name"), htmlForName(form.get("name")));
    }

    private static void handleMain(Map<String, String> form) throws IOException {
        var name = form.get("name");
        stuff.add(new Arr<>(List.of(new Str(name), new Str(form.get(name)))));
        Files.writeString(Path.of("./messages.json/"), JSON.stringify(new Arr<Arr<Str>>(stuff)));
    }

}