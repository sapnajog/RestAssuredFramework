package com.pojoClasses;

public class PojoClassForAuthorsRequests {
	private int id;
	private int idBook;
	private String firstName;
	private String lastName;
	
	public PojoClassForAuthorsRequests() {
		
	}
	
	public int getId() {
		return id;
	}
	public int setId(int id) {
		return this.id = id;
	}

	public int getIdBook() {
		return idBook;
	}

	public void setIdBook(int idBook) {
		this.idBook = idBook;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

}
