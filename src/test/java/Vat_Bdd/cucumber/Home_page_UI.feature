Feature: VAT Talent Homepage UI Validation
#
  Scenario: Validate the presence of main elements on VAT Talent homepage
    Given I launch the browser and open the VAT Talent homepage
    #Then the page title should be "VAT Talent"
    And the main headline should be "Crafting careers, Shaping futures"
    And the subtitle should contain "Connecting skilled IT professionals with growing businesses — across software development, cloud, data, cybersecurity, and more."
    And the top navigation should contain:
      | Find a Job  |
      | Hire Talent |
      | About       |
      | Insights    |
      
      And the contact button should be visible and clickable 
     
      #
      
    
      Scenario: Validate navigation from header menu items
        Given I launch the browser and open the VAT Talent homepage
    #
    #
    When I click on the "Find a Job" link in the top navigation
   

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
    #
  
  Scenario: Validate the 'Find Your Next Opportunity' block
       Given I launch the browser and open the VAT Talent homepage  
    Then the block with title "Find Your Next Opportunity" should be visible
    And it should contain description:
      """
     Browse top IT jobs across cloud, data, AI, development, and more.
Upload your resume and let leading tech employers find you.
      """
    And it should contain a button with text "Find a Job"
    And click the "Find a Job" button functionality
#
  Scenario: Validate the 'Need Skilled Talent?' block
   Given I launch the browser and open the VAT Talent homepage 
    Then the title should be as "Need Skilled Talent? We’ve Got You" should be visible
    And it should contain description as follow:
      """
      Whether you need permanent staff, contract support, or project-based hiring —
      we’ll match you with the right professionals, fast.
      """
    And it should contain a button with text as "Hire Talent"
      And check the functionality "Hire Talent" of button 
   
    #
    
   Scenario: Verify 'Trust VAT Talent' block with icons
   Given I launch the browser and open the VAT Talent homepage  
  Then I should see the section title "Why Employers and Job Seekers Trust VAT Talent"
  And each card should have:
    | Icon Present | Title                            | Description Contains                        |
    | true         | Pre-Vetted, Job-Ready Talent     | technically vetted                          |
    | true         | Fast, Responsive Hiring          | compromising quality                        |
    | true         | Precision Matches, Not Pile-Ups  | relevance over volume                       |
    | true         | People-First Recruitment         | empathy, transparency, and relationships    |

#
  Scenario: Validate all 6 specialist cards are present with content
     Given I launch the browser and open the VAT Talent homepage  
    Then the specialist section should contain 6 cards
    And each card should have a title and description
    And each card should display an image
    And the cards should include the following titles:
      | Data & AI                   |
      | Cloud & Infrastructure      |
      | Full Stack Development      |
      | Low-Code / No-Code Development|
      | Project & Delivery Roles    |
      | Testing & QA                | 
      #
      #
     #Scenario: Validate section title and subtitle
    #Given I launch the browser and open the VAT Talent homepage
    #Then the section title should be "Real Stories. Real Results"
    #And the section subtitle should contain:
      #"""
      #See what our clients and candidates have to say about working with VAT Talent.
      #"""
#
  #Scenario: Validate the testimonial content structure
    #Then a testimonial box should be visible
    #And the testimonial box should contain a title
    #And the testimonial box should contain a paragraph of text
    #And the testimonial box should include a name and designation
#
  #Scenario: Validate navigation arrows in testimonial section
    #Then a left arrow should be visible
    #And a right arrow should be visible
    #
    #
  #Scenario: Validate the section heading and description
    #Given I launch the browser and open the VAT Talent homepage
    #Then the section heading should be "Stay Informed. Hire Smarter. Grow Faster."
    #And the section description should be:
      #"""
      #Get access to expert hiring tips, career advice, salary guides, and market trends
      #"""
#
  #Scenario: Validate all blog cards are present with complete data
    #Then there should be 3 blog cards visible
    #And each blog card should contain:
      #| Date         |
      #| Category     |
      #| Title        |
      #| Description  |
      #| Read More    |
      #| Image        |   
    #
    #
    #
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
    #
    #
    #
    #
    #
    #
    #
    #
    #
    #
    #
    #
    #
    #
    #
    #
    #
    #
    #
    #
    #
    #
    