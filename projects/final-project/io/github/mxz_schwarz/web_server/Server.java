package io.github.mxz_schwarz.web_server;

import com.sun.net.httpserver.*;
import java.net.InetSocketAddress;

class Server {
    static void main(String... args) throws java.io.IOException {
        var server = HttpServer.create(new InetSocketAddress(6000), 0);
        server.createContext("/", e -> {
            e.getResponseHeaders().add("content-type", "text/html");
            var r = java.nio.file.Files.readString(java.nio.file.Path.of("./index.html/"));
            e.sendResponseHeaders(200, r.length());
            e.getResponseBody().write(r.getBytes());
            e.close();
        });
        server.start();
    }
}