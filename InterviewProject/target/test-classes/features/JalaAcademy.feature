@JalaAcademy_Sanity
Feature: Verify Jala Academy Page

Background: Login to Jala Academy website
 Given User launch "https://magnus.jalatechnologies.com/Account/Login" site
 When User enters "training@jalaacademy.com" as username
 And User enters "jobprogram" as password 
 And User clicks on "lblSignIn" button
 Then User should launch on home page of Jala Academy web site


  Scenario: Verify Creat New Employee feature
    Given User Clicks on Label Employee on Jala Academy home page
    Then User verifies and clicks on create new employee option
    When User enters "Yash" as first name
    And User enters "Sonawane" as last name
    And User enters "YashSonawane@gmail.com" as email ID 
    And User enters "123456789" as mobile Number 
    And User enters "22012002" as DateOfBirth
    And user select gender as male
    And user enter address as "Shivaji Nagar Pune"
    And user selects country
    And user selects city
    And user selects Skill as Automation QA
    And user clicks on Save Button on Create New Employee Page
    
     
