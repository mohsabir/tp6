package exrcice3;

import java.util.*;

public class MainEx3 {
    public static void main(String[] args) {

        HashSet<String> set = new HashSet<>();

        set.add("Math");
        set.add("Info");
        set.add("Math");

        System.out.println("HashSet: "+set);

        TreeSet<String> tri = new TreeSet<>(set);

        System.out.println("TreeSet: "+tri);
    }
}