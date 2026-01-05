Feature: VAT Talent contactpage UI Validation
#
  Scenario: Validate the presence of main elements on VAT Talent homepage
    Given I launch the browser and open the VAT Talent homepage
    Given I launch the browser and open the VAT Talent contactpage
      And the top navigation should contain:
      | Find a Job  |
      | Hire Talent |
      | About       |
      | Insights    |
    
      #
     Scenario: Validate the presence and content of the banner section
     Given I launch the browser and open the VAT Talent homepage
    Given I launch the browser and open the VAT Talent contactpage
    Then I should see a banner with heading "Let’s Talk"
   And I should see the following message:
      """
We’d love to hear from you. Whether you're ready to submit a resume, post a role, or simply want to ask a question — our team is here to support you.
      """
  #Scenario: Verify all form fields and labels are displayed
    #Given I launch the browser and open the VAT Talent homepage
    #Given I launch the browser and open the VAT Talent contactpage
    #
    #Then I should see the heading "Looking to hire or get hired? Let’s talk"
    #And the form should contain a text field for "Full Name"
    #And the form should contain a required text field for "Email"
    #And the form should contain a text field for "Phone"
    #And the form should contain a required dropdown for "Subject"
    #And the form should contain a required textarea for "Message"
    #And there should be a checkbox for "Privacy Policy agreement"
    #And there should be a checkbox for "Verify you are a human"
    #And the form should have a "Submit" button
#
  # Positive Scenario
  Scenario: Successfully submit the form with valid data
    Given I launch the browser and open the VAT Talent homepage
    Given I launch the browser and open the VAT Talent contactpage
    
  When I fill the contact form with:
  | John Doe                              |
  | john.doe@example.com                  |
  | 9876543210                            |
  | For Job Seekers                       |
  | I would like to post a job opening.   |
  | Privacy Policy                        |
  |I'm not a robot                        |             
  | Submit   |          
                      
Then I should see a confirmation message or success alert
  
  
  
 # Negative Scenarios

Scenario: Submit with empty required fields
Given I launch the browser and open the VAT Talent homepage
    Given I launch the browser and open the VAT Talent contactpage
    
  When I fill the contact form with:
    |   |
    |   |
    |   |
    |   |
    |   |
    |   |
    |   |
    | Submit |
  Then I should see validation messages for:
    | Email              |
    | Subject            |
    | Message            |
    | Privacy Policy     |
    | Human Verification |

Scenario: Submit with invalid email format
Given I launch the browser and open the VAT Talent homepage
    Given I launch the browser and open the VAT Talent contactpage
    
  When I fill the contact form with:
    | John Doe                            |
    | invalid-email                       |
    | 9876543210                          |
    | For Job Seekers                     |
    | I would like to post a job opening. |
    | Privacy Policy                      |
    | I'm not a robot                     |
    | Submit                               |
  Then I should see an error message "Please enter a valid email address"

Scenario: Submit without agreeing to privacy policy
Given I launch the browser and open the VAT Talent homepage
    Given I launch the browser and open the VAT Talent contactpage
    
  When I fill the contact form with:
    | John Doe                            |
    | john.doe@example.com                |
    | 9876543210                          |
    | For Job Seekers                     |
    | I would like to post a job opening. |
    |                                      |
    | I'm not a robot                     |
    | Submit                               |
  Then I should see an error message "You must agree to the privacy policy"

Scenario: Submit without verifying human checkbox
Given I launch the browser and open the VAT Talent homepage
    Given I launch the browser and open the VAT Talent contactpage
    
  When I fill the contact form with:
    | John Doe                            |
    | john.doe@example.com                |
    | 9876543210                          |
    | For Job Seekers                     |
    | I would like to post a job opening. |
    | Privacy Policy                      |
    |                                      |
    | Submit                               |
  Then I should see an error message "Please verify you are a human"
   #
   #Scenario: Verify "Where to Find Us" section is visible
    #Then I should see the heading "Where to Find Us"
#
  #Scenario: Verify office address is displayed correctly
    #Then I should see the company name "Vattalent Pty Ltd"
    #And I should see the address:
      #"""
      #C/- Morris Cohen Glen & Co
      #1198 Toorak Road
      #Camberwell, VIC, 3124
      #Australia
      #"""
#
  #Scenario: Verify contact details are visible
    #Then I should see a phone number "+61420759806"
    #And I should see an email address "rebeesh@vattalent.com"
#
  #Scenario: Verify map is displayed
    #Then a world map or placeholder image should be visible next to the address
  #
    #
     #Scenario: Validate the CTA section
    #Given I launch the browser and open the VAT Talent homepage
    #Then the CTA heading should be "Ready to Take the Next Step?"
    #And the CTA description should contain:
      #"""
      #Whether you’re hiring or job hunting, VAT Talent is here to help you succeed.
      #"""
    #And the CTA buttons should be:
      #| Start Your Job Search |
      #| Request Talent        |
#
  #Scenario: Validate the contact assistance section
    #Then the assistance heading should be "Need assistance?"
    #And a contact button should be visible and clickable
#
  #Scenario: Validate footer navigation links
    #Then the footer should contain the following main links:
      #| Find a Job  |
      #| Hire Talent |
      #| Insights    |
      #| Contact     |
    #And the About section should include:
      #| Our Company   |
      #| Meet Our Team |
      #| Join our Team |
#
  #Scenario: Validate presence of social media icons
    #Then social media icons for the following platforms should be visible:
      #| LinkedIn |
      #| Instagram |
      #| Facebook  |
#
  #Scenario: Validate cultural acknowledgment statement and footer note
    #Then the footer should include a cultural acknowledgment paragraph
    #And a Privacy Policy link should be visible
    #And the footer should display the copyright
    #
    