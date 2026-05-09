package exrcice2;

import java.util.*;

public class MainEx2 {
    public static void main(String[] args) {

        LinkedList<Client> file = new LinkedList<>();

        file.add(new Client(1,"Ali"));
        file.add(new Client(2,"Sara"));

        System.out.println(file);

        System.out.println("Servi: "+file.removeFirst());

        file.addLast(new Client(3,"Omar"));

        System.out.println("Tête: "+file.getFirst());
    }
}