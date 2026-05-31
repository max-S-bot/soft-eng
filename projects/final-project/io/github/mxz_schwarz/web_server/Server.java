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
        var cookie = e.getRequestHeaders().getFirst("Cookie");
        if (e.getRequestMethod().equals("POST")) 
            handlePost(e);
        else if (cookie != null && cookie.contains("name")) // the second operand of the 'and' doesn't currently do anything, but I think it's better practice to have it there 
            handleRefresh(e, cookie);
        else sendPage(e, startHTML);
    }

    private static void sendPage(HttpExchange e, byte[] html) throws IOException {
        e.getResponseHeaders().add("content-type", "text/html");
        e.sendResponseHeaders(200, html.length);
        e.getResponseBody().write(html);
        e.close();
    }

    private static void handleRefresh(HttpExchange e, String cookie) throws IOException {
        var idx = cookie.indexOf("name=") + 5;
        var name = cookie.substring(idx);
        if (!users.containsKey(name))
            users.put(name, htmlForName(name));
        sendPage(e, htmlWithContent(users.get(name)));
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