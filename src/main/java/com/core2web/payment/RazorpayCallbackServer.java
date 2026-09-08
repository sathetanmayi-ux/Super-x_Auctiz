package com.core2web.payment;

import com.core2web.controller.PaymentController;
import javafx.application.Platform;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;

public class RazorpayCallbackServer {

    private static HttpServer server;

    private static final Map<String, Consumer<Boolean>> callbacks =
            new ConcurrentHashMap<>();

    public static void start() {

        if (server != null) {
            return;
        }

        try {

            server = HttpServer.create(
                    new InetSocketAddress("127.0.0.1", 8765),
                    0
            );

            server.createContext(
                    "/razorpay-success",
                    RazorpayCallbackServer::handleSuccess
            );

            server.start();

            System.out.println("Razorpay callback server started on port 8765");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void register(
            String orderId,
            Consumer<Boolean> callback) {

        callbacks.put(orderId, callback);
    }

    private static void handleSuccess(HttpExchange exchange) {

        try {

            Map<String, String> params =
                    parseQuery(exchange.getRequestURI().getRawQuery());

            String buyerId =
                    params.get("buyerId");

            String paymentId =
                    params.get("razorpay_payment_id");

            String orderId =
                    params.get("razorpay_order_id");

            String signature =
                    params.get("razorpay_signature");

            if (isBlank(buyerId)
                    || isBlank(paymentId)
                    || isBlank(orderId)
                    || isBlank(signature)) {

                sendResponse(
                        exchange,
                        "Payment response was incomplete."
                );

                return;
            }

            PaymentController paymentController =
                    new PaymentController();

            boolean verified =
                    paymentController.verifyRazorpayPayment(
                            buyerId,
                            orderId,
                            paymentId,
                            signature
                    );

            Consumer<Boolean> callback =
                    callbacks.remove(orderId);

            if (callback != null) {

                Platform.runLater(() ->
                        callback.accept(verified)
                );
            }

            if (verified) {

                sendResponse(
                        exchange,
                        "<html>" +
                        "<body style='font-family:Arial;text-align:center;padding-top:100px'>" +
                        "<h2>Payment Successful</h2>" +
                        "<p>You can return to AUCTIZ now.</p>" +
                        "</body></html>"
                );

            } else {

                sendResponse(
                        exchange,
                        "<html>" +
                        "<body style='font-family:Arial;text-align:center;padding-top:100px'>" +
                        "<h2>Payment Verification Failed</h2>" +
                        "<p>Please return to AUCTIZ.</p>" +
                        "</body></html>"
                );
            }

        } catch (Exception e) {

            e.printStackTrace();

            sendResponse(
                    exchange,
                    "<html>" +
                    "<body style='font-family:Arial;text-align:center;padding-top:100px'>" +
                    "<h2>Something went wrong</h2>" +
                    "<p>Please return to AUCTIZ.</p>" +
                    "</body></html>"
            );
        }
    }

    private static Map<String, String> parseQuery(String query) {

        Map<String, String> params = new HashMap<>();

        if (query == null || query.isEmpty()) {
            return params;
        }

        String[] pairs = query.split("&");

        for (String pair : pairs) {

            String[] keyValue = pair.split("=", 2);

            String key =
                    URLDecoder.decode(
                            keyValue[0],
                            StandardCharsets.UTF_8
                    );

            String value =
                    keyValue.length > 1
                            ? URLDecoder.decode(
                                    keyValue[1],
                                    StandardCharsets.UTF_8
                            )
                            : "";

            params.put(key, value);
        }

        return params;
    }

    private static void sendResponse(
            HttpExchange exchange,
            String response) {

        try {

            byte[] bytes =
                    response.getBytes(StandardCharsets.UTF_8);

            exchange.getResponseHeaders()
                    .set("Content-Type", "text/html; charset=UTF-8");

            exchange.sendResponseHeaders(
                    200,
                    bytes.length
            );

            try (OutputStream output =
                         exchange.getResponseBody()) {

                output.write(bytes);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static boolean isBlank(String value) {

        return value == null || value.trim().isEmpty();
    }
}