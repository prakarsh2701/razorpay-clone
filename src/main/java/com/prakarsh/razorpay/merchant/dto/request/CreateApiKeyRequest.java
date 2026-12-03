package com.prakarsh.razorpay.merchant.dto.request;

import com.prakarsh.razorpay.common.enums.Environment;

public record CreateApiKeyRequest(
        Environment environment
) {
}
