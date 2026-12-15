package com.prakarsh.razorpay.merchant.api;

import com.prakarsh.razorpay.common.dto.SettlementBankDetails;

import java.util.List;
import java.util.UUID;

public interface MerchantLookupService {
   // List<WebhookTarget> getActiveConfigsForEvent(UUID merchantId, String eventType);

    List<UUID> listActiveMerchantIds();

    SettlementBankDetails getSettlementBankDetails(UUID merchantId);

}
