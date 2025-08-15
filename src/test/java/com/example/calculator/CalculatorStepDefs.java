package com.example.calculator;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import static org.junit.Assert.*;

public class CalculatorStepDefs {
    
    private Calculator calculator;
    private double result;
    private Exception thrownException;
    
    @Given("I have a calculator")
    public void iHaveACalculator() {
        calculator = new Calculator();
        result = 0.0;
        thrownException = null;
    }
    
    @When("I add {double} and {double}")
    public void iAddAnd(double operand1, double operand2) {
        result = calculator.calculate(operand1, "+", operand2);
    }
    
    @When("I subtract {double} from {double}")
    public void iSubtractFrom(double operand2, double operand1) {
        result = calculator.calculate(operand1, "-", operand2);
    }
    
    @When("I multiply {double} by {double}")
    public void iMultiplyBy(double operand1, double operand2) {
        result = calculator.calculate(operand1, "*", operand2);
    }
    
    @When("I divide {double} by {double}")
    public void iDivideBy(double operand1, double operand2) {
        try {
            result = calculator.calculate(operand1, "/", operand2);
        } catch (ArithmeticException e) {
            thrownException = e;
        }
    }
    
    @When("I use an invalid operator {string} with operands {double} and {double}")
    public void iUseAnInvalidOperatorWithOperands(String operator, double operand1, double operand2) {
        try {
            result = calculator.calculate(operand1, operator, operand2);
        } catch (IllegalArgumentException e) {
            thrownException = e;
        }
    }
    
    @When("I perform operation {string} with operands {double} and {double}")
    public void iPerformOperationWithOperands(String operator, double operand1, double operand2) {
        try {
            result = calculator.calculate(operand1, operator, operand2);
        } catch (Exception e) {
            thrownException = e;
        }
    }
    
    @Then("the result should be {double}")
    public void theResultShouldBe(double expectedResult) {
        assertEquals("Result should match expected value", expectedResult, result, 0.001);
    }
    
    @Then("I should get an arithmetic exception")
    public void iShouldGetAnArithmeticException() {
        assertNotNull("Expected ArithmeticException to be thrown", thrownException);
        assertTrue("Exception should be ArithmeticException", 
                  thrownException instanceof ArithmeticException);
        assertEquals("Exception message should indicate division by zero",
                    "Division by zero is not allowed", thrownException.getMessage());
    }
    
    @Then("I should get an illegal argument exception")
    public void iShouldGetAnIllegalArgumentException() {
        assertNotNull("Expected IllegalArgumentException to be thrown", thrownException);
        assertTrue("Exception should be IllegalArgumentException", 
                  thrownException instanceof IllegalArgumentException);
        assertTrue("Exception message should indicate invalid operator",
                  thrownException.getMessage().contains("Invalid operator"));
    }
}
