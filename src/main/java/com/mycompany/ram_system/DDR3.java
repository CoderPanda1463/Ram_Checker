
package com.mycompany.ram_system;


public class DDR3 extends Ram {
    double Bus;

    public DDR3(String CompanyName) {
        super(CompanyName);
    }
   public DDR3(String CompanyName , double bus) {
        super(CompanyName);
        if(bus>=800 || bus<=2100){
            Bus=bus;
        }
        else {
            System.out.println("NOT DDR3");
        }
    }
   public double getBus(){
       return Bus;
   }
   
}
