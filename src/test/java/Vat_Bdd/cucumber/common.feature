 #Feature: VAT Talent Homepage UI Validation
 #
 #Scenario: Validate the presence of main elements on VAT Talent homepage
    #Given I launch the browser and open the VAT Talent homepage
    #And the top navigation should contain:
      #| Find a Job  |
      #| Hire Talent |
      #| About       |
      #| Insights    |
      #| Contact     |
     #Then the second image should be visible on the homepage
      #
      #Scenario: Validate navigation from header menu items
    #When I click on the "Find a Job" menu item
    #Then I should be navigated to the Find a Job page
#
    #When I click on the "Hire Talent" menu item
    #Then I should be navigated to the Hire Talent page
#
    #When I click on the "About" menu item
    #Then I should be navigated to the About page
#
    #When I click on the "Insights" menu item
    #Then I should be navigated to the Insights page
#
    #When I click on the "Contact" button
    #Then I should be navigated to the Contact page or section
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
    