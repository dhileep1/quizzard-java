package com.quizzard;

import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Properties;
import java.util.Random;

public class Main {
    static String q_data = "{}";
    static int p_cnt = 0;
    static int q_code = 0;
    static boolean is_st = false;
    static java.util.List<String> lb = new java.util.ArrayList<>();

    public static void main(String[] args) throws IOException {
        int port = 8080;
        try (InputStream is = Main.class.getClassLoader().getResourceAsStream("application.properties")) {
            if (is != null) {
                Properties prop = new Properties();
                prop.load(is);
                port = Integer.parseInt(prop.getProperty("server.port", "8080"));
            }
        } catch (Exception e) {}

        HttpServer srv = HttpServer.create(new InetSocketAddress(port), 0);
        srv.createContext("/", new StaticHndlr());
        srv.createContext("/api/", new ApiHndlr());
        srv.createContext("/allow", new ApiHndlr());
        srv.setExecutor(null);
        srv.start();
        System.out.println("Server running on port " + port);
    }

    static class ApiHndlr implements HttpHandler {
        @Override
        public void handle(HttpExchange ex) throws IOException {
            String pth = ex.getRequestURI().toString();
            String res = "{}";
            int status = 200;
            
            if (pth.contains("/api/create/")) {
                try (InputStream is = ex.getRequestBody()) {
                    byte[] b = is.readAllBytes();
                    q_data = "{\"data\":" + new String(b) + "}";
                    q_code = 1000 + new Random().nextInt(9000);
                    p_cnt = 0;
                    is_st = false;
                    lb.clear();
                }
                res = "{\"code\": " + q_code + "}";
            } else if (pth.contains("/api/join-quiz/")) {
                try (InputStream is = ex.getRequestBody()) {
                    byte[] b = is.readAllBytes();
                    String body = new String(b);
                    if (q_code != 0 && body.contains(String.valueOf(q_code))) {
                        p_cnt++;
                        res = "{\"status\": \"ok\"}";
                    } else {
                        status = 400;
                        res = "{\"error\": \"invalid code\"}";
                    }
                }
            } else if (pth.contains("/api/data/")) {
                if (!is_st) {
                    status = 400;
                    res = "{\"error\": \"not started\"}";
                } else {
                    res = q_data;
                }
            } else if (pth.contains("refresh") || pth.contains("count")) {
                res = "{\"people\": " + p_cnt + ", \"count\": " + p_cnt + "}";
            } else if (pth.contains("start") || pth.contains("allow")) {
                is_st = true;
                res = "{\"status\": \"started\"}";
            } else if (pth.contains("/api/submit/")) {
                try (InputStream is = ex.getRequestBody()) {
                    byte[] b = is.readAllBytes();
                    lb.add(new String(b));
                    res = "{\"status\": \"ok\"}";
                }
            } else if (pth.contains("/api/leaderboard/")) {
                res = "[" + String.join(",", lb) + "]";
            }

            byte[] b_res = res.getBytes();
            ex.getResponseHeaders().set("Content-Type", "application/json");
            ex.sendResponseHeaders(status, b_res.length);
            try (OutputStream os = ex.getResponseBody()) {
                os.write(b_res);
            }
        }
    }

    static class StaticHndlr implements HttpHandler {
        @Override
        public void handle(HttpExchange ex) throws IOException {
            String pth = ex.getRequestURI().getPath();
            if (pth.equals("/")) pth = "/main.html";
            try {
                Path f_pth = Paths.get("src", "main", "resources", "static", pth.substring(1));
                if (!Files.exists(f_pth)) {
                    String err = "404 Not Found";
                    ex.sendResponseHeaders(404, err.length());
                    try (OutputStream os = ex.getResponseBody()) {
                        os.write(err.getBytes());
                    }
                    return;
                }
                String c_type = "application/octet-stream";
                if (pth.endsWith(".html")) c_type = "text/html";
                else if (pth.endsWith(".css")) c_type = "text/css";
                else if (pth.endsWith(".js")) c_type = "application/javascript";
                else if (pth.endsWith(".png")) c_type = "image/png";
                else if (pth.endsWith(".jpg") || pth.endsWith(".jpeg")) c_type = "image/jpeg";
                
                byte[] b_res = Files.readAllBytes(f_pth);
                ex.getResponseHeaders().set("Content-Type", c_type);
                ex.sendResponseHeaders(200, b_res.length);
                try (OutputStream os = ex.getResponseBody()) {
                    os.write(b_res);
                }
            } catch (Exception e) {
                ex.sendResponseHeaders(500, 0);
                ex.getResponseBody().close();
            }
        }
    }
}
