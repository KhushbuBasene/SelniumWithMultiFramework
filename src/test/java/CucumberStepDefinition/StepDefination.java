package CucumberStepDefinition;

import static io.restassured.RestAssured.given;

import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.testng.Assert;

import io.cucumber.core.internal.com.fasterxml.jackson.databind.JsonNode;
import io.cucumber.core.internal.com.fasterxml.jackson.databind.ObjectMapper;
//import static org.junit.Assert.*;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import pojo.AddPlace;
import pojo.Location;
import CucumberResources.APIResources;
import CucumberResources.TestDataBuild;
import CucumberResources.Utils;
import static org.hamcrest.Matchers.*;

public class StepDefination extends Utils {
	RequestSpecification res;
	ResponseSpecification resspec;
	Response response;
	TestDataBuild data =new TestDataBuild();
	static String AddPlacePayload;
	static String place_id; //will be null if not static


@Given("Add Place Payload with {string}  {string} {string}")
public void add_Place_Payload_with(String name, String language, String address) throws IOException {
	    // Write code here that turns the phrase above into concrete actions
	
		 
		 res=given().spec(requestSpecification())
		.body(data.addPlacePayLoad(name,language,address));
	}

@When("user calls {string} with {string} http request")
public void user_calls_with_http_request(String resource, String method) {
	    // Write code here that turns the phrase above into concrete actions
//constructor will be called with value of resource which you pass
		APIResources resourceAPI=APIResources.valueOf(resource);
		System.out.println(resourceAPI.getResource());
		
		
		resspec =new ResponseSpecBuilder().expectStatusCode(200).expectContentType(ContentType.JSON).build();
		
		if(method.equalsIgnoreCase("POST"))
		 response =res.when().post(resourceAPI.getResource());
		else if(method.equalsIgnoreCase("GET"))
			 response =res.when().get(resourceAPI.getResource());
		
}

	@Then("the API call got success with status code {int}")
	public void the_API_call_got_success_with_status_code(Integer int1) {
	    // Write code here that turns the phrase above into concrete actions
		Assert.assertEquals(response.getStatusCode(),200);
	
	}

	@Then("{string} in response body is {string}")
	public void in_response_body_is(String keyValue, String Expectedvalue) {
	    // Write code here that turns the phrase above into concrete actions
	  
		Assert.assertEquals(getJsonPath(response,keyValue),Expectedvalue);
	}
	
	@Then("verify place_Id created maps to {string} using {string}")
	public void verify_place_Id_created_maps_to_using(String expectedName, String resource) throws IOException {
	
	   // requestSpec
	     place_id=getJsonPath(response,"place_id");
		 res=given().spec(requestSpecification()).queryParam("place_id",place_id);
		 user_calls_with_http_request(resource,"GET");
		  String actualName=getJsonPath(response,"name");
		  Assert.assertEquals(actualName,expectedName);
		 
	    
	}
	

	@Given("DeletePlace Payload")
	public void deleteplace_Payload() throws IOException {
	    // Write code here that turns the phrase above into concrete actions
	   
		res =given().spec(requestSpecification()).body(data.deletePlacePayload(place_id));
	}
	
	
	@Given("Add Place Payload")
	public void add_place_payload_with() throws IOException {
		 
	//	FileReader reader =new FileReader(System.getProperty("user.dir")+"/AddPlacePayload.json");
		AddPlacePayload=new String(Files.readAllBytes(Paths.get("C:\\Khushbu\\API\\APIFramework\\APIFramework\\AddPlacePayload.json")));
		System.out.println("************************"+AddPlacePayload.toString());
		 res=given().spec(requestSpecification())
		.body(AddPlacePayload.toString());
	}
	@When("user {string} http request with {string} resource")
	public void user_http_request_with_resource(String method, String resource) throws IOException {
		
		if(method.equalsIgnoreCase("POST"))
		{
		response=res.when().post(resource);
		}
		if(method.equalsIgnoreCase("GET"))
		{
		res=given().spec(requestSpecification()).queryParam("place_id", place_id);
		response=res.when().get(resource);
		}
	}
	
	@Then("fetch the {string} from the response")
	public void placeid(String key)
	{
		String resp=response.asString();
		JsonPath path=new JsonPath(resp);
		place_id=path.get(key).toString();
		
	}
	
	@Then("the user validate the status, header and field presence")
	public void validation()
	{
		resspec =new ResponseSpecBuilder()
				.expectStatusCode(200)
				.expectContentType(ContentType.JSON)
				.expectBody("accuracy",     		notNullValue())  //for int-->recommended notNullValue()), everyItem(notNullValue()) for array of fields
				.expectBody("name",        			not(blankOrNullString())) // greaterThan(0)) or notNullValue()) for Number
				.expectBody("phone_number", 		not(blankOrNullString()))
				.expectBody("address",      		not(blankOrNullString()))
				.expectBody("types",        		not(blankOrNullString()))
				.expectBody("website",      		not(blankOrNullString()))
				.expectBody("language",     		not(blankOrNullString()))
				.expectBody("location.latitude", 	not(empty()))
				.expectBody("location.longitude", 	not(empty())) //for an Array/List
				.build();
		
		response.then().spec(resspec);
	}
	
	@Then("the user validate the JSON Schema")
	public void schema()
	{
		response.then().body(JsonSchemaValidator.matchesJsonSchemaInClasspath("schemas/GetPlaceSchema.json"));
		//response.then().body(JsonSchemaValidator.matchesJsonSchema("/Selenium/src/main/resources/schemas/GetPlaceSchema.json"));
	}
	
	@Then("validate the Add request and Get response")
	public void Add_request_and_Get_response() throws IOException
	{
		
	/*	Map<String,String> fieldMapping = new HashMap<>();

		fieldMapping.put("name","name");
		fieldMapping.put("address","address");
		fieldMapping.put("language","language");

		fieldMapping.put(
		    "location.latitude",
		    "location.lat");

		fieldMapping.put(
		    "location.longitude",
		    "location.lng");
	
		
		JsonNode expected =
		        new ObjectMapper().readTree(AddPlacePayload);     //AddRequestPayload

		JsonNode actual =
		        new ObjectMapper().readTree(response.asString()); //GetRequestPayload
		
		
		for(Map.Entry<String,String> field
		        : fieldMapping.entrySet()) {

		    compareField(
		    		expected,
		    		actual,
		            field.getKey(),
		            field.getValue());
		}

		Assert.assertEquals(actual, expected); */
		
		JsonPath requestJson =
		        new JsonPath(AddPlacePayload);

		JsonPath responseJson =
		        new JsonPath(response.asString());
		
		Map<String,String> mapping = new HashMap<>();

		mapping.put("name","name");
		mapping.put("address","address");
		mapping.put("language","language");
		mapping.put("phone_number","phone_number");

		mapping.put("location.latitude","location.lat");
		mapping.put("location.longitude","location.lng");
		
		for(Map.Entry<String,String> entry : mapping.entrySet()) {

		    String expected =
		            requestJson.getString(entry.getKey());

		    String actual =
		            responseJson.getString(entry.getValue());

		    Assert.assertEquals(
		            actual,
		            expected,
		            "Mismatch in field: " + entry.getKey());
		}
		
	}


}
