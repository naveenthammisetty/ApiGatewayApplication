package com.example.ApiGatewayApplication.Controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.client.RestTemplate;

import com.example.ApiGatewayApplication.Model.Movie;
import com.example.ApiGatewayApplication.Model.Rating;
import com.example.ApiGatewayApplication.Model.RatingRequest;

import lombok.extern.slf4j.Slf4j;

@RestController
@Slf4j
@RequestMapping("/ratings")
public class PublicController {
	
	private final RestTemplate restTemplate=new RestTemplate();
	
	@Value("${rating-url}")
	private String ratingServiceUrl;
	
	
	@PostMapping
	public ResponseEntity<Object> addRating(@RequestBody RatingRequest ratingRequest)
	{
		Rating rating;
		try {
			log.info("rating added successfully...");
			rating=restTemplate.postForObject(ratingServiceUrl + "/save", ratingRequest, Rating.class);
			return ResponseEntity.ok(rating);
			}
			catch(HttpStatusCodeException ex)
			{
				log.info("Error while add rating..."+ ex.getMessage());
				return ResponseEntity.status(ex.getStatusCode()).contentType(MediaType.APPLICATION_JSON).body(ex.getResponseBodyAsString());
		
			}
	}
	
	
	@GetMapping("/ping")
	public String ping() {
	    return "Gateway OK";
	}

	
	
		
	

}
