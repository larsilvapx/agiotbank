package com.lucianoarruda.agiotbank.dto;

import com.lucianoarruda.agiotbank.domain.LoanType;

public record LoanResponse(LoanType loanType, Double interestRate) {
}
