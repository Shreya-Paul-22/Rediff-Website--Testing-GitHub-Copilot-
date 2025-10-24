Feature: Validate Gainers page and display table details
  
  @Module1
  Scenario Outline: Display total rows and nth row details from the table
    Given I navigate to the Rediff Money homepage
    When I click on Gainers
    And I select Daily and Group B
    Then I validate the page URL contains gainers/groupb
    And I display the total number of rows in the table
    And I display the details of row "<RowNumber>"
 
    Examples:
      | RowNumber |
      | 4         |
      | 1         |
      | 2         |
      | 6         |
      
      
 @Module2
  Scenario: Fill registration form and validate error message
    Given I navigate to the Rediff1 homepage
    When I click on the Create account link
    And I fill the registration form with valid details
    And I manually enter the captcha
    Then I validate the error message displayed
    
    
@Module3
Scenario: Search and validate news on Rediff
    Given I navigate to the Rediff homepage
    When I click on the Business section
    And I click on the first news link
    Then I search for Auto retail sales rose 6% in FY25 on the navigated page
    And I validate the page with logo, URL, or image