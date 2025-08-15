Feature: Calculator Operations
  As a user
  I want to use a calculator
  So that I can perform basic mathematical operations

  Scenario: Addition of two positive numbers
    Given I have a calculator
    When I add 5.0 and 3.0
    Then the result should be 8.0

  Scenario: Subtraction of two numbers
    Given I have a calculator
    When I subtract 3.0 from 10.0
    Then the result should be 7.0

  Scenario: Multiplication of two numbers
    Given I have a calculator
    When I multiply 4.0 by 5.0
    Then the result should be 20.0

  Scenario: Division of two numbers
    Given I have a calculator
    When I divide 15.0 by 3.0
    Then the result should be 5.0

  Scenario: Division by zero
    Given I have a calculator
    When I divide 10.0 by 0.0
    Then I should get an arithmetic exception

  Scenario: Invalid operator
    Given I have a calculator
    When I use an invalid operator "%" with operands 5.0 and 2.0
    Then I should get an illegal argument exception

  Scenario Outline: Multiple calculation scenarios
    Given I have a calculator
    When I perform operation "<operator>" with operands <operand1> and <operand2>
    Then the result should be <expected_result>

    Examples:
      | operand1 | operator | operand2 | expected_result |
      | 10.0     | +        | 5.0      | 15.0           |
      | 10.0     | -        | 3.0      | 7.0            |
      | 6.0      | *        | 7.0      | 42.0           |
      | 20.0     | /        | 4.0      | 5.0            |
      | 100.0    | +        | 0.0      | 100.0          |
      | 0.0      | *        | 25.0     | 0.0            |
      | -5.0     | +        | 3.0      | -2.0           |
      | -10.0    | -        | -5.0     | -5.0           |
      | -2.0     | *        | 3.0      | -6.0           |
      | -15.0    | /        | -3.0     | 5.0            |
