package com.example.ApiGatewayApplication.Model;

import lombok.Data;

@Data
public class MovieRating {

	private Movie movie;
	
	private Rating rating;
}
