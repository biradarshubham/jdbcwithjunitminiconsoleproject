package com.ty.entity;

import java.sql.Date;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

//@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString

public class Employee {
	private int empno;          
	private String ename;          
	private String job;            
	private int mgr;            
	private Date hiredate;       
	private double sal;            
	private double comm;          
	private int deptno;
	 
	
}
