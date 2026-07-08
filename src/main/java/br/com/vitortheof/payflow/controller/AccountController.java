package br.com.vitortheof.payflow.controller;

import br.com.vitortheof.payflow.dto.AccountRequestDto;
import br.com.vitortheof.payflow.dto.AccountResponseDto;
import br.com.vitortheof.payflow.service.AccountService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    @Autowired
    private AccountService accountService;

    @GetMapping(value = "/{id}")
    public ResponseEntity<AccountResponseDto> findById(@PathVariable Long id) {
        AccountResponseDto accountResponseDto = accountService.findById(id);

        return ResponseEntity.ok(accountResponseDto);

    }

    @GetMapping
    public ResponseEntity<List<AccountResponseDto>> findAll() {
        List<AccountResponseDto> accountResponseDtos = accountService.findAll();

        return ResponseEntity.ok(accountResponseDtos);
    }

    @PostMapping
    public ResponseEntity<AccountResponseDto> create(@Valid @RequestBody AccountRequestDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(accountService.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AccountResponseDto> update(@PathVariable Long id, @Valid @RequestBody AccountRequestDto dto) {
        AccountResponseDto accountResponseDto = accountService.update(id, dto);
        return ResponseEntity.ok(accountResponseDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        accountService.delete(id);
        return ResponseEntity.noContent().build();
    }


}
