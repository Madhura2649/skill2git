package com.client;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;

import com.entity.Product;

public class ClientDemo {

public static void main(String[] args) {

SessionFactory factory =
new Configuration().configure().buildSessionFactory();

Session session = factory.openSession();

Transaction tx = session.beginTransaction();

Product p1 =
new Product("Pen","Stationary",10,50);

Product p2 =
new Product("Book","Education",50,20);

session.save(p1);
session.save(p2);


// get

Product p =
session.get(Product.class,1);

System.out.println(p);


// update

p.setPrice(20);
session.update(p);


// delete

Product d =
session.get(Product.class,2);

session.delete(d);

tx.commit();

session.close();
factory.close();

}
}