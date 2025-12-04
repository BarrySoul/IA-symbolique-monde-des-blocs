package cp;

import modelling.Variable;
import modelling.Constraint;
import java.util.Set;
import java.util.Map;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

public class ArcConsistency {

    private Set<Constraint> contraintes;

    public ArcConsistency(Set<Constraint> contraintes) {
        for (Constraint contrainte : contraintes) {
            Set<Variable> porteeDeContrainte = contrainte.getScope();
            if (!(porteeDeContrainte.size() == 1 || porteeDeContrainte.size() == 2)) { // Si l'ensemble de variables
                                                                                       // impliquées dans une contrainte
                                                                                       // n'est pas 1 ou 2
                throw new IllegalArgumentException("La contrainte n'est ni unaire ni binaire");
            }
        }
        this.contraintes = contraintes;
    }

    public boolean enforceNodeConsistency(Map<Variable, Set<Object>> domaines) {
        boolean etatDuDomaine = false; // pour suivre si le domaine a été modifié pendant le processus de cohérence des
                                       // nœuds

        for (Constraint contrainte : contraintes) {
            Set<Variable> porteeDeContrainte = contrainte.getScope();
            if (porteeDeContrainte.size() == 1) {
                Variable var = porteeDeContrainte.iterator().next(); // je recupère la seule variable impliqué dans la
                                                                     // contrainte (etant le premier element également)
                Set<Object> domaine = domaines.get(var); // puis je recupère son domaine
                // je vérifier si le domaine contient une valeur non conforme à la contrainte
                // unaire en utilisant une expression lamda dans la methode 'removeIf'
                domaine.removeIf(val -> !contrainte.isSatisfiedBy(Map.of(var, val)));
                // donc je mets à jour l'etatDuDomaine' si le domaine a été modifié
                if (domaine.isEmpty()) {
                    etatDuDomaine = true;
                }
            }
        }
        // si aucun domaine n'a été modifié :
        return !etatDuDomaine;
    }

    public boolean revise(Variable v1, Set<Object> D1, Variable v2, Set<Object> D2) {

        boolean del = false;
        Set<Object> valDelete = new HashSet<>(); // Je stocke les valeur que je vais supprimer du domaine de v1

        // Pour chaque valeur du domaine de v1
        for (Object value1 : D1) {
            boolean viable = false; // Variable pour suivre si une valeur est viable
            for (Object value2 : D2) {
                boolean toutSatisfait = true; // Variable pour suivre si toutes les contraintes sont satisfaites

                // Parcourir toutes les contraintes
                for (Constraint c : this.contraintes) {
                    Map<Variable, Object> n = new HashMap<>();
                    n.put(v1, value1);
                    n.put(v2, value2);

                    // Vérifier si la contrainte binaire entre v1 et v2 n'est pas satisfaite si oui
                    // je met toutSatisfait à faux
                    if (c.getScope().size() == 2 && c.getScope().contains(v1) && c.getScope().contains(v2)) {
                        if (!c.isSatisfiedBy(n)) {
                            toutSatisfait = false;
                            break;
                        }
                    }
                }
                // Si toutes les contraintes sont satisfaites je met viable à vrai
                if (toutSatisfait) {
                    viable = true;
                    break;
                }
            }
            // Si la valeur (value1) n'est pas viable je l'ajoute dans l'ensemble des valeur
            // à
            // supprimer
            if (!viable) {
                valDelete.add(value1);
                del = true;
            }
        }
        // Supprimer les valeurs non viables de D1
        D1.removeAll(valDelete);
        return del;
    }

    public boolean ac1(Map<Variable, Set<Object>> domaines) {
        // je vérifie si la cohérence des nœuds a été assurée initialement
        if (!enforceNodeConsistency(domaines)) {
            return false;
        }

        boolean change = true; // change est une variable representant le changement

        while (change) {
            change = false;
            // je parcours toutes les paires de variables
            for (Variable xi : domaines.keySet()) {
                for (Variable xj : domaines.keySet()) {
                    // puis je vérifie si elles sont différentes et que la révision a eu lieu
                    if (xi != xj && revise(xi, domaines.get(xi), xj, domaines.get(xj))) {
                        change = true; // donc je met change à vrai pour indiquer qu'il y a eu un changement
                    }
                }
            }
        }

        // Ensuite je vérifie si les domaines sont devenus vides après l'algorithme AC1
        for (Set<Object> domaine : domaines.values()) {
            if (domaine.isEmpty()) {
                return false; // je retourne faux si un domaine est vide
            }
        }
        return true; // enfin je renvoi vrai si tous les domaines sont non vides après l'algorithme
                     // AC1
    }

}