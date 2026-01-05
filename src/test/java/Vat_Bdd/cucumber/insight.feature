Feature: VAT Talent Insight UI Validation
#
  Scenario: Validate the presence of main elements on VAT Talent insightPage
    Given I launch the browser and open the VAT Talent homepage
    Then click on the insight button
    Then need to redirect to insight page 
    #And Verify the page title 
    
    #Search Functionality
   Scenario: User searches blog with valid keyword
   Given I launch the browser and open the VAT Talent homepage
    Then click on the insight button
  #
  #When I enter "Resume" in the search bar
  #Then I should see blog cards related to "Resume"
  #And the search result should not be empty
    #
    #
    #Filter: Single Selection
    Scenario: User applies the 'Career Advice' filter
    Given I launch the browser and open the VAT Talent homepage
     Then click on the insight button
 #
  When I select the "Career Advice" filter
  Then the filtered result should not be empty
  And all blog cards should belong to "Career Advice"
    #
    #
    #Filter: Multiple Selection
   Scenario: User applies multiple filters
   Given I launch the browser and open the VAT Talent homepage
    Then click on the insight button
  When I select "Career Advice" and "Hiring Advice" filters
  Then the filtered result should not be empty1
  And blog cards should belong to either "Career Advice" or "Hiring Advice"
    #
    #
     #Blog Card Display
   Scenario: Each blog card displays required details
   Given I launch the browser and open the VAT Talent homepage
    Then click on the insight button
  Then blog cards should be visible
  And each blog card should have an image, date, category, title, and Read More link
     
     
 #Read More Navigation
 #Scenario: User clicks on "Read More" link
 #Given I launch the browser and open the VAT Talent homepage
  #Then click on the insight button
  #When I click on the "Read More" link of the first blog
  #Then I should be navigated to the full blog detail page
 
 
  #Pagination Navigation
  #Scenario: User navigates to next page of blogs
  #Given I launch the browser and open the VAT Talent homepage
  #Then click on o the insight button
  #When I click on page 2 in the pagination
  #Then I should see a different set of blog cards
  #And the result should not be empty
  #
  #Filters With Pagination
  #Scenario: Filters persist across paginated results
  #Given I launch the browser and open the VAT Talent homepage
  #Then click on o the insight button
  #Given I applied the "Career Advice" filter
  #When I navigate to page 2
  #Then the blog cards on page 2 should also belong to "Career Advice"
  #And the result should not be empty
  