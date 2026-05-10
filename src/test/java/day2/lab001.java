package day2;

import org.testng.annotations.Test;
import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;

public class lab001 {

	@Test
	public void test1() {

		given().when().
		get("https://reqres.in/api/users?page=2"
				).then().assertThat().statusCode(200);

	}

}
