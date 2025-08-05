package com.ty.controller;

import java.sql.Date;
import java.util.List;
import java.util.Scanner;

import com.ty.dao.EmpDao;
import com.ty.entity.Employee;

public class Controller {

	public static void main(String[] args) {
		Employee  e=new Employee();
		EmpDao edao=new EmpDao();
		boolean flag=true;
		while(flag) {
		System.out.println("--- welcome to employyement ---");
		System.out.println("enetr 1 to add employee");
		System.out.println("enter 2 to upadte aemployee");
		System.out.println("enter 3 to delete employee");
		System.out.println("enter 4 to get all employee");
		System.out.println("enter 5 to exit");
		System.out.println("enetr your choice");
		Scanner sc = new Scanner(System.in);
		int choice = sc.nextInt();
		switch (choice) {
		case 1:
			System.out.println("enter EMPNO");
			e.setEmpno(sc.nextInt());
			System.out.println("enter ENAME");
			e.setEname(sc.next());
			System.out.println("enetr JOB");
			e.setJob(sc.next());
			System.out.println("enetr MGR");
			e.setMgr(sc.nextInt());
			System.out.println("enetr HIREDATE");
			e.setHiredate(Date.valueOf(sc.next()));
			System.out.println("enter SAL");
			e.setSal(sc.nextDouble());
			System.out.println("enter COMM");
			e.setComm(sc.nextDouble());
			System.out.println("enetr DEPTNO");
			e.setDeptno(sc.nextInt());
			
			boolean r=edao.addEmployee(e);
			if (r) {
				System.out.println("inserted successfuly...");
			}
			else {
				System.out.println("something wents wrong");
			}
			break;

		case 2:
			
			System.out.println("enter empno");
			int empno=sc.nextInt();
			System.out.println("enter name to update");
			String name=sc.next();
			boolean rs=edao.updateEmployee(name,empno);
			if(rs) {
				System.out.println("updated successfully");
			}
			else {
				System.out.println("id not found");
			}
			
			break;
		case 3:
			System.out.println("enter empno");
			int id=sc.nextInt();
			boolean rss=edao.deleteEmployee(id);
			if(rss) {
				System.out.println("deleted successfully..");
			}
			else {
				System.out.println("id not found");
			}
			break;
		case 4:
			
			List<String > l=edao.fetchEmployees();
			if(l.isEmpty()) {
				System.out.println("no record present");
			}
			else {
			for (String string : l) {
				System.out.println(string);
			}
			}
			break;
		case 5:
			flag=false;
			System.out.println("thank you visit again");
			break;
		default:
			System.out.println("invalid choice");
			break;
		}
		}
	}
}
