package com.example.New.Laptop.DAO;

import com.example.New.Laptop.Entity.laptop;

import java.util.List;

public interface laptopDAOInterface {


    public void addLaptop(laptop theLap);
    public laptop findById(int theId);
    public laptop findByImeiNum(int imei_num);
    public void removeById(int theId);
    public void update(int theId, String newProcessor);


}
