import static java.nio.charset.StandardCharsets.UTF_8;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.time.Instant;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadLocalRandom;

/**
 * A deliberately unreliable webhook receiver for local testing.
 *
 * <p>Run it with {@code java mock-subscriber/MockSubscriber.java [port]} (default port 9090). Any
 * path works. About 30% of requests get HTTP 500, and about 10% are held for 10 seconds before
 * getting HTTP 200. Every request is printed with its signature header and body.
 */
public class MockSubscriber {

  private static final double SLOW_RATE = 0.10;
  private static final double FAILURE_RATE = 0.30;
  private static final long SLOW_RESPONSE_MILLIS = 10_000;

  public static void main(String[] args) throws IOException {
    int port = args.length > 0 ? Integer.parseInt(args[0]) : 9090;
    HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);
    server.setExecutor(Executors.newFixedThreadPool(16));
    server.createContext("/", MockSubscriber::handle);
    server.start();
    System.out.printf("Mock subscriber listening on http://localhost:%d/%n", port);
  }

  private static void handle(HttpExchange exchange) throws IOException {
    byte[] body = exchange.getRequestBody().readAllBytes();
    String signature = exchange.getRequestHeaders().getFirst("X-Hookline-Signature");
    double roll = ThreadLocalRandom.current().nextDouble();

    int status = 200;
    if (roll < SLOW_RATE) {
      sleep(SLOW_RESPONSE_MILLIS);
    } else if (roll < SLOW_RATE + FAILURE_RATE) {
      status = 500;
    }

    System.out.printf(
        "%s %s %s -> %d%n  signature: %s%n  body: %s%n",
        Instant.now(),
        exchange.getRequestMethod(),
        exchange.getRequestURI(),
        status,
        signature,
        new String(body, UTF_8));
    exchange.sendResponseHeaders(status, -1);
    exchange.close();
  }

  private static void sleep(long millis) {
    try {
      Thread.sleep(millis);
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
    }
  }
}
