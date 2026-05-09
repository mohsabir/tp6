package Ex6MiniProjet;

import java.util.*;

public class MainEx6 {
    public static void main(String[] args) {

        ArrayList<Livre> livres = new ArrayList<>();
        HashSet<String> categories = new HashSet<>();
        HashMap<String,Livre> emprunts = new HashMap<>();

        livres.add(new Livre("1","Java","Ali",2020));
        livres.add(new Livre("2","Python","Sara",2021));

        categories.add("Programmation");
        categories.add("Info");

        emprunts.put("Etudiant1",livres.get(0));

        for(Livre l: livres)
            if(l.titre.equals("Java"))
                System.out.println("Trouvé: "+l);

        livres.removeIf(l->l.titre.equals("Python"));

        for(Livre l: livres)
            System.out.println(l);

        System.out.println("Total: "+livres.size());
        System.out.println("Categories: "+categories);
        System.out.println("Emprunts: "+emprunts);
    }
}