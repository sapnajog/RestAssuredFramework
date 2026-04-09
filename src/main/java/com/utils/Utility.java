package com.utils;

import org.apache.commons.lang3.RandomStringUtils;

public class Utility {
	public static int ranNumber = (int)(Math.random()*1000);// to generate random number between 0 and 1000
	public static String generatedString = RandomStringUtils.randomAlphabetic(10); // to generate random string of 5 characters
	public static String baseURL = "https://fakerestapi.azurewebsites.net";
	public static String authorsURL = "/api/v1/Authors";
	public static String contentTypeVal = "application/json";
	public static boolean setCompleted = true;
	public static String requestBody = 
			"{\r\n"
			       + "  \"id\": "+ranNumber+",\r\n"
			       + "  \"idBook\": "+ranNumber+",\r\n"
			       + "  \"firstName\": \"" +generatedString+"\",\r\n"  
			       + "  \"lastName\": \""+generatedString+"\"\r\n"
			       + "} ";

}
