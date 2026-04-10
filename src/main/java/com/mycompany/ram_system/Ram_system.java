
package com.mycompany.ram_system;

import java.util.ArrayList;
import java.util.Scanner;


public class Ram_system {

    public static void main(String[] args) {
        DDR4 r1 = new DDR4("PNY",3200);
        DDR4 r2 = new DDR4("Corsair",3200);
        DDR4 r3 = new DDR4("G.Skill",3600);
        DDR5 r4 = new DDR5("Gigabyte",5200);
        DDR5 r5 = new DDR5("Team,",7200);
        DDR5 r6 = new DDR5("Corsair",6000);
        DDR3 r7 = new DDR3("HP",1200);
        DDR3 r8 = new DDR3("Panasonic",2100);
        DDR3 r9 = new DDR3("Patriot",1266);
        ArrayList<DDR3> d3s=new ArrayList<>();
        d3s.add(r7);
        d3s.add(r8);
        d3s.add(r9);
        ArrayList<DDR4> d4s=new ArrayList<>();
        d4s.add(r1);
        d4s.add(r2);
        d4s.add(r3);
        ArrayList<DDR5> d5s=new ArrayList<>();
        d5s.add(r4);
        d5s.add(r5);
        d5s.add(r6);
        Scanner sc=new Scanner(System.in);
        RamShop R = new RamShop("StarTech",d3s,d4s,d5s);
        
        while(true){
            System.out.println("Welcome to StarTech");
            System.out.println("1.DDR3 Rams");
            System.out.println("2.DDR4 Rams");
            System.out.println("3.DDR5 Rams");
            int i=sc.nextInt();
                         if(i==1){
                             for(int j=0;j<d3s.size();j++){
                                 System.out.println((j+1)+"."+d3s.get(j).CompanyName+d3s.get(j).Bus);   
                                  
                             }
                         }
                         else if(i==2){
                             for(int j=0;j<d4s.size();j++){
                                 System.out.println((j+1)+"."+d4s.get(j).CompanyName+d4s.get(j).Bus);
                         }
                         
        }
                            else if(i==2){
                             for(int j=0;j<d4s.size();j++){
                                 System.out.println((j+1)+"."+d4s.get(j).CompanyName+d4s.get(j).Bus);
                         }
    }
    }
}
}