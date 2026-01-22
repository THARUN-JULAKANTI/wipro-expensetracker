package com.training.ui;

import java.time.LocalDate;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import com.training.bean.Employee;
import com.training.bean.Person;

public class Main2 {
	static void insert() {
		SessionFactory sessionFactory=new Configuration().configure().buildSessionFactory();

		Session session=sessionFactory.openSession();

		Employee employee=new Employee(104, "Sai", "MALE", "HR", LocalDate.now(), 50000.00, true);

		session.getTransaction().begin();

		session.persist(employee);

		session.getTransaction().commit();

		session.close();

		sessionFactory.close();
	}
	static void load() {
		 SessionFactory sessionFactory=new Configuration().configure().buildSessionFactory();
			Session session=sessionFactory.openSession();
			
			Employee employee=session.find(Employee.class,103);
			System.out.println(employee);
			session.close();
			sessionFactory.close();
	 }
	static void edit() {
		SessionFactory sessionFactory=new Configuration().configure().buildSessionFactory();
		Session session=sessionFactory.openSession();
		Employee employee=session.find(Employee.class, 102);
		employee.setName("Vijay");
		session.getTransaction().begin();
		session.merge(employee);
		session.getTransaction().commit();

		session.close();
		sessionFactory.close();
	}
	 static void delete() {
			SessionFactory sessionFactory=new Configuration().configure().buildSessionFactory();
			Session session=sessionFactory.openSession();
			Employee employee=session.find(Employee.class, 102);
			session.getTransaction().begin();
			session.remove(employee);
			session.getTransaction().commit();
	System.out.println(employee+"is deleted");
			
			
			session.close();
			sessionFactory.close();
	 }
	 static void loadAll() {
			SessionFactory sessionFactory=new Configuration().configure().buildSessionFactory();
			Session session=sessionFactory.openSession();
			String query="from Employee";
			Query<Employee> q=session.createQuery(query,Employee.class);
		    java.util.List<Employee> elist=q.list();
			System.out.println(elist);
			
			session.close();
			sessionFactory.close();
			
		}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//insert();
		//load();
//edit();
		//delete();
		loadAll();
	}


}