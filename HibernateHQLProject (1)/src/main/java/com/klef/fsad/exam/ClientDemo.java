package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Date;

public class ClientDemo {

    public static void main(String[] args) {

        Configuration cfg = new Configuration();
        cfg.configure();

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        Payment p = new Payment();
        p.setId(101);
        p.setName("Bhuvana");
        p.setDate(new Date());
        p.setStatus("Success");

        session.save(p);

        tx.commit();
        System.out.println("Record Inserted");

        Transaction tx2 = session.beginTransaction();

        Query query = session.createQuery("delete from Payment where id = :pid");
        query.setParameter("pid", 101);

        int result = query.executeUpdate();

        tx2.commit();

        System.out.println("Deleted records: " + result);

        session.close();
        sf.close();
    }
}
