package com.lucianoarruda.agiotbank.dto;

import java.util.List;

public record CostumerLoanResponse (String costumer, List<LoanResponse> loans){
}
