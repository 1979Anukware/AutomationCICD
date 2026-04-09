@tag
Feature:Error validation

	@ErrorValidation
	Scenario Outline:
	Given I landed on Ecommerce Page
	When  Logged in with username <name> and password <password>
	Then "Incorrect email or password" message is displayed
	
	Examples:
	|name              |password      |
	|aappoh@gmail.com|Zaq12ws     |