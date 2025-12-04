package cp;

import java.util.Map;
import java.util.Set;

import modelling.Variable;

public class DomainSizeVariableHeuristic implements VariableHeuristic {
    boolean bool;

    public DomainSizeVariableHeuristic(boolean bool) {
        this.bool = bool;
    }

    @Override
    public Variable best(Set<Variable> variables, Map<Variable, Set<Object>> domaines) {
        // J'initialise le nombre d'apparitions en fonction de la valeur de "bool"
        int domainSizeSelecte = bool ? 0 : Integer.MAX_VALUE;
        // j'initialise la variable sélectionnée à la première variable de la liste
        // "variables"
        Variable variableSelecte = variables.iterator().next();

        // Je parcours de toutes les variables pour déterminer la meilleure
        for (Variable variable : variables) {
            // j'obtient la taille actuelle du domaine de la variable
            int currenteDomaineSize = domaines.get(variable).size();

            // Si "bool" est vrai, je recherche la variable avec le plus grand domaine
            if (bool) {
                if (currenteDomaineSize > domainSizeSelecte) {
                    domainSizeSelecte = currenteDomaineSize;
                    variableSelecte = variable;
                }
            }
            // Si "bool" est faux, je recherche la variable avec le plus petit domaine
            else {
                if (currenteDomaineSize < domainSizeSelecte) {
                    domainSizeSelecte = currenteDomaineSize;
                    variableSelecte = variable;
                }
            }
        }
        return variableSelecte;
    }
}
