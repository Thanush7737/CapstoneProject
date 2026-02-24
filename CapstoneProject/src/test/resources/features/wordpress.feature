Feature: WordPress Website Validation

Scenario: Validate navigation and search functionality

Given User launches WordPress website
When User mouse hover on Extend and clicks Get WordPress
Then Verify the middle text as "Get WordPress"
When User clicks on Community
And User clicks on Photo Directory
And User searches photo with name "nature"
Then Verify images are displayed