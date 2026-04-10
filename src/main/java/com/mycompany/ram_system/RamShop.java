
package com.mycompany.ram_system;

import java.util.ArrayList;


public class RamShop {
        String ShopName;
        ArrayList<DDR3> DDR3s;
        ArrayList<DDR4> DDR4s;
        ArrayList<DDR5> DDR5s;
        
                 RamShop(String n,ArrayList<DDR3> D3s ,ArrayList<DDR4> D4s,ArrayList<DDR5> D5s){
                     ShopName=n;
                     DDR3s=D3s;
                     DDR4s=D4s;
                     DDR5s=D5s;
                 }
        
        
}
