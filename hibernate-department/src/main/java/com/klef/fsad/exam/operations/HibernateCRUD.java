package com.klef.fsad.exam.operations;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.klef.fsad.exam.entity.Department;
import com.klef.fsad.exam.util.HibernateUtil;

public class HibernateCRUD 
{

    public void insertDepartment(Department dept)
    {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.save(dept);

        tx.commit();
        session.close();

        System.out.println("Department Inserted Successfully");
    }

    public void deleteDepartment(int id)
    {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Department dept = session.get(Department.class, id);

        if(dept != null)
        {
            session.delete(dept);
            System.out.println("Department Deleted Successfully");
        }
        else
        {
            System.out.println("Department Not Found");
        }

        tx.commit();
        session.close();
    }
}