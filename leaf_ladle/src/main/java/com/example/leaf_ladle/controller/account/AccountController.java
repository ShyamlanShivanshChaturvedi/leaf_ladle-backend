package com.example.leaf_ladle.controller.account;

import com.example.leaf_ladle.dto.account.customer.student.CreateStudentAccountRequestDto;
import com.example.leaf_ladle.dto.account.customer.student.CreateStudentAccountResponseDto;
import com.example.leaf_ladle.service.account.customer.AccountService;
import lombok.Getter;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.management.relation.RoleNotFoundException;

@RestController
@RequestMapping("/account")
public class AccountController {
    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping("/student/register")
    public ResponseEntity<CreateStudentAccountResponseDto> createStudentAccount(@RequestBody@Validated CreateStudentAccountRequestDto accountRequest) throws RoleNotFoundException {
        CreateStudentAccountResponseDto accountResponse = accountService.createStudentAccount(accountRequest);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(accountResponse);
    }

}
