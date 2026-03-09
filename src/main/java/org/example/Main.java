package org.example;


import org.example.carparkminiproject.Cpark;
import org.example.carparkminiproject.Row;

import java.util.Scanner;

public class Main {
     private static Scanner scanner = new Scanner(System.in);
     private static Scanner scannerStr = new Scanner(System.in);
    public static void main(String[] args) {

        Cpark cpark = new Cpark();
        cpark.buildParking(2,2);


        System.out.println("welcome to Cpark");
        w: while (true) {
            System.out.println("please choose any option");
            System.out.println("""
                    1.seewholepark
                    2.in
                    3 out
                    4.exit
                    """);
            int option = scanner.nextInt();
            switch (option) {
                case 1-> seeWholePark();
                case 2-> parking(cpark);
                case 3-> parkingout();
                case 4->{
                    break w;
                }
                default -> System.out.println("invalid option");
            }
        }
    }
    private static void parkingout() {
        System.out.println("please enter the row and cell number");
        int row = scanner.nextInt();
        int cell = scanner.nextInt();

    }
    private static void parking(Cpark cpark) {
        System.out.println("please enter the row and cell number");
        int row = scanner.nextInt();
        int cell = scanner.nextInt();
        if(cpark.getRows()[row].getJoys()[cell].getSign().equals("*")) {
            cpark.getRows()[row].getJoys()[cell].setSign("&");
            System.out.println("ok , your car parked");
        } else {
            System.out.println("please choose any  other option");
        }
    }
    private static void seeWholePark() {
        Cpark  carpark = new Cpark();
        carpark.setName("Carpark");
        carpark.buildParking(2,2);
        for(int  i =0;i<carpark.getRows().length;i++) {
            for (int j = 0;j<carpark.getRows()[i].getJoys().length;j++) {
                System.out.println(carpark.getRows()[i].getJoys()[j].getSign());
            }
        }


    }
}