package exrcice4;

import java.util.*;

public class MainEx4 {
    public static void main(String[] args) {

        HashMap<String,Double> notes = new HashMap<>();

        notes.put("Ali",14.0);
        notes.put("Sara",16.0);
        notes.put("Omar",12.0);

        for(String nom: notes.keySet())
            System.out.println(nom+"="+notes.get(nom));

        System.out.println("Sara: "+notes.get("Sara"));

        notes.put("Sara",18.0);

        notes.remove("Omar");

        double somme=0;
        for(double n: notes.values()) somme+=n;

        System.out.println("Moyenne: "+somme/notes.size());
    }
}