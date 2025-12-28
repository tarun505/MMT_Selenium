Feature: flight booking verification
 
 Scenario: verification of search functionality
 Given user is on makemytrip landing page
 When  user selects departure and destination locations
 And selects date of departure and number of people travelling
 And hits the search button
 Then user should see list of flights available on that date
 
  