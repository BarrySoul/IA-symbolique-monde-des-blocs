package cp;

import java.util.List;
import java.util.Map;
import java.util.Set;

import modelling.Constraint;
import modelling.Variable;

public class NbConstraintsVariableHeuristic implements VariableHeuristic {

    Set<Constraint> contraintes;
    boolean bol;

    public NbConstraintsVariableHeuristic(Set<Constraint> contraintes, boolean bol) {
        this.contraintes = contraintes;
        this.bol = bol;
    }

    @Override
    public Variable best(Set<Variable> variables, Map<Variable, Set<Object>> domaines) {
        // J'initialise le nombre d'apparitions en fonction de la valeur de "bol"
        int nbApparition = bol ? 0 : Integer.MAX_VALUE;

        // j'initialise la variable sélectionnée à la première variable de la liste
        // "variables"
        Variable variableChoisie = variables.iterator().next();

        // Je parcours de toutes les variables pour déterminer la meilleure
        for (Variable variable : variables) {
            int compt = 0;
            // Je parcours de toutes les contraintes pour compter combien de fois
            // la variable apparaît dans les contraintes
            for (Constraint c : this.contraintes) {
                if (c.getScope().contains(variable)) {
                    compt++;
                }
            }
            // Si "bol" est vrai, je recherche la variable avec le plus grand compteur
            if (bol) {
                if (compt > nbApparition) {
                    variableChoisie = variable;
                    nbApparition = compt;
                }

            }
            // Si "bol" est faux, je recherche la variable avec le plus petit compteur
            else {
                if (compt < nbApparition) {
                    variableChoisie = variable;
                    nbApparition = compt;
                }
            }
        }
        return variableChoisie;
    }

}
