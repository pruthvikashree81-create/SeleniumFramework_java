Feature: Validate About Page Sections

  Scenario: Verify About page main heading
    Given I launch the browser and open the VAT Talent homepage
    When I click on about button
    Then I should see the main heading "About VAT Talent—"
    And I should see the subheading "Learn how we deliver transparent, reliable staffing solutions tailored to real people and business needs."
    And I should see the description of "VAT Talent is a specialist recruitment agency focused on the IT industry. Proudly Australian-owned, we connect businesses with highly skilled tech professionals — and support candidates in finding roles that align with their skills, goals, and growth potential. We’re built on trust, powered by smart tools, and driven by people. Our people-first, transparent approach ensures a smooth experience on both sides of the hiring equation."
#
  Scenario: Verify Our Story section
  Given I launch the browser and open the VAT Talent homepage
    When I click on about button
    Given I scroll to the Our Story section
    Then I should see the heading1 "Our Story"
    And I should see the description1 "VAT Talent was founded on a simple belief:"
    And I should see the supporting card "AI-Driven, Human-Powered"
#
  Scenario: Verify Our Mission and What Drives Us section
  Given I launch the browser and open the VAT Talent homepage
    When I click on about button
    Given I scroll to the "Our Mission" section
    Then I should see the heading2 "Our Mission"
    And I should see the description2 "To deliver responsive, transparent, and high-quality recruitment solutions that empower people and organisations to grow with confidence."
    And I should see the subheading2 "What Drives Us"
    #And I should see all driver cards with title and description
      #| Trust             |
      #| Empathy           |
      #| Accountability    |
      #| Innovation        |
      #| Customer-Centricity |
      #| Transparency      |
#
  #Scenario: Verify Meet Our Team section
  #Given I launch the browser and open the VAT Talent homepage
    #When I click on about button
    #Given I scroll to the "Meet Our Team" section
    #Then I should see the heading "Meet Our Team"
    #And I should see the description "Our consultants are more than recruiters..."
    #And I should see a CTA button "Meet Our Team"
#
  #Scenario: Verify Work With Us section
  #Given I launch the browser and open the VAT Talent homepage
    #When I click on about button
    #Given I scroll to the "Work With Us" section
    #Then I should see the heading "Work With Us"
    #And I should see the description "We don’t just build great teams for our clients—we’re building one here too."
    #And I should see a CTA button "Search for Internal Careers"
#
  #Scenario: Verify Ready to Take the Next Step section
  #Given I launch the browser and open the VAT Talent homepage
    #When I click on about button
    #Given I scroll to the "Ready to Take the Next Step?" section
    #Then I should see the heading "Ready to Take the Next Step?"
    #And I should see the description "Whether you’re hiring or job hunting, VAT Talent is here to help you succeed."
    #And I should see CTA buttons
      #| Start Your Job Search |
      #| Request Talent        |
