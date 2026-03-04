package com.klu.HibernateEx;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.klu.HibernateEx.model.Product;

public class PrintProduct {
	public static void main(String[]args) {
		System.out.println("Hello World");
		Configuration cfg = new Configuration();
		cfg.configure("hibernate.cfg.xml");
		SessionFactory sf = cfg.buildSessionFactory();
		Session session = sf.openSession();
		Transaction tx = session.beginTransaction();
		
		System.out.println("----  first Row of the PRODUCT table ----");
        Product prod = session.get(Product.class, 1);
        if (prod != null) {
            System.out.println(
                prod.getPid() + "  " +
                prod.getPname() + "  " +
                prod.getPrice()
            );
        }
    
		tx.commit();
		session.close();
		sf.close();
		
	}

}
