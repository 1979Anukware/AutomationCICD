@tag
Feature:Purchase the order from Ecommerce website


	Background:
	Given I landed on Ecommerce Page

	@tag2
	Scenario Outline: Positive Test of Submitting the order
	Given Logged in with username <name> and password <password>
	When I add product <productName> to Cart
	And  Checkout <productName>and submit the order
	Then "THANK YOU FOR THE ORDER." message is displayed on Configuration Page
	
	Examples:
	|name              |password      |productName|
	|aappoh16@gmail.com|Zaq12wsx      |ZARA COAT 3|

