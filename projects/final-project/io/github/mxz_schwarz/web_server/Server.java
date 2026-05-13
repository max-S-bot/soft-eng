package io.github.mxz_schwarz.web_server;

import com.sun.net.httpserver.*;
import java.net.InetSocketAddress;
import java.util.Map;

class Server {
    static void main(String... args) throws java.io.IOException {
        var server = HttpServer.create(new InetSocketAddress(6000), 0);
        server.createContext("/", Server::handleExchange);
        server.start();
    }

    private static void handleExchange(HttpExchange e) throws java.io.IOException {
        var method = e.getRequestMethod();
        if (method.equals("POST"))
            handlePost(e); 
        sendPage(e);
    }

    private static void sendPage(HttpExchange e) throws java.io.IOException {
            e.getResponseHeaders().add("content-type", "text/html");
            var r = java.nio.file.Files.readString(java.nio.file.Path.of("./index.html/"));
            e.sendResponseHeaders(200, r.length());
            e.getResponseBody().write(r.getBytes());
            e.close();
    }

    private static void handlePost(HttpExchange e) throws java.io.IOException {
        var obj = objify(e.getRequestBody().readAllBytes());
        IO.println(obj);
        // IO.println(e.getRequestHeaders());
    }

    private static Map<String, String> objify(byte[] bytes) {
        var map = new java.util.HashMap<String, String>();
        var entries = new String(bytes).split("&");
        for (var e : entries) {
            var parts = e.split("=");
            map.put(parts[0], parseVal(parts[1]));
        }
        return Map.copyOf(map);
    }

    private static String parseVal(String val) {
        return val.replaceAll("\\+", " ");
    }
}