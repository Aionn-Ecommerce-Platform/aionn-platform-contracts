package com.aionn.contracts;

import com.aionn.contracts.identity.v1.PingRequest;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ContractStubTest {

    @Test
    void generatedIdentityStubIsUsable() {
        PingRequest request = PingRequest.newBuilder().setRequestId("req-1").build();
        assertEquals("req-1", request.getRequestId());
    }
}