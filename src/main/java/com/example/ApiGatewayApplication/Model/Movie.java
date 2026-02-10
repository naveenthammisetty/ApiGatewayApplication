package com.example.ApiGatewayApplication.Model;

import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.ElementCollection;
import lombok.Data;


@Data
public class Movie {
	
	
	private Long id;
	
	private String name;
	
	private String director;
	
	@ElementCollection
	private List<String> actors=new ArrayList<>();
	

}
