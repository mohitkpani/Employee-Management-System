package com.kodnest.EmployeeManagementSystem;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Read {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Configuration config = new Configuration().configure("hibernate.cfg.xml");
        SessionFactory factory = config.buildSessionFactory();
        Session session = factory.openSession();
        Transaction transaction = session.beginTransaction();

        System.out.println("Enter the Employee ID you want to see: ");
        int id = sc.nextInt();

        Employee emp = session.get(Employee.class, id);

        if (emp != null) {
            System.out.println("Employee Details:");
            System.out.println("ID: " + emp.getId());
            System.out.println("Name: " + emp.getName());
            System.out.println("Salary: " + emp.getSalary());
        } else {
            System.out.println("Employee not found!");
        }

        transaction.commit();
        session.close();
        factory.close();
        sc.close();
    }
}