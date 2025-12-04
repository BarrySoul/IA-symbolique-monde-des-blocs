package cp;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;

import modelling.Constraint;
import modelling.Variable;

public class HeuristicMACSolver extends AbstractSolver {
    VariableHeuristic variableHeuristic;
    ValueHeuristic valueHeuristic;

    public HeuristicMACSolver(Set<Variable> varibles, Set<Constraint> contraintes, VariableHeuristic variableHeuristic,
            ValueHeuristic valueHeuristic) {
        super(varibles, contraintes);
        this.variableHeuristic = variableHeuristic;
        this.valueHeuristic = valueHeuristic;

    }

    public Map<Variable, Object> mac(Map<Variable, Object> instantionPartielle, Set<Variable> variables,
            Map<Variable, Set<Object>> domaines, ArcConsistency arc) {
        // Si toutes les variables sont instanciées, la solution est trouvée, on
        // retourne l'instantiation partielle
        if (variables.isEmpty()) {
            return instantionPartielle;
        } else {
            // Appliquer l'arc-consistency AC1 pour réduire les domaines des variables
            if (!arc.ac1(domaines)) {
                // Si l'AC1 trouve une incohérence, on retourne null
                return null;
            }

            // Je choisie une variable non encore instanciée en utilisant l'heuristique de
            // sélection de variable
            Variable xi = this.variableHeuristic.best(variables, domaines);
            variables.remove(xi);

            // Je parcours les valeurs du domaine de la variable xi dans un ordre
            // spécifier par l'heuristique de sélection de valeur
            for (Object value : this.valueHeuristic.ordering(xi, domaines.get(xi))) {
                Map<Variable, Object> n = new HashMap<>(instantionPartielle);
                n.put(xi, value);
                // Je vérifier si l'instantiation partielle actuelle est cohérente avec les
                // contraintes existantes
                if (isConsistent(n)) {
                    // Si l'instantiation partielle est cohérente, ça continue la recherche
                    // récursivement
                    Map<Variable, Object> R = mac(n, variables, domaines, arc);
                    if (R != null) {
                        return R;
                    }
                }
            }

            variables.add(xi);
            return null;
        }

    }

    @Override
    public Map<Variable, Object> solve() {
        // Crée une instantiation partielle vide pour stocker les variables instanciées
        Map<Variable, Object> instantionPartielle = new HashMap<>();

        // Crée un ensemble de variables non encore instanciées
        Set<Variable> variables = new HashSet<>(super.variables);

        Map<Variable, Set<Object>> domaines = new HashMap<>();
        // Je crée un dictionnaire des domaines pour chaque variable
        for (Variable variable : super.variables) {
            domaines.put(variable, variable.getDomain());
        }
        // Crée un objet ArcConsistency pour utiliser ses méthodes
        ArcConsistency arc = new ArcConsistency(super.contraintes);
        return mac(instantionPartielle, variables, domaines, arc);
    }

}
