package com.aionn.ucp.commerce.v1;

import io.grpc.MethodDescriptor;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class UcpCommerceContractStubTest {

    @Test
    void generatedServiceExposesTypedMethods() {
        MethodDescriptor<CatalogSearchRequest, CatalogSearchResponse> search =
                UcpCommerceServiceGrpc.getSearchCatalogMethod();
        assertNotNull(search);
        assertEquals("aionn.ucp.commerce.v1.UcpCommerceService/SearchCatalog", search.getFullMethodName());

        assertNotNull(UcpCommerceServiceGrpc.getResolvePricingMethod());
        assertNotNull(UcpCommerceServiceGrpc.getPlaceOrderMethod());
        assertNotNull(UcpCommerceServiceGrpc.getSyncPaymentMethod());
    }

    @Test
    void generatedMessagesPreserveNullableFieldPresence() {
        CatalogSearchRequest request = CatalogSearchRequest.newBuilder()
                .setQuery("laptop")
                .setMinPrice(10.5)
                .build();
        assertTrue(request.hasMinPrice());
        assertEquals(10.5, request.getMinPrice());

        CatalogSearchRequest withoutMax = CatalogSearchRequest.newBuilder().build();
        assertFalse(withoutMax.hasMaxPrice());
    }
}
