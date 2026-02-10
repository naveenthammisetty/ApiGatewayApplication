package com.example.ApiGatewayApplication.Controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.client.RestTemplate;

import com.example.ApiGatewayApplication.Model.Movie;
import com.example.ApiGatewayApplication.Model.MovieRating;
import com.example.ApiGatewayApplication.Model.Rating;

import lombok.extern.slf4j.Slf4j;

@RestController
@Slf4j
@RequestMapping("/movies")
public class AdminController {

	//whenever user wants to send the request or url to particular microservice means we will use this
	private final RestTemplate restTemplate=new RestTemplate();
	
	
	@Value("${movie-url}")
	private String movieServiceUrl;
	
	
	@Value("${rating-url}")
	private String ratingServiceUrl;
	
	
	@PostMapping
	public ResponseEntity<Object> addMovie(@RequestBody Movie movie)
	{
	
		try {
		log.info("movie added successfully...");
		Movie savedMovie=restTemplate.postForObject(movieServiceUrl + "/save", movie, Movie.class);
		return ResponseEntity.ok().body(savedMovie);
		}
		catch(HttpStatusCodeException ex)
		{
			log.info("Movie error came while adding..."+ ex.getMessage());
			return ResponseEntity.status(ex.getStatusCode()).contentType(MediaType.APPLICATION_JSON).body(ex.getResponseBodyAsString());
	
		}
		
	}
	
	
	@PutMapping("/{id}")
	public ResponseEntity<Object> updateMovie(@PathVariable Long id,@RequestBody Movie movie)
	{
	
		try {
		log.info("movie updated successfully..."+ id);
		restTemplate.put(movieServiceUrl + "/" +id, movie);
		return ResponseEntity.ok().build();
		}
		catch(HttpStatusCodeException ex)
		{
			log.info("Movie error came while updating..."+ ex.getMessage());
			return ResponseEntity.status(ex.getStatusCode()).contentType(MediaType.APPLICATION_JSON).body(ex.getResponseBodyAsString());
	
		}
		
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Object> fetchMovieAndRating(@PathVariable Long id)
	{
		Movie movie;
		try {
		movie=restTemplate.getForObject(movieServiceUrl +"/" +id, Movie.class);
		}
		catch(HttpStatusCodeException ex)
		{
			log.info("Movie error came while updating..."+ ex.getMessage());
			return ResponseEntity.status(ex.getStatusCode()).contentType(MediaType.APPLICATION_JSON).body(ex.getResponseBodyAsString());
	
		}
		Rating rating;
		
		try {
		rating=restTemplate.getForObject(ratingServiceUrl +"/" +movie.getName(), Rating.class);
		}
		//Suppose if movie rating no one given and need to give first rating means 
		catch(HttpStatusCodeException ex)
		{
			if(ex.getStatusCode()==HttpStatus.NOT_FOUND)
			{
				rating=new Rating(null,movie.getName(),0.0,0);
			}else
			{
				rating=new Rating(null,movie.getName(),-1.0,-1);
			}
		}catch(Exception e)
		{
			rating=new Rating(null,movie.getName(),-1.0,-1);
		}
		
		
		MovieRating movieRating=new MovieRating();
		movieRating.setMovie(movie);
		movieRating.setRating(rating);	
		
		return ResponseEntity.ok(movieRating);
	}
	
}
