Feature: Hero section on VAT Talent homepage

  Scenario: Verify hero heading and description
    Given I launch the browser and open the VAT Talent homepage
     When I navigate to the job listings page via URL
    Then I should see the hero heading "Your Next Role Starts Here"
    And I should see the hero description "Find roles in cloud, data, AI, development, and more — matched to your skills and career goals. Search, apply, or upload your resume to get started."
#
  Scenario: Verify hero image is displayed
Given I launch the browser and open the VAT Talent homepage
     When I navigate to the job listings page via URL
       Then I should see the hero image on the homepage
#
    #
    #Scenario: Verify job search filters are visible
   #Given I launch the browser and open the VAT Talent homepage
     #When I navigate to the job listings page via URL
      #
    #Then I should see a search input for "Job Title"
    #And I should see a dropdown for "Location"
    #And I should see a dropdown for "Employment Type"
    #And I should see a dropdown for "Experience Level"
#
  Scenario: Verify job search functionality
    Given I launch the browser and open the VAT Talent homepage
      When I navigate to the job listings page via URL
   When I enter "Cloud Engineer" in the Job Title search
    And I should see all locations in the dropdown
  | Victoria                     |
  | New South Wales              |
  | Queensland                   |
  | South Australia              |
  | Western Australia            |
  | Tasmania                     |
  | Australian Capital Territory |
  | Northern Territory           |
  
  
  And I select the following locations:
    | Victoria        |
    | Queensland      |
    | Tasmania        |
    Then I should see job cards for the selected locations
    And I fetch the job card details
  
  
  
  
   
    #
    #
    Scenario: Verify job cards are displayed
    Given I launch the browser and open the VAT Talent homepage
      When I navigate to the job listings page via URL
    Then I should see at least 1 job card
     And I fetch the job card details
     Then verify the apply button navigation
     Then verify the page navigation
     
      #form validation
 
  When I fill in the application form with the following details:
    | Field                       | Value                                  |
    | Full Name                   | John Doe                               |
    | Email                       | john.doe@example.com                   |
    | Phone                       | 9876543210                             |
    | State/Region                | New South Wales                        |
    | Working Rights/Visa Status  | Australian Citizen                     |
    | Resume                      | resume.pdf                             |
    | Cover Letter                | coverletter.pdf                        |
    | Message                     | Looking forward to joining your team   |
    | Privacy Policy Consent      | true                                   |
  And I click on the Submit button
  Then I should see a success message confirming my application submission

   
#
 
  
     #Scenario: Verify CTA section is visible
    #Given I launch the browser and open the VAT Talent homepage
       #When I navigate to the job listings page via URL
    #Then I should see the section heading "Ready to Take the Next Step?"
    #And I should see two buttons "Start Your Job Search" and "Request Talent"
#
  #Scenario: Verify Start Your Job Search button
    #Given I launch the browser and open the VAT Talent homepage
    #When I click on "Start Your Job Search"
    #Then I should be redirected to the job search page
#
  #Scenario: Verify Request Talent button
    #Given I launch the browser and open the VAT Talent homepage
      #When I navigate to the job listings page via URL
    #When I click on "Request Talent"
    #Then I should be redirected to the talent request form page
    #
    #
     #Scenario: Verify footer contains required links
   #
    #Given I launch the browser and open the VAT Talent homepage
    #When I navigate to the job listings page via URL
    #Then I should see a link "Contact"
    #And I should see a link "Find a Job"
    #And I should see a link "Hire A Talent"
    #And I should see a link "Insights"
    #And I should see a link "Our Company"
    #And I should see a link "Meet Our Team"
    #And I should see a link "Join Our Team"
#
  #Scenario: Verify social media links in footer
    #Given I launch the browser and open the VAT Talent homepage
     #When I navigate to the job listings page via URL
  
    #Then I should see social media icons for LinkedIn, Instagram, and Facebook
    
    
    
    
    
    
    
    
    
    
    
    
    