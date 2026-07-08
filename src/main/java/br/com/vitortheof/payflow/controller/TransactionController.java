package br.com.vitortheof.payflow.controller;

import br.com.vitortheof.payflow.dto.TransactionRequestDto;
import br.com.vitortheof.payflow.dto.TransactionStatsResponseDto;
import br.com.vitortheof.payflow.service.TransactionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody TransactionRequestDto dto) {
        transactionService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
    @GetMapping("/stats")
    public ResponseEntity<TransactionStatsResponseDto> getStats(){
        return ResponseEntity.ok().body(transactionService.getStats());
    }

    @DeleteMapping
    public ResponseEntity<?> delete() {
        transactionService.deleteAll();
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

}
