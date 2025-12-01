package Servlet;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

import java.util.List;

public class EmployeeService {
    public static Employee updateEmployee(Employee employee) {
        EntityManagerFactory emf=Persistence.createEntityManagerFactory("emp-unit");
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();
            Employee updatedEmp = em.merge(employee);
            tx.commit();
            return updatedEmp;
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public static boolean deleteEmployee(Integer id) {
        EntityManagerFactory emf=Persistence.createEntityManagerFactory("emp-unit");
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();
            Employee emp = em.find(Employee.class, id);
            if (emp != null) {
                em.remove(emp);
                tx.commit();
                return true;
            } else {
                tx.rollback();
                return false;
            }
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public static List<Employee> viewAllEmployees() {
        EntityManagerFactory emf=Persistence.createEntityManagerFactory("emp-unit");
        EntityManager em = emf.createEntityManager();

        try {
            String jpql = "SELECT e FROM Employee e";
            return em.createQuery(jpql, Employee.class).getResultList();
        } finally {
            em.close();
        }
    }
    public static void addEmployee(Employee employee) {
        //Persistence.createEntityManagerFactory("emp-unit")
                //.createEntityManager();
        EntityManagerFactory emf=Persistence.createEntityManagerFactory("emp-unit");
        EntityManager em = emf.createEntityManager();
        EntityTransaction t=em.getTransaction();
        t.begin();
        em.persist(employee);
        t.commit();
        em.close();
    }

    public static Employee getEmployee(Integer id){
        EntityManagerFactory emf=Persistence.createEntityManagerFactory("emp-unit");
        EntityManager em = emf.createEntityManager();
        EntityTransaction t=em.getTransaction();
        t.begin();
        Employee employee = em.find(Employee.class, id);
        t.commit();
        em.close();
        return employee;
    }
}
