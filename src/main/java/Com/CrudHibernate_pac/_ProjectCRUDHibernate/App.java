package Com.CrudHibernate_pac._ProjectCRUDHibernate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App 
{
    public static void main( String[] args )
    {
    	create();
    	//fetchData();
    	//updateData();
    	//deleteData();
    	
    	
        System.out.println( "Hello World!" );
    }
    public static void create() {
    	Configuration cfg=new Configuration().configure();
    	SessionFactory factory=cfg.buildSessionFactory();
    	Session session=factory.openSession();
    	Transaction tr=session.beginTransaction();
    	
    	// Creating the object of the Entity class
    	Paitent per1=new Paitent(11,"Sumit",27,"sumit@gmail.com",96477979972L);  // l--> letter must be use
    	Paitent per2=new Paitent(12,"Suman",26,"suman@gmail.com",37484272799L);
    	
    	// save the object
    	session.save(per1);
    	session.save(per2);
    	
    	tr.commit();
    }
    public static void fetchData() {    // Use get()
    	Configuration cfg=new Configuration().configure();
    	SessionFactory factory=cfg.buildSessionFactory();
    	Session sess=factory.openSession();
    	Transaction tr=sess.beginTransaction();
    	
    	// fetch the Paitent object
    	Paitent pr3=sess.get(Paitent.class, 11);
    	
    	tr.commit();
    	System.out.println(pr3);
    }
    public static void updateData() {        // Use  (.setP_name())
    	Configuration cfg=new Configuration().configure();
    	SessionFactory factory=cfg.buildSessionFactory();
    	Session sess=factory.openSession();
    	Transaction tr=sess.beginTransaction();
    	
    	// fetch the Paitent object
    	Paitent pr2=sess.get(Paitent.class, 12);      
    	System.out.println(pr2);
    	
    	// Change the data from the table *** Can't change the Primary key of Table ***
		pr2.setP_name("Samim");             // (.setP_name) --> Can't change the Primary key of Table
    	sess.save(pr2);
    	
    	tr.commit();
    }
    public static void deleteData() {       //    use (sess.delete())
    	Configuration cfg=new Configuration().configure();
    	SessionFactory factory=cfg.buildSessionFactory();
    	Session sess=factory.openSession();
    	Transaction tr=sess.beginTransaction();
    	
    	// fetch the Paitent object
    	Paitent pr5=sess.get(Paitent.class, 11);
    	
    	// Delete the rows from the table
    	sess.delete(pr5);
    	
    	tr.commit();
    	System.out.println(pr5);    	
    }
}
