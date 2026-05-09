package exrcice1;
import java.util.*;

public class MainEx1 {
    public static void main(String[] args) {

        ArrayList<Etudiant> liste = new ArrayList<>();

        liste.add(new Etudiant(1,"Ali",14));
        liste.add(new Etudiant(2,"Sara",16));
        liste.add(new Etudiant(3,"Omar",12));
        liste.add(new Etudiant(4,"Lina",18));
        liste.add(new Etudiant(5,"Yassine",10));


        for(Etudiant e: liste) System.out.println(e);

        for(Etudiant e: liste)
            if(e.nom.equals("Sara"))
                System.out.println("Trouvé: "+e);


        for(int i=0;i<liste.size();i++)
            if(liste.get(i).id==3)
                liste.remove(i);

        Collections.sort(liste,(a,b)->Double.compare(a.moyenne,b.moyenne));

      
        System.out.println("Meilleur: "+liste.get(liste.size()-1));
    }
}