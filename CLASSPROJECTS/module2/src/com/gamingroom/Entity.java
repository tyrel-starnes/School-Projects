package com.gamingroom;

public class Entity {
	
	//Class Fields
	private long id;
	private String name; 
	
	
	//private constructor prevents empty object creation (requires id and name)
	private Entity() {
		
	}
	
	//public constructor for correct object creation
	public Entity(long id, String name) 
	{
		this.id = id;
		this.name = name;
		
	}
	
	//Access methods
	
	public long getId() {
		return this.id;
	}
	
	public String getName() {
		return this.name;
	}
	
	@Override
	public String toString() {
		
		return "Entity [id=" + id + ", name=" + name + "]";
	}

}
