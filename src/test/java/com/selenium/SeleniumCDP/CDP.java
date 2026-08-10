
/*
 	What is chromeDevTools?
 	chromeDevTools is a set of web developer tools build directly into the Google chrome browser.
 	
 	What is chromeDevTools Protocol 
 	1. Set of API's to access, manipulate and perform actions on chromeDevTools.
 	2. Selenium 4 introduce powerful commands which are wrapper around CDP domains to grant access to chromeDevTools directly
 	   from your automated test.
 	3. 
 	
 	Architecture
 	1. CDP exposes multilple methods
 	2. Selenium 4 has multiple methods/custom methods which are wrapper around these CDP methods.
 	3. Selenium internally calls CDP methods
 	4. CDP will access, manipulate and perform actions on the Dev tools by executing CDP methods over different domain.
 	
 	
 
 */



