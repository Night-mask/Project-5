import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;

public class BookServer {
    static List<String> books = new ArrayList<>();

    public static void main(String[] args) throws IOException {
        books.add("DevOps Handbook");
        books.add("Clean Code");

        HttpServer server = HttpServer.create(new java.net.InetSocketAddress(9090), 0);
        server.createContext("/books", new BookHandler());
        server.setExecutor(null);
        System.out.println("Server started at http://localhost:9090/books");
        server.start();
    }

    static class BookHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {
            StringBuilder response = new StringBuilder();
            for (String book : books) {
                response.append(book).append("\n");
            }
            exchange.sendResponseHeaders(200, response.toString().length());
            OutputStream os = exchange.getResponseBody();
            os.write(response.toString().getBytes());
            os.close();
        }
    }
}

