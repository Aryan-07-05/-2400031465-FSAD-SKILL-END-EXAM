package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import java.util.Date;
import org.hibernate.query.Query;

public class ClientDemo
{
    public static void main(String[] args)
    {
        SessionFactory sf = new Configuration().configure().buildSessionFactory();
        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();

        // Insert using persistent object
        Service s = new Service();
        s.setName("Water Supply");
        s.setDate(new Date());
        s.setStatus("Pending");
        s.setDescription("Repair work");

        session.save(s);

        // Update using HQL
        Query<?> q = session.createQuery(
        	    "update Service set name=:n, status=:s where id=:i"
        	);

        q.setParameter("n", "Electricity Service");
        q.setParameter("s", "Completed");
        q.setParameter("i", 1);

        int rows = q.executeUpdate();
        System.out.println("Rows Updated: " + rows);

        tx.commit();
        session.close();
        sf.close();
    }
}