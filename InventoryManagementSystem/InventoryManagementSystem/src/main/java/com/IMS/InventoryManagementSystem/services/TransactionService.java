package com.IMS.InventoryManagementSystem.services;


import com.IMS.InventoryManagementSystem.dtos.Response;
import com.IMS.InventoryManagementSystem.dtos.TransactionRequest;
import com.IMS.InventoryManagementSystem.enums.TransactionStatus;

public interface TransactionService {
    Response purchase(TransactionRequest transactionRequest);

    Response sell(TransactionRequest transactionRequest);

    Response returnToSupplier(TransactionRequest transactionRequest);

    Response getAllTransactions(int page, int size, String filter);

    Response getAllTransactionById(Long id);

    Response getAllTransactionByMonthAndYear(int month, int year);

    Response updateTransactionStatus(Long transactionId, TransactionStatus status);
}