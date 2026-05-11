package io.github.mxz_schwarz.web_server;

import io.github.mxz_schwarz.parser.*;

class HTML {

    private Obj html;
    
    HTML() {
        try {
            html = JSON.parse(java.nio.file.Path.of("index.html"));
        } catch (JSONException je) {

        }
    }

    private static HTML from(String html) {
        return null;
    }

    public String toString() {
        return "";
    }


}
