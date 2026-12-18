package com.aionn.contracts;

import com.aionn.contracts.catalog.v1.PricingView;
import com.aionn.contracts.identity.v1.VerifyAccessTokenRequest;
import com.aionn.contracts.ordering.v1.CheckoutQuoteView;
import com.aionn.contracts.payment.v1.InitiatePaymentResponse;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ContractStubTest {

    @Test
    void generatedIdentityStubIsUsable() {
        VerifyAccessTokenRequest request = VerifyAccessTokenRequest.newBuilder().setToken("token-1").build();
        assertEquals("token-1", request.getToken());
    }

    @Test
    void generatedCatalogPricingCarriesListPriceAndRatingFriendlyFields() {
        PricingView pricing = PricingView.newBuilder()
                .setProductId("p-1")
                .setListPriceMinor(120_000)
                .setOriginalPriceMinor(150_000)
                .setPriceMinor(100_000)
                .setCurrency("VND")
                .build();
        assertEquals(120_000, pricing.getListPriceMinor());
        assertEquals(150_000, pricing.getOriginalPriceMinor());
    }

    @Test
    void generatedOrderingAndPaymentStubsAreUsable() {
        CheckoutQuoteView quote = CheckoutQuoteView.newBuilder()
                .setCartId("cart-1")
                .setTotalMinor(250_000)
                .setCurrency("VND")
                .build();
        InitiatePaymentResponse payment = InitiatePaymentResponse.newBuilder()
                .setPaymentId("pay-1")
                .setRequiresAction(true)
                .setContinueUrl("https://stripe.test/continue")
                .build();
        assertEquals(250_000, quote.getTotalMinor());
        assertTrue(payment.getRequiresAction());
    }
}