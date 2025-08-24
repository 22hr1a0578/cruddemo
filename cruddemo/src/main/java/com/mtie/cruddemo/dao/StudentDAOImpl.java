package com.mtie.cruddemo.dao;

import com.mtie.cruddemo.entity.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class StudentDAOImpl implements StudentDAO{
    private EntityManager entityManager;

    public StudentDAOImpl(EntityManager entityManager){
        this.entityManager=entityManager;
    }
    @Transactional
    public void save(Student theStudent)
    {
        entityManager.persist(theStudent);
    }
    public Student findById(Integer id){
        return entityManager.find(Student.class,id);
    }
@Override
    public List<Student> findAll(){
        TypedQuery<Student> theQuery=entityManager.createQuery("FROM Student",Student.class);
        return theQuery.getResultList();
   }
    @Transactional
    public void update(Student theStudent)
    {
        entityManager.merge(theStudent);
    }
    @Override
    public void delete(Student theStudent){
        entityManager.remove(theStudent);
    }
    @Transactional
    public void deleteById(Integer id)
    {
        Student theStudent=entityManager.find(Student.class,id);
        if(theStudent!=null)
        {
            entityManager.remove(theStudent);
        }
    }

}
