package com.ankit.wallet.controller;

import com.ankit.wallet.dto.transaction.TransactionResponse;
import com.ankit.wallet.service.TransfersService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/transaction")
@RequiredArgsConstructor
public class TransactionController {

    private final TransfersService service;

    @GetMapping
    public ResponseEntity<List<TransactionResponse>> transactions(){
        return ResponseEntity.ok(service.transactions());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TransactionResponse> transactionsById(@PathVariable Long id){
        return ResponseEntity.ok(service.transactionsById(id));
    }
}
