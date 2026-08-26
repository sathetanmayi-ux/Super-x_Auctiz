package com.core2web.config;

import com.razorpay.RazorpayClient;

public class RazorpayConfig {

    private static final String KEY_ID =
            "rzp_test_TU8YrwpbhsuSRd";

    private static final String KEY_SECRET =
            "RAaszfJxhBSV6yrAn6UaNWRl";

    private RazorpayConfig() {
    }

    public static RazorpayClient getClient()
            throws Exception {

        return new RazorpayClient(
                KEY_ID,
                KEY_SECRET
        );
    }

    public static String getKeyId() {
        return KEY_ID;
    }
    public static String getKeySecret() {
    return KEY_SECRET;
}
}