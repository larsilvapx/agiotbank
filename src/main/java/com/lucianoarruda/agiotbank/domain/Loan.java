package com.lucianoarruda.agiotbank.domain;

public class Loan {

    private Costumer costumer;

    public Loan(Costumer costumer) {
        this.costumer = costumer;
    }

    public boolean isPersonalLoanAvailable() {
        return basicLoanAvailable();

    }

    public boolean isConsigmentLoanAvailable() {
        return costumer.isIncomeOrGreatThan(5000.0);

    }

    public boolean isGuaranteedLoanAvailable() {


        return basicLoanAvailable();


    }


    public double getPersonalLoanInterestRate() {
        if (isPersonalLoanAvailable()) {
            return 4.0;
        }
        throw new LoanNotAvailableException();
    }

    public double getGuaranteedLoanInterestRate() {
        if (isGuaranteedLoanAvailable()) {
            return 3.0;
        }
        throw new LoanNotAvailableException();
    }

    public double getConsigmentLoanInterestRate() {
        if (isConsigmentLoanAvailable()) {
            return 2.0;
        }
        throw new LoanNotAvailableException();
    }

    private boolean basicLoanAvailable() {
        if (costumer.isIncomeEqualOrLowerThan(3000.0)) {
            return true;
        }
        return costumer.isIncomeBetween(3000.0, 5000.0)
                && costumer.isAgeLowerThan(30)
                && costumer.isFromLocation("PE");
    }
}
