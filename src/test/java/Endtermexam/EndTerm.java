package Endtermexam;

import static io.restassured.RestAssured.*;

import io.restassured.http.ContentType;

public class EndTerm {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// Read operation here
		
		given()
		.auth().basic("admin","psw234")
		.contentType(ContentType.JSON)
		.when()
		.get("http://localhost:3000/ETPexam")
		.then()
		.statusCode(200)
		.log().all();
		
		// Post Command(Create operation) form here
		given()
		.auth().basic("admin", "psw234")
		.body("{\n"
				+" \"id\": \"2\",\n"
				+" \"title\" : \"ExamETP\""
				+	"}")
			.when()
			.post("http://localhost:3000/ETPexam")
			.then()
			.statusCode(201)
			.log().all();

		// Put command(Update Operation) from here
		given()
		.auth().basic("admin", "psw234")
		.contentType(ContentType.JSON)
		.body("{\n"
				+" \"title\":\"ETPExam\""
				
				+ "}")
		.when()
		.put("http://localhost:3000/ETPexam/2")
		.then()
		.statusCode(200)
		.log().all();
		
		// Delete command from here
		
		given()
		.auth().basic("admin", "psw234")
		.contentType(ContentType.JSON)
		.when()
		.delete("http://localhost:3000/ETPexam/2")
		.then()
		.statusCode(200)
		.log().all();
	}

}
