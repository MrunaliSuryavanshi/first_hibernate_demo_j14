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
public class Employee extends Person{
	
	@Column
	private double salary;

	public Employee(String name, double salary) {
		super(name);
		this.salary = salary;
	}
	
	
	
	

}
