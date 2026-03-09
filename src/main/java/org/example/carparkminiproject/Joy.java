package org.example.carparkminiproject;

import java.util.Arrays;

public class Joy {
    private int id;
    private Car car;
    private String sign;

    public Joy() {

    }

    public Joy(int id, Car car, String sign) {
        this.id = id;
        this.car = car;

    }

    public Joy(int i) {
        this.id = i;
    }

    public Joy(int i, String s) {
        this.id = i;
        sign = s;
    }

    public Car getCar() {
        return car;
    }

    public void setCar(Car car) {
        this.car = car;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getSign() {
        return sign;
    }

    public void setSign(String sign) {
        this.sign = sign;
    }

    public void joyBuilder(){
        this.sign = "*";
    }

    @Override
    public String toString() {
        return "Joy{" +
                "id=" + id +
                ", car=" + car +
                ", sign='" + sign + '\'' +
                '}';
    }
}
