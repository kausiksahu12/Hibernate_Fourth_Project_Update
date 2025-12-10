package HibernateFourthProject.HibernateFourthProject;
import java.util.Scanner;
import org.hibernate.*;
import org.hibernate.cfg.Configuration;
/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
    	Scanner sc = new Scanner(System.in);
    	SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
    	Session session = factory.openSession();
    	Transaction transaction = session.beginTransaction();
    	System.out.println("Enter id of a student to update name and email update");
    	int id = sc.nextInt();
    	Student obj = session.get(Student.class,id);
    	if(obj!=null) {
    		System.out.println("Enter new name and new email");
    		String name = sc.next();
    		String email = sc.next();
    		obj.setName(name);
    		obj.setEmail(email);
    		session.persist(obj);
    		System.out.println("Update Successfully");
    	}
    	else {
    		System.out.println("Student with id" +  id + " not found to update");
    	}
    	transaction.commit();
    	session.close();
    	factory.close();
    	sc.close();        
    }
}
