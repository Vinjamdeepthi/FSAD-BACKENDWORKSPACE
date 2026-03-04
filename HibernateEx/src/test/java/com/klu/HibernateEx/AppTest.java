package com.klu.HibernateEx;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import com.klu.HibernateEx.model.Product;
/**
 * Unit test for simple App.
 */
public class AppTest {
	public static void main(String[]args) {
		System.out.println("Hello World");
		
		Configuration cfg = new Configuration();
		cfg.configure("hibernate.cfg.xml");

		SessionFactory sf = cfg.buildSessionFactory();

		Session session = sf.openSession();

		Transaction tx = session.beginTransaction();

		Product p = new Product();

		p.setPid(1);
		p.setPname("mobile");
		p.setPrice(2000);
	
		Product p1 = new Product();
		p1.setPid(3);
		p1.setPname("mobile");
		p1.setPrice(2000);
	
		
		session.persist(p);
		session.persist(p1);
		
		
		tx.commit();
		session.close();
		sf.close();
		System.out.println("table created and data inserted");
	}
}
