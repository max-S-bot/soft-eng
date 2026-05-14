package io.github.mxz_schwarz.web_server;

import com.sun.net.httpserver.*;
import java.net.InetSocketAddress;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import io.github.mxz_schwarz.parser.*;

class Server {

    private static final java.util.Map<Long, java.util.List<String>> stuff;

    static {
        try {
            stuff = new HashMap<>((java.util.Map<Long, java.util.List<String>>) JSON.parse(Path.of("./stuff.json/")).toStdLibObj());
        } catch (JSONException | ClassCastException e) {
            throw new RuntimeException(e);
        }
    }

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
            var r = Files.readString(Path.of("./index.html/"));
            e.sendResponseHeaders(200, r.length());
            e.getResponseBody().write(r.getBytes());
            e.close();
    }

    private static void handlePost(HttpExchange e) throws java.io.IOException {
        var obj = objify(e.getRequestBody().readAllBytes());
        // write to stuff.json here
        IO.println(obj);
    }

    private static java.util.Map<String, String> objify(byte[] bytes) {
        var map = new HashMap<String, String>();
        var entries = new String(bytes).split("&");
        for (var e : entries) {
            var parts = e.split("=");
            map.put(parts[0], parseURI(parts[1]));
        }
        return java.util.Map.copyOf(map);
    }

    private static String parseURI(String str) {
        var sb = new StringBuilder();
        for (var i = 0; i < str.length(); i++)
            if (str.charAt(i) == '%')
                sb.append(switch(str.substring(++i, 1 + ++i)) {
                    case "21" -> "!";
                    case "23" -> "$";
                    case "24" -> "$";
                    case "26" -> "&";
                    case "27" -> "'";
                    case "28" -> "(";
                    case "29" -> ")";
                    case "2A" -> "*";
                    case "2B" -> "+";
                    case "2C" -> ",";
                    case "2F" -> "/";
                    case "3A" -> ":";
                    case "3B" -> ";";
                    case "3D" -> "=";
                    case "3F" -> "?";
                    case "40" -> "@";
                    case "5B" -> "[";
                    case "5D" -> "]";
                    default -> "";
                });
            else sb.append(str.charAt(i));
        return sb.toString();
    }

}