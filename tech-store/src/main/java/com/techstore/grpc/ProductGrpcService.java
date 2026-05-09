package com.techstore.grpc;

import com.techstore.model.Product;
import io.grpc.stub.StreamObserver;

public class ProductGrpcService extends ProductServiceGrpc.ProductServiceImplBase {

    @Override
    public void getProductById(ProductRequest request,
                               StreamObserver<ProductResponse> responseObserver) {

        Product product = new Product(
                request.getId(),
                "Laptop",
                1000
        );

        ProductResponse response = ProductResponse.newBuilder()
                .setId(product.getId())
                .setName(product.getName())
                .setPrice(product.getPrice())
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

    @Override
    public void streamProducts(Empty request,
                               StreamObserver<ProductResponse> responseObserver) {

        for (int i = 1; i <= 3; i++) {

            ProductResponse response = ProductResponse.newBuilder()
                    .setId(i)
                    .setName("Product " + i)
                    .setPrice(100 * i)
                    .build();

            responseObserver.onNext(response);
        }

        responseObserver.onCompleted();
    }
}