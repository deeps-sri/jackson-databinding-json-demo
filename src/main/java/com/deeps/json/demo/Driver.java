package com.deeps.json.demo;

import java.io.File;

import com.fasterxml.jackson.databind.ObjectMapper;

public class Driver {
   
	public static void main(String[] args) {
	try {
		//create object mapper
		ObjectMapper mapper= new ObjectMapper();
		
		//read JSON file & map/convert to Java POJO
		
		//data/sample-lite.json
		Student s= mapper.readValue(new File("data/sample-full.json"), Student.class);
		
		//print firstname & last name		
		System.out.println(s.getFirstName());
	    System.out.println(s.getLastName());
	    
	    Address a= s.getAddress();
	    System.out.println(a.getCity());
	    System.out.println(a.getCountry());
	    
	    for(String languages:s.getLanguages())
	       System.out.println(languages);
		
	}
	catch(Exception ex) {
		ex.printStackTrace();
	}
	
	}
}
