package com.kodnest.EmployeeManagementSystem;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Update {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .buildSessionFactory();

        Session session = factory.openSession();
        Transaction transaction = null;

        try {
            transaction = session.beginTransaction();

            System.out.println("Enter Employee ID to update: ");
            int id = sc.nextInt();

            Employee employee = session.get(Employee.class, id);

            if (employee != null) {

                System.out.println("Enter new salary: ");
                employee.setSalary(sc.nextInt());

                System.out.println("Enter new designation: ");
                employee.setDesignation(sc.next());

                session.merge(employee);

                System.out.println("Employee Updated Successfully!");
            } else {
                System.out.println("Employee not found.");
            }

            transaction.commit();

        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        } finally {
            session.close();
            factory.close();
            sc.close();
        }
    }
}