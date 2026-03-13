package com.klef.fsad.exam.app;

import java.util.Date;
import java.util.Scanner;

import com.klef.fsad.exam.entity.Department;
import com.klef.fsad.exam.operations.HibernateCRUD;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        HibernateCRUD crud = new HibernateCRUD();

        System.out.println("1.Insert Department");
        System.out.println("2.Delete Department");

        int choice = sc.nextInt();

        if(choice == 1)
        {
            Department dept = new Department();

            System.out.print("Enter Name: ");
            dept.setName(sc.next());

            System.out.print("Enter Description: ");
            dept.setDescription(sc.next());

            dept.setDate(new Date());

            System.out.print("Enter Status: ");
            dept.setStatus(sc.next());

            crud.insertDepartment(dept);
        }

        else if(choice == 2)
        {
            System.out.print("Enter ID to Delete: ");
            int id = sc.nextInt();

            crud.deleteDepartment(id);
        }

        sc.close();
    }
}