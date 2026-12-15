package com.prakarsh.razorpay.merchant.mapper;

import com.prakarsh.razorpay.merchant.dto.response.ApiKeyResponse;
import com.prakarsh.razorpay.merchant.entity.ApiKey;

import java.util.List;

public interface ApiKeyMapper {
    List<ApiKeyResponse> toResponseList(List<ApiKey> byMerchantId);
}
