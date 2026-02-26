package com.lpu.dao;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.lpu.Entity.Employee;

import jakarta.persistence.*;

@Repository
public class Employeedao {

    private static final EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("dev");

    public void save(Employee e) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        tx.begin();
        em.persist(e);
        tx.commit();
        em.close();
    }

    public void update(Employee e) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        tx.begin();
        em.merge(e);
        tx.commit();
        em.close();
    }

    public void delete(int id) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        tx.begin();

        Employee emp = em.find(Employee.class, id);
        if(emp != null) {
            em.remove(emp);
        }

        tx.commit();
        em.close();
    }

    public Employee getById(int id) {
        EntityManager em = emf.createEntityManager();
        Employee emp = em.find(Employee.class, id);
        em.close();
        return emp;
    }

    public List<Employee> getAll() {
        EntityManager em = emf.createEntityManager();
        List<Employee> list =
                em.createQuery("from Employee", Employee.class)
                  .getResultList();
        em.close();
        return list;
    }
}