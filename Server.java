package backend;
import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.*;
import java.net.InetSocketAddress;
import java.nio.file.Files;

public class Server {

    public static void main(String[] args) throws Exception {

        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        server.createContext("/", new MyHandler());

        server.setExecutor(null);
        server.start();

        System.out.println("Server started!");
        System.out.println("Open: http://localhost:8080");
    }
}

class MyHandler implements HttpHandler {

    public void handle(HttpExchange exchange) throws IOException {

        String path = exchange.getRequestURI().getPath();

        if(path.equals("/"))
            path = "/index.html";

       File file = new File("frontend" + path);
        if(!file.exists()){

            String response="404 File Not Found";
            exchange.sendResponseHeaders(404,response.length());
            OutputStream os=exchange.getResponseBody();
            os.write(response.getBytes());
            os.close();
            return;
        }

        byte[] response=Files.readAllBytes(file.toPath());

        exchange.sendResponseHeaders(200,response.length);
        OutputStream os=exchange.getResponseBody();
        os.write(response);
        os.close();
    }
}