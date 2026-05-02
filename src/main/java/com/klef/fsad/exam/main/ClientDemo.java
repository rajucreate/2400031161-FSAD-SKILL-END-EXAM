package com.klef.fsad.exam.main;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.klef.fsad.exam.entity.Course;

//import java.lang.module.Configuration;

//import com.mysql.cj.xdevapi.SessionFactory;

public class ClientDemo {
	public static void main(String[] a) {
		Configuration c = new Configuration().configure("hibernate.cfg.xml");
		SessionFactory sf = c.buildSessionFactory();
		Session s = sf.openSession();
		Transaction t = s.beginTransaction();
		Course c1 = new Course("FSAD", "Learn Web Development", "2026-05-02", "Completed");
		s.persist(c1);
		t.commit();
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter id:");
		int n = sc.nextInt();
		Course c2 = s.find(Course.class, n);
		System.out.println(c2);
		
	}
}
