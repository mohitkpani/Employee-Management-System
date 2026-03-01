package com.kodnest.EmployeeManagementSystem;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Delete {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Configuration config = new Configuration().configure("hibernate.cfg.xml");
		SessionFactory factory = config.buildSessionFactory();
		Session session = factory.openSession();
		Transaction transaction = session.beginTransaction();
		System.out.println("Enter the Employee you want to delete: ");
		Employee employee = session.get(Employee.class, sc.nextInt());
		
		if(employee != null) {
			session.remove(employee);
			System.out.println("Employee Deleted Successfully.");
		} else {
			System.out.println("Employee not found.");
		}
		
		transaction.commit();
		session.close();
		factory.close();
		sc.close();
			
	}

}
