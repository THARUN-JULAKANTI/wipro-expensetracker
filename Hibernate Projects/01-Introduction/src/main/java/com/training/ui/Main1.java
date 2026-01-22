package com.training.ui;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.mapping.List;
import org.hibernate.query.Query;
import org.hibernate.Session;

import com.training.bean.Person;

public class Main1 {
static void insert() {
	SessionFactory sessionFactory=new Configuration().configure().buildSessionFactory();
	Session session=sessionFactory.openSession();
	Person person=new Person(104,"naresh","reddy",28);
	
	
	session.getTransaction().begin();
	session.persist(person);
	session.getTransaction().commit();
	
	System.out.println("Person Saved");
	
	session.close();
	sessionFactory.close();
}
 static void load() {
	 SessionFactory sessionFactory=new Configuration().configure().buildSessionFactory();
		Session session=sessionFactory.openSession();
		
		Person person=session.find(Person.class,102);
		System.out.println(person);
		session.close();
		sessionFactory.close();
 }
 static void edit() {
		SessionFactory sessionFactory=new Configuration().configure().buildSessionFactory();
		Session session=sessionFactory.openSession();
		Person person=session.find(Person.class, 102);
		person.setAge(92);
		session.getTransaction().begin();
		session.merge(person);
		session.getTransaction().commit();

		session.close();
		sessionFactory.close();
	}
	
 static void delete() {
		SessionFactory sessionFactory=new Configuration().configure().buildSessionFactory();
		Session session=sessionFactory.openSession();
		Person person=session.find(Person.class, 102);
		session.getTransaction().begin();
		session.remove(person);
		session.getTransaction().commit();
System.out.println(person+"is deleted");
		
		
		session.close();
		sessionFactory.close();
 }
	static void loadAll() {
		SessionFactory sessionFactory=new Configuration().configure().buildSessionFactory();
		Session session=sessionFactory.openSession();
		String query="from Person ";
		Query<Person> q=session.createQuery(query,Person.class);
	    java.util.List<Person> plist=q.list();
		System.out.println(plist);
		
		session.close();
		sessionFactory.close();
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
//edit();
		//delete();
		loadAll();
	}

}
