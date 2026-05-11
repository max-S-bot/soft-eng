package io.github.mxz_schwarz.web_server;

import com.sun.net.httpserver.*;
import java.net.InetSocketAddress;


class Server {
    static void main(String... args) throws java.io.IOException {
        var server = HttpServer.create(new InetSocketAddress(6000), 0);
        var handler = new HttpHandler(){
            @Override
            public void handle(HttpExchange e) {

            }
        };
        server.createContext("/", handler);
        server.start();
    }
}