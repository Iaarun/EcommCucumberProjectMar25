Feature: As a user I want to validate the basic ecomm feature of the application

  Scenario: Verify Item in Mobile List Page can be sorted by Name
    Given User navigates to the application HomePage
    Then Validate the HomePage Title "Home page"
    When User click on Mobile Menu
    Then Verify the Mobile Page Title "Mobile"
    When In the list of all Mobile Select SORT By dropdown as "Name"
    Then Verify all the products are sorted by Name