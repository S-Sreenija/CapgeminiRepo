Feature: Store login
This feature deals with the login 

Background: 
  Given I navigate to login page

@TC1
Scenario: Login with correct username and correct password

	#Given I navigate to login page
	#And I entered username and password
	When I entered "mercury" and "mercury"
	And I clicked signin button
	Then Itas navigated to the HomePage
	
@TC2
Scenario: Login with correct username and Incorrect password

	#Given I navigate to login page
	#And I entered username and password
	When I entered "mercury" and "mery43cury"
	And I clicked signin button
	Then Itas navigated to the error msg
	
@TC3
Scenario: Using DataTable

	#Given I navigate to login page
	#And I entered username and password
	When I entered folowing
	| username | password |
	| mercury | mercury |
	And I clicked signin button
	Then Itas navigated to the HomePage
	
@TC4	
Scenario Outline: Login with correct username and correct password

	#Given I navigate to login page
	#And I entered username and password
	When I insert "<userName>" and "<passWord>"
	And I clicked signin button
	Then Itas navigated to the HomePage "<expected Result>"
	
	Examples:
	| userName | passWord | expected Result |
	| mercury    | mercury | Login Successfully |
	| mercury    | aaa   | Enter your userName and password correct |
	| bbb   | mercury   | Enter your userName and password correct | 

