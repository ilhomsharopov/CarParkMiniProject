package org.example.carparkminiproject;

import java.util.Arrays;

public class Cpark {
    private String name;
    private Row[] rows;
    public Cpark(){

    }
    public Cpark(String name, Row[] rows){
        this.name = name;
        this.rows = rows;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Row[] getRows() {
        return rows;
    }

    public void setRows(Row[] rows) {
        this.rows = rows;
    }

    public void buildParking(int rownumber,int joynumber){
        Row[] rows = new Row[rownumber];
        for (int i = 0; i < rownumber; i++){
            Row row = new Row(i);
            row.rowbuilder(joynumber);
            rows[i] = row;
        }
        this.rows = rows;


    }

    @Override
    public String toString() {
        return "Cpark{" +
                "name='" + name + '\'' +
                ", rows=" + Arrays.toString(rows) +
                '}';
    }
}


