package br.com.vitortheof.payflow.service;


import br.com.vitortheof.payflow.dto.AccountRequestDto;
import br.com.vitortheof.payflow.dto.AccountResponseDto;
import br.com.vitortheof.payflow.entity.Account;
import br.com.vitortheof.payflow.exception.AccountNotFoundException;
import br.com.vitortheof.payflow.repository.AccountRepository;
import br.com.vitortheof.payflow.util.AccountNumberGenerator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class AccountService {

    @Autowired
    private AccountRepository accountRepository;


    //Criar Conta
    public AccountResponseDto create(AccountRequestDto dto) {
        Account account = new Account();
        String newAccountNumber = AccountNumberGenerator.generate();

        account.setName(dto.getName());
        account.setBalance(BigDecimal.ZERO);
        account.setAccountNumber(newAccountNumber);

        Account newAccount = accountRepository.save(account);

        return new AccountResponseDto(
                newAccount.getId(),
                newAccount.getName(),
                newAccount.getAccountNumber(),
                newAccount.getBalance()
        );
    }

    //Buscar por ID
    public AccountResponseDto findById(Long id) {
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new AccountNotFoundException("Conta não encontrada para o ID: " + id));

        return new AccountResponseDto(
                account.getId(),
                account.getName(),
                account.getAccountNumber(),
                account.getBalance()
        );
    }

    //Listar todas as contas
    public List<AccountResponseDto> findAll(){
        List<Account> accounts = accountRepository.findAll();

        return accounts.stream()
                .map(account -> new AccountResponseDto(
                        account.getId(),
                        account.getName(),
                        account.getAccountNumber(),
                        account.getBalance()
                ))
                .toList();
    }

    //Atualizar dados da conta
    public AccountResponseDto update(Long id, AccountRequestDto dto) {
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new AccountNotFoundException("Conta não encontrada para o ID: " + id));

        account.setName(dto.getName());
        Account updatedAccount = accountRepository.save(account);

        return new AccountResponseDto(
                updatedAccount.getId(),
                updatedAccount.getName(),
                updatedAccount.getAccountNumber(),
                updatedAccount.getBalance()
        );
    }

    //Deletar conta
    public void delete(Long id) {
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new AccountNotFoundException("Conta não encontrada para o ID: " + id));

        accountRepository.delete(account);
    }



}
