package com.ty.dao;

import java.sql.Date;
import java.util.List;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import com.ty.entity.Employee;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class EmpDaoTest {
	
   private static EmpDao dao;

    @BeforeAll
    public static void setup() {
    	System.out.println("fisrt");
        dao = new EmpDao();
    }

    @Test
    @Order(1)
    public void testAddEmployee() {
    	System.out.println("second");
    	Employee e=new Employee();
    	e.setEmpno(1001);
    	e.setEname("Smith");
    	e.setJob("CLERK");
    	e.setMgr(7902);
    	e.setHiredate(Date.valueOf("2020-01-15"));
    	e.setSal( 8000.0);
    	e.setComm(500);
    	e.setDeptno(20);
        boolean result = dao.addEmployee(e);
        Assertions.assertTrue(result, "Employee should be added");
    }

    @Test
    @Order(2)
    
    public void testUpdateEmployee() {
    	
    	System.out.println("third");
        boolean result = dao.updateEmployee("sheela", 1001);
        Assertions.assertTrue(result, "Employee should be updated");
    }

    @Test
    @Order(3)
    public void testFetchEmployees() {
    	System.out.println("fourth");
        List<String> employees = dao.fetchEmployees();
        Assertions.assertFalse(employees.isEmpty(), "Employee list should not be empty");
        employees.forEach(System.out::println);
    }

    @Test
    @Order(4)
//    @Disabled("under implementation")
    public void testDeleteEmployee() {
    	System.out.println("fifth");
        boolean result = dao.deleteEmployee(1001);
        Assertions.assertTrue(result, "Employee should be deleted");
    }
}

