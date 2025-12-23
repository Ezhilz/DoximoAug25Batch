Feature: Verifying the facebook page

Scenario: Verifying the facebook login page with invalid credentials

	Given User is on login page
	When User enters the username,password and click login button
	Then User get successmessage
@Arun
	Scenario: Verifying the facebook login page with valid credentials

	Given User is on login page
	When User enters the username,password and click login button
	Then User get successmessage