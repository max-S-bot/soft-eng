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
    private static final Map<Str, String> users = new HashMap<>();

    
    static { 
        try { 
            stuff = new ArrayList<>((List<Arr<Str>>) (List) JSON.parse(Path.of("./stuff.json/")).toList());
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
        if (isPost) handlePost(e);
        else sendPage(e, startHTML);
    }

    private static void sendPage(HttpExchange e, byte[] html) throws IOException {
        e.getResponseHeaders().add("content-type", "text/html");
        e.sendResponseHeaders(200, html.length);
        e.getResponseBody().write(html);
        e.close();
    }

    private static void handlePost(HttpExchange e) throws IOException {
        var form = new String(e.getRequestBody().readAllBytes()).split("=");
        var tuple = List.of(new Str(parseURI(form[0])), new Str(parseURI(form[1])));
        stuff.add(new Arr<Str>(tuple));
        if (!users.containsKey(tuple.get(0)))
            users.put(tuple.get(0), htmlForName(tuple.get(0).toStr()));
        Files.writeString(Path.of("messages.json"), JSON.stringify(new Arr<Arr<Str>>(stuff)));
        sendPage(e, htmlWithContent(users.get(tuple.get(0))));
    }

}