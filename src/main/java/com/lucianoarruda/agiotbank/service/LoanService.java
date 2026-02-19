package com.lucianoarruda.agiotbank.service;

import com.lucianoarruda.agiotbank.domain.Loan;
import com.lucianoarruda.agiotbank.domain.LoanType;
import com.lucianoarruda.agiotbank.dto.CostumerLoanRequest;
import com.lucianoarruda.agiotbank.dto.CostumerLoanResponse;
import com.lucianoarruda.agiotbank.dto.LoanResponse;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class LoanService {

    public CostumerLoanResponse checkLoanAvailability(CostumerLoanRequest loanRequest){

        var costumer = loanRequest.costumer();
        var loan = new Loan(costumer);

        List<LoanResponse> loans = new ArrayList<>();

        if(loan.isPersonalLoanAvailable()){
            loans.add(new LoanResponse(LoanType.PERSONAL, loan.getPersonalLoanInterestRate()));
        }

        if(loan.isConsigmentLoanAvailable()){
            loans.add(new LoanResponse(LoanType.CONSIGNMENT, loan.getConsigmentLoanInterestRate()));
        }
        if(loan.isGuaranteedLoanAvailable()){
            loans.add(new LoanResponse(LoanType.GUARANTEED, loan.getGuaranteedLoanInterestRate()));
        }

        return new CostumerLoanResponse(loanRequest.name(), loans);

    }
}
