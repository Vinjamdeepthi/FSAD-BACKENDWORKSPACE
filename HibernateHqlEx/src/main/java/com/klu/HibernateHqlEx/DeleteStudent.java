package com.klu.HibernateHqlEx;

import java.util.List;


import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.MutationQuery;
import org.hibernate.query.Query;
import com.klu.HibernateHqlEx.model.Student;

public class DeleteStudent {
  
public static void main(String[] args) {
        
    Configuration cfg = new Configuration();
    cfg.configure("hibernate.cfg.xml");
    SessionFactory sf = cfg.buildSessionFactory();
    Session s = sf.openSession();    
    Transaction tx = s.beginTransaction();
      
         //insert Student Data
    
      Student stu1 = new Student();
          stu1.setSrollno(10);
          stu1.setSname("Doe");
          stu1.setSemfee(50000);

          s.persist(stu1);  
         
      
      Student stu2 = new Student();
          stu2.setSrollno(11);
          stu2.setSname("Suneetha");
          stu2.setSemfee(70000);

          s.persist(stu2);          
       
        // Delete Student Data
          
        MutationQuery query = s.createMutationQuery(
                "DELETE FROM Student WHERE srollno = 10"
            );

            int rows = query.executeUpdate();       
            
            System.out.println(rows + " row(s) deleted");
            
          tx.commit();
          
          s.clear();
          
          //Print Student Data
            
             Query<Student> query1 =
                      s.createQuery("FROM Student", Student.class);

              List<Student> students = query1.getResultList();

              System.out.println("---- Product Table Data ----");
              for (Student s1 : students) {
                  System.out.println(
                          s1.getSrollno() + "  " +
                          s1.getSname() + "  " +
                          s1.getSemfee()
                  );
              }  
           

    s.close();
    sf.close();

}
}