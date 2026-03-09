package org.example.carparkminiproject;

import java.util.Arrays;

public class Row {
    private int id;
    private Joy[] joys;
    public Row() {

    }
    public Row( int id ,Joy[] joys) {
        this.id = id;
        this.joys = joys;
    }

    public Row(int i) {
        this.id = i;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Joy[] getJoys() {
        return joys;
    }

    public void setJoys(Joy[] joys) {
        this.joys = joys;
    }

    @Override
    public String toString() {
        return "Row{" +
                "id=" + id +
                ",joys=" + Arrays.toString(joys) +
                '}';
    }

    public void rowbuilder(int joynumber) {
        Joy[] joys = new Joy[joynumber];
        for (int i = 0; i < joys.length; i++) {
            Joy joy = new Joy(i);
            joy.joyBuilder();
            joys[i] = joy;
        }
        this.joys = joys;

    }
}
