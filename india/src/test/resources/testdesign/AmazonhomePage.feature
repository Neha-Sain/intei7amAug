Feature: Functional Validation of Amazon home page
  @amazon01
  Scenario: User validation of Search functionality
    Given user navigates to amazon home page
    When User enter the product name "laptop"
    And User click the search button
    Then user verify the title page

    @amazon02
    Scenario: User validation of Search functionality
      Given user navigates to amazon home page
      When User select value from dropdown

  @amazon03
      Scenario: Baby wish list Validation
        Given user navigates to baby wish list page
        Then verifythe baby wishlist title