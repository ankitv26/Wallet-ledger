package com.ankit.wallet.controller;

import com.ankit.wallet.dto.transaction.SendRequest;
import com.ankit.wallet.dto.transaction.SendResponse;
import com.ankit.wallet.dto.transaction.WalletResponse;
import com.ankit.wallet.dto.wallte.TopUpRequest;
import com.ankit.wallet.dto.wallte.TopUpResponse;
import com.ankit.wallet.service.WalletService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/wallets")
@RequiredArgsConstructor
public class WalletController {

    private final WalletService service;

    @PostMapping("/send-money")
    public ResponseEntity<SendResponse> send(@Valid @RequestBody SendRequest request) {
        return ResponseEntity.status(HttpStatus.OK).body(service.send(request));
    }

    @PostMapping
    public ResponseEntity<TopUpResponse> addBalance(@Valid @RequestBody TopUpRequest request) {
        return ResponseEntity.ok(service.addBalance(request));
    }

    @GetMapping
    public ResponseEntity<List<WalletResponse>> getAllWallets() {
        return ResponseEntity.ok(service.getAllWallets());
    }

    @GetMapping("/{id}")
    public ResponseEntity<WalletResponse> getWalletById(@PathVariable Long id){
        return ResponseEntity.ok(service.getWalletById(id));
    }

    @GetMapping("/{id}/balance")
    public ResponseEntity<WalletResponse> getCurrentBalance(@PathVariable Long id){
        return ResponseEntity.ok(service.getCurrentBalance(id));
    }


}
