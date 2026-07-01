package com.wipro.employee.util;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
public class HibernateUtil {
   private static SessionFactory sessionFactory;
   
   public static SessionFactory getSession() {
	   if(sessionFactory== null)
	   {
		   sessionFactory = new Configuration().buildSessionFactory();
	   }
	   return sessionFactory;
   }
   
}
