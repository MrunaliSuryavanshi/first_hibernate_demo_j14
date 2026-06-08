package com.prowings.hibernate.inheritancedemo.TablePerClass;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString

@Entity
public class Student extends Person {
	
	@Column
	private String course;

	public Student(String name, String course) {
		super(name);
		this.course = course;
	}
	
	

}
