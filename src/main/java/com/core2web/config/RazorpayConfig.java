package com.core2web.config;

import java.io.InputStream;
import java.util.Properties;

import com.razorpay.RazorpayClient;

public class RazorpayConfig {

    private static final Properties properties =
            new Properties();

    static {

        try {

            InputStream input =
                    RazorpayConfig.class
                            .getClassLoader()
                            .getResourceAsStream(
                                    "razorpay.properties");

            if (input == null) {

                throw new IllegalStateException(
                        "razorpay.properties not found"
                );
            }

            properties.load(input);

            input.close();

        } catch (Exception e) {

            throw new RuntimeException(
                    "Unable to load Razorpay configuration",
                    e
            );
        }
    }

    private RazorpayConfig() {
    }

    public static RazorpayClient getClient()
            throws Exception {

        String keyId =
                getKeyId();

        String keySecret =
                getKeySecret();

        if (keyId == null ||
                keyId.isBlank()) {

            throw new IllegalStateException(
                    "Razorpay Key ID is not configured"
            );
        }

        if (keySecret == null ||
                keySecret.isBlank()) {

            throw new IllegalStateException(
                    "Razorpay Key Secret is not configured"
            );
        }

        return new RazorpayClient(
                keyId,
                keySecret
        );
    }

    public static String getKeyId() {

        return properties.getProperty(
                "razorpay.key.id"
        );
    }

    public static String getKeySecret() {

        return properties.getProperty(
                "razorpay.key.secret"
        );
    }
}