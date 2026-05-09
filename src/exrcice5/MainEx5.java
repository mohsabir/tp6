package exrcice5;

import java.util.*;

public class MainEx5 {
    public static void main(String[] args) {

        TreeMap<Integer,String> map = new TreeMap<>();

        map.put(101,"Ali");
        map.put(50,"Sara");
        map.put(150,"Omar");

        System.out.println(map);

        System.out.println("Premier: "+map.firstEntry());
        System.out.println("Dernier: "+map.lastEntry());

        System.out.println("Supérieur à 100: "+map.tailMap(100));
    }
}