package com.lucianoarruda.agiotbank.domain;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class CostumerTest {

    @Nested
    class isIncomeEqualOrLowerThan{
        @Test
        void shouldBeTrueWhenOrLowerThan(){
            var costumer = new Costumer(25, "123.456.789-00", "Valdick", 5000.0, "PE");
            assertTrue(costumer.isIncomeEqualOrLowerThan(5000.0));

        }
    }

}