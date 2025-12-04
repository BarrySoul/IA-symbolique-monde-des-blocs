package cp;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Set;

import modelling.Variable;

public class RandomValueHeuristic implements ValueHeuristic {
    Random random;

    public RandomValueHeuristic(Random random) {
        this.random = random;
    }

    
@Override
    public List<Object> ordering(Variable variable, Set<Object> domaine) {
        List<Object> liste = new ArrayList<>();
        // Je parcours des valeurs du domaine
        for (Object value : domaine) {
            // Je génère un nombre aléatoire entre 0 et la taille de la liste + 1
            int randomValue = random.nextInt(liste.size() + 1);

            // J'insère la valeur à la position aléatoire générée dans la liste
            liste.add(randomValue, value);
        }
        // Je retourne la liste de valeurs réordonnées de manière aléatoire
        return liste;
    }


}
