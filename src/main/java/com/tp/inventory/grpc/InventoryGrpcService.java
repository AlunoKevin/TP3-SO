package com.tp.inventory.grpc;

import java.util.List;

import io.grpc.stub.StreamObserver;

import net.devh.boot.grpc.server.service.GrpcService;

import com.tp.inventory.model.Item;
import com.tp.inventory.dto.PurchaseResponse;
import com.tp.inventory.service.InventoryService;

@GrpcService
public class InventoryGrpcService
        extends InventoryServiceGrpc.InventoryServiceImplBase {

    private final InventoryService inventoryService;

    public InventoryGrpcService(
            InventoryService inventoryService) {

        this.inventoryService = inventoryService;
    }

    @Override
    public void listItems(
            Empty request,
            StreamObserver<ItemList> responseObserver) {

        List<Item> items =
                inventoryService.listItems();

        ItemList.Builder builder =
                ItemList.newBuilder();

        for(Item item : items) {

            builder.addItems(
                    ItemReply.newBuilder()
                            .setId(item.getId())
                            .setName(item.getName())
                            .setStock(item.getStock())
                            .build());
        }

        responseObserver.onNext(
                builder.build());

        responseObserver.onCompleted();
    }

    @Override
    public void getItem(
            ItemRequest request,
            StreamObserver<ItemReply> responseObserver) {

        Item item =
                inventoryService.getItem(
                        request.getId());

        if(item == null) {

            responseObserver.onError(
                    new RuntimeException(
                            "Item not found"));

            return;
        }

        responseObserver.onNext(
                ItemReply.newBuilder()
                        .setId(item.getId())
                        .setName(item.getName())
                        .setStock(item.getStock())
                        .build());

        responseObserver.onCompleted();
    }

    @Override
    public void purchase(
            PurchaseRequest request,
            StreamObserver<PurchaseReply> responseObserver) {

        PurchaseResponse result =
                inventoryService.purchase(
                        request.getItemId(),
                        request.getQuantity());

        responseObserver.onNext(
                PurchaseReply.newBuilder()
                        .setSuccess(result.isSuccess())
                        .setRemaining(result.getRemaining())
                        .setMessage(result.getMessage())
                        .build());

        responseObserver.onCompleted();
    }

    @Override
    public void cancel(
            PurchaseRequest request,
            StreamObserver<PurchaseReply> responseObserver) {

        PurchaseResponse result =
                inventoryService.cancel(
                        request.getItemId(),
                        request.getQuantity());

        responseObserver.onNext(
                PurchaseReply.newBuilder()
                        .setSuccess(result.isSuccess())
                        .setRemaining(result.getRemaining())
                        .setMessage(result.getMessage())
                        .build());

        responseObserver.onCompleted();
    }
}