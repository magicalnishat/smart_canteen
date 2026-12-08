
package com.canteen;

import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpExchange;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class CanteenServer {

    public static void main(String[] args) throws IOException {

        HttpServer server = HttpServer.create(
            new InetSocketAddress(8081), 0
        );

        Path webFolder = Paths.get("src", "com", "canteen", "web")
                      .toAbsolutePath().normalize();
        System.out.println("Website folder: " + webFolder);
System.out.println("Folder exists: " + Files.isDirectory(webFolder));
        // Test API endpoint
        server.createContext("/api/status", exchange -> {

            String response =
                "{\"message\":\"Smart Canteen Java Backend is Running!\"}";

            exchange.getResponseHeaders().set(
                "Content-Type", "application/json; charset=UTF-8"
            );

            byte[] data = response.getBytes("UTF-8");

            exchange.sendResponseHeaders(200, data.length);

            exchange.getResponseBody().write(data);
            exchange.close();
        });

        // Serve website files
        server.createContext("/", exchange -> {

            serveWebsite(exchange, webFolder);

        });

        server.start();

        System.out.println("================================");
        System.out.println(" SMART CANTEEN JAVA SERVER");
        System.out.println("================================");
        System.out.println("Server running at:");
        System.out.println("http://localhost:8081");
        System.out.println("Backend API:");
        System.out.println("http://localhost:8081/api/status");
        System.out.println("Press Stop to shut down the server.");
    }

    private static void serveWebsite(
        HttpExchange exchange, Path webFolder
    ) throws IOException {

        String requestedPath = exchange.getRequestURI().getPath();

        if (requestedPath.equals("/")) {
            requestedPath = "/index.html";
        }

        Path file = webFolder.resolve(
            requestedPath.substring(1)
        ).normalize();

        if (!file.startsWith(webFolder) || !Files.isRegularFile(file)) {
            byte[] error = "404 - Page Not Found".getBytes("UTF-8");

            exchange.sendResponseHeaders(404, error.length);
            exchange.getResponseBody().write(error);
            exchange.close();
            return;
        }

        String contentType = "text/html";

        String fileName = file.toString();

        if (fileName.endsWith(".css")) {
            contentType = "text/css";
        } else if (fileName.endsWith(".js")) {
            contentType = "application/javascript";
        } else if (fileName.endsWith(".png")) {
            contentType = "image/png";
        } else if (fileName.endsWith(".jpg")
                || fileName.endsWith(".jpeg")) {
            contentType = "image/jpeg";
        } else if (fileName.endsWith(".webp")) {
            contentType = "image/webp";
        }

        exchange.getResponseHeaders().set(
            "Content-Type", contentType + "; charset=UTF-8"
        );

        byte[] data = Files.readAllBytes(file);

        exchange.sendResponseHeaders(200, data.length);
        exchange.getResponseBody().write(data);
        exchange.close();
    }
}
