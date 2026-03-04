package com.klu.HibernateHqlEx;

import java.util.List;

import org.hibernate.Session;

import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.MutationQuery;
import org.hibernate.query.Query;

import com.klu.HibernateHqlEx.model.Student;

public class PrintStudent {
  
public static void main(String[] args) {
        
    Configuration cfg = new Configuration();
    cfg.configure("hibernate.cfg.xml");
    SessionFactory sf = cfg.buildSessionFactory();
    Session s = sf.openSession();    
    Transaction tx = s.beginTransaction();
      
//Insert Student Object
        
        Student stu = new Student();
        stu.setSrollno(10);
        stu.setSname("Doe");
        stu.setSemfee(50000);

        s.persist(stu);
        
//print Student Table
                
        Query<Student> query =
                s.createQuery("FROM Student", Student.class);

        List<Student> students = query.getResultList();

        System.out.println("---- Student Table Data ----");
        for (Student s1 : students) {
            System.out.println(
                    s1.getSrollno() + "  " +
                    s1.getSname() + "  " +
                    s1.getSemfee()
            );
        }

    tx.commit();
    s.close();
    sf.close();


}
}