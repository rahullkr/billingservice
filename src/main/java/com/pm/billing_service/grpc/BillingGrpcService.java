package com.pm.billing_service.grpc;

import org.slf4j.LoggerFactory;

import billing.BillingRequest;
import billing.BillingResponse;
import billing.BillingServicesGrpc.BillingServicesImplBase;
import ch.qos.logback.classic.Logger;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;

@GrpcService
public class BillingGrpcService extends BillingServicesImplBase {
    private static final Logger log = (Logger) LoggerFactory.getLogger(BillingGrpcService.class.getName());
    @Override
    public void createBillingAccount(BillingRequest BillingRequest, StreamObserver<BillingResponse> responseObserver) {
        // Implementation for creating a billing account
        log.info("CreateBillingAccount request received: {}", BillingRequest.toString());

        BillingResponse response = BillingResponse.newBuilder()
                .setStatus("Billing account created successfully")
                .setAccountId("12345") // Example account ID
                .build();
        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}