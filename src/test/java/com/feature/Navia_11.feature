Feature: Navia11 Online Trading Market Login 


Scenario: Login Navia

Given User Navigate to Navia11
#And User "63748379" Search The UCC and Calculation
#And User "59784853" Search The UCC and Calculation
And User "NM000282" Search The UCC and Calculation
And user navigates to Positions page
And User Check The Todays P&L Value should be calculated correctly
And Current Value should be calculated correctly
And User Check The P&L Value should be calculated correctly
And User Check Used Margin Value should be calculated correctly
And User Check The Todays P&L Value should be calculated correctly









