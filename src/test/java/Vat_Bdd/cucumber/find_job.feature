Feature: VAT Talent find_job page UI Validation
#
  Scenario: Validate the presence of main elements on VAT Talent homepage
    Given I launch the browser and open the VAT Talent homepage
    Given I launch the browser and open the VAT Talent Find a Job
    Then verify the page title
  
Scenario: Search for jobs
 Given I launch the browser and open the VAT Talent homepage
 Given I launch the browser and open the VAT Talent Find a Job
  When I click on Search for Jobs
 
Scenario: View featured jobs
 Given I launch the browser and open the VAT Talent homepage
 Given I launch the browser and open the VAT Talent Find a Job
 
 Then I should see the "Featured Jobs" section
 And I should see job cards with:
    | Job Title                   |
    | Location                    |
    | Job Type                    |
    | Description                 |
#
#Scenario: Navigate through featured jobs carousel
 #Given I launch the browser and open the VAT Talent homepage
  #Given I launch the browser and open the VAT Talent Find a Job
    #
  #Given I am on the job listing page
  #When I click the next arrow on the featured jobs section
  #Then the next set of featured jobs should be displayed
#
Scenario: View job details
 Given I launch the browser and open the VAT Talent homepage
    Given I launch the browser and open the VAT Talent Find a Job
    
   When I click on "Full Stack Developer (React/Node.js)"
  Then I should be navigated to the job detail page 
#
Scenario: Upload resume for job alerts
 Given I launch the browser and open the VAT Talent homepage
    Given I launch the browser and open the VAT Talent Find a Job
    Then verify the cta banner
  When the user clicks on Submit Resume
  Then the user should see the Resume Upload form

  #
  # ---------------- HOW IT WORKS ----------------
#
  Scenario: Verify How It Works section content
  Given I launch the browser and open the VAT Talent homepage
    Given I launch the browser and open the VAT Talent Find a Job
     
      Given I am on the "How It Works" section
    Then I should see the heading "How It Works: Your Path to the Right Tech Role"
    And I should see the description "We make your job search simple, fast, and focused..."
    And I should see all step cards with step number, title, and description
#
  #Scenario: Verify step transitions (auto + manual)
    #Given I am on the "How It Works" section
    #When I wait for the auto-flip interval
    #Then steps should change sequentially from Step 1 to Step 5 and loop back to Step 1
    #When I click the next arrow
    #Then the next step should be displayed
    #When I click the previous arrow
    #Then the previous step should be displayed
    #And manual navigation should pause auto-flipping temporarily
#
  #Scenario: Verify step flip timing
    #Given I am on Step 1
    #When I measure the time for the next automatic step
    #Then the time should match the configured interval ± 1 second
    #And steps should not be skipped during automatic flipping
    #And automatic flipping should continue after page refresh
#
  # ---------------- FAQ ----------------
#
  #Scenario: Verify FAQ expand/collapse functionality
    #Given I am on the "Common FAQs for Candidates" section
    #When I click an FAQ
    #Then it should expand and display the answer
    #When I click another FAQ
    #Then the previous one should collapse and the new one should expand
    #When I click the same FAQ again
    #Then it should collapse
    #And each FAQ should be expandable and collapsible one by one