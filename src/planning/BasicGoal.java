package planning;

import java.util.Map;

import modelling.Variable;

public class BasicGoal implements Goal {

    Map<Variable, Object> p; // État but pour l'objectif

    public BasicGoal(Map<Variable, Object> p) {  // p est une instanciation partielle
        this.p = p;
    }

    // Vérifie si l'objectif est satisfait par un état s
    @Override
    public boolean isSatisfiedBy(Map<Variable, Object> s) {
        if (s == null) {
            return false;
        } else {
            for (Variable i : this.p.keySet()) {

                Object preconditionValue = this.p.get(i);
                Object stateValue = s.get(i);

                if (!s.containsKey(i)) {
                    return false; // L'objectif n'est pas satisfait si une variable manque dans l'état
                } else {
                    if (!stateValue.equals(preconditionValue)) {
                        return false; // L'objectif n'est pas satisfait si les valeurs des variables ne correspondent
                                      // pas
                    }
                }
            }
            return true; // L'objectif est satisfait si toutes les conditions sont remplies
        }
    }

}
