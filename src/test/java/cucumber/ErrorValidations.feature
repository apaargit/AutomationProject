@Tag
Feature: Error Validation

  @ErrorValidation
  Scenario Outline: Invalid Login Error Validation
    Given I landed on Ecommrece Page
    When Logged in with username <name> and password <password>
    Then "Incorrect email or password" message is displayed

    Examples:
      | name               | password        |
      | Anshika@gmail.com  | Practice@123456 |

