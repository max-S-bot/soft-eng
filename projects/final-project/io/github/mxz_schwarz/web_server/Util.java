package io.github.mxz_schwarz.web_server;

import java.util.HashMap;
import java.util.Map;
import java.util.List;
import io.github.mxz_schwarz.parser.*;
import static io.github.mxz_schwarz.web_server.Server.*;

class Util {

    private Util() {}
    
    static Map<String, String> objify(byte[] bytes) {
        var map = new HashMap<String, String>();
        var entries = new String(bytes).split("&");
        for (var e : entries) {
            var parts = e.split("=");
            map.put(parseURI(parts[0]), parseURI(parts[1]));
        }
        return Map.copyOf(map);
    }


    static String parseURI(String str) {
        var sb = new StringBuilder();
        for (var i = 0; i < str.length(); i++)
            if (str.charAt(i) == '%')
                sb.append(switch (str.substring(++i, 1 + ++i)) {
                    case "21" -> "!";
                    case "23" -> "#";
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
            else if (str.charAt(i) == '+') sb.append(' ');
            else sb.append(str.charAt(i));
        return sb.toString();
    }

    static String encodeURI(String str) {
        var sb = new StringBuilder();
        for (var i = 0; i < str.length(); i++)
            sb.append(switch (str.charAt(i)) {
                case '!' -> "%21";
                case '#' -> "%23";
                case '$' -> "%24";
                case '&' -> "%26";
                case '\'' -> "%27";
                case '(' -> "%28";
                case ')' -> "%29";
                case '*' -> "%2A";
                case '+' -> "%2B";
                case ',' -> "%2C";
                case '/' -> "%2F";
                case ':' -> "%3A";
                case ';' -> "%3B";
                case '=' -> "%3D";
                case '?' -> "$3F";
                case '@' -> "%40";
                case '[' -> "%5B";
                case ']' -> "%5D";
                case ' ' -> "+";
                default -> str.charAt(i);
            });
        return sb.toString();
    }

    static String htmlForName(String name) {
        return mainHTML.replace("insert name here", name);
    }

    static byte[] htmlWithContent(String html) {
        return html.replace("messages go here", stringify(stuff)).getBytes();
    } 

    private static String stringify(List<Arr<Str>> stuff) {
        return stuff.toString();
    }

}
