package com.av_prj_1;

public class Emp {

	int id;
	
	String name;

	//Because we have private variable and need to convert them into public type.
	
	// converting field as private and provides access then using public methods is known as encapsulation. 
	
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Emp(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}

	
	
	
}
