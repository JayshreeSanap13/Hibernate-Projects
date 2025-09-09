package com.example.New.Laptop.Entity;

import jakarta.persistence.*;


@Entity
@Table(name = "laptop_table")
public class laptop {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "laptop_id")
    private int id;
    @Column(name = "imei_num")
    private int imei_num;
    @Column(name = "model")
    private String model;
    @Column(name = "brand")
    private String brand;
    @Column(name = "processor")
    private String processor;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getImei_num() {
        return imei_num;
    }

    public void setImei_num(int imei_num) {
        this.imei_num = imei_num;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getProcessor() {
        return processor;
    }

    public void setProcessor(String processor) {
        this.processor = processor;
    }

    public laptop(int imei_num, String model, String brand, String processor) {
        this.imei_num = imei_num;
        this.model = model;
        this.brand = brand;
        this.processor = processor;
    }
    public laptop(){}

    @Override
    public String toString() {
        return "laptop{" +
                "id=" + id +
                ", imei_num=" + imei_num +
                ", model='" + model + '\'' +
                ", brand='" + brand + '\'' +
                ", processor='" + processor + '\'' +
                '}';
    }
}
