package com.klef.fsad.exam.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Course {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String name;
	private String description;
	private String date;
	private String status;
	public Course(String name, String description, String date, String status) {
		super();
		this.name = name;
		this.description = description;
		this.date = date;
		this.status = status;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	
	
	
	public Course() {
		super();
	}
	@Override
	public String toString() {
		// TODO Auto-generated method stub
//		return super.toString
		return "Id: " + this.id + " name: " + this.name + " description: " + this.description + " status: " + this.status;
	}
	
	
}
