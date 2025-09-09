package com.example.New.Laptop.DAO;

import com.example.New.Laptop.Entity.laptop;
import jakarta.persistence.*;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import java.util.Scanner;
import jakarta.persistence.EntityManager;

@Repository
public class laptopImpl implements laptopDAOInterface {


    EntityManager mgr;
    Scanner sc = new Scanner(System.in);

    @Autowired
    public laptopImpl(EntityManager mgr) {
        this.mgr = mgr;
    }

    @Override
    @Transactional
    public void addLaptop(laptop theLap) {
        mgr.persist(theLap);
        System.out.println("Laptop saved!");
    }

    @Override
    public laptop findById(int theId) {
        // EntityManager will return the laptop object if found, else null
        return mgr.find(laptop.class, theId);
    }
    @Override
    public laptop findByImeiNum(int imei_num) {
        try {
            return mgr.createQuery("SELECT l FROM laptop l WHERE l.imei_num = :imei", laptop.class)
                    .setParameter("imei", imei_num)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null; // if no laptop found
        }
    }
    @Override
    @Transactional
    public void update(int theId, String newProcessor) {

        laptop foundLaptop = findById(theId);

        if (foundLaptop == null) {
            System.out.println("No such Laptop exist to update");

        } else {
            foundLaptop.setProcessor(newProcessor);
            mgr.merge(foundLaptop);
            System.out.println("Processor updated successfully");
        }
    }


    @Override
    @Transactional
    public void removeById(int theId) {
        laptop theLaptop = mgr.find(laptop.class, theId);
        if(theLaptop!=null){
            mgr.remove(theLaptop);
            System.out.println("Laptop with ID "+theId +"deleted.");
        }else{
            System.out.println("Laptop with ID "+theId +"not present.");
        }
    }
}
