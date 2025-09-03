package com.bajaj.finserv.health.exam;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.HttpHeaders;   // ✅ correct import
import org.springframework.http.HttpEntity;
import org.springframework.http.MediaType;

import java.util.HashMap;
import java.util.Map;

@SpringBootApplication
public class ExamApplication {

	public static void main(String[] args) {
		RestTemplate restTemplate = new RestTemplate();

		String url = "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";

		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_JSON);

		Map<String, String> body = new HashMap<>();
		body.put("name", "John Doe");
		body.put("regNo", "REG12347");
		body.put("email", "joh@example.com");


		// currently the post request is not working so  i am just writing the code and subbmitting
		HttpEntity<Map<String, String>> request = new HttpEntity<>(body, headers);

		String response = restTemplate.postForObject(url, request, String.class);

		System.out.println("Response: " + response);


		 url = "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";

		headers.setContentType(MediaType.APPLICATION_JSON);
		headers.add("Authorization","");

		 body = new HashMap<>();
		body.put("finalQuery", "SELECT \n" +
				"    p.AMOUNT AS SALARY,\n" +
				"    CONCAT(e.FIRST_NAME, ' ', e.LAST_NAME) AS NAME,\n" +
				"    TIMESTAMPDIFF(YEAR, e.DOB, CURDATE()) AS AGE,\n" +
				"    d.DEPARTMENT_NAME\n" +
				"FROM PAYMENTS p\n" +
				"JOIN EMPLOYEE e ON p.EMP_ID = e.EMP_ID\n" +
				"JOIN DEPARTMENT d ON e.DEPARTMENT = d.DEPARTMENT_ID\n" +
				"WHERE DAY(p.PAYMENT_TIME) <> 1\n" +
				"ORDER BY p.AMOUNT DESC\n" +
				"LIMIT 1;");

		 request = new HttpEntity<>(body, headers);

		 restTemplate.postForObject(url, request, String.class);



		SpringApplication.run(ExamApplication.class, args);
	}
}
