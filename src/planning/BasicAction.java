package planning;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import modelling.Variable;

public class BasicAction implements Action {
    Map<Variable, Object> p; // Préconditions de l'action
    Map<Variable, Object> e; // Effets de l'action
    int cout;

    public BasicAction(Map<Variable, Object> p, Map<Variable, Object> e, int cout) {
        this.p = p;
        this.e = e;
        this.cout = cout;

    }

    @Override
    public boolean isApplicable(Map<Variable, Object> s) {
        if (s == null) {
            return false;
        } else {
            for (Variable i : this.p.keySet()) {
                Object preconditionValue = this.p.get(i);
                Object stateValue = s.get(i);

                // Vérifie si la variable de précondition existe dans l'état et si sa valeur
                // correspond
                if (!s.containsKey(i) || !stateValue.equals(preconditionValue)) {
                    return false;
                }
            }
            return true; // L'action est applicable si toutes les préconditions sont satisfaites
        }
    }

    // Calcule l'état résultant après l'application de l'action
    @Override
    public Map<Variable, Object> successor(Map<Variable, Object> s) {
        Map<Variable, Object> S2 = new HashMap<>(s);
        if (isApplicable(s)) {
            for (Variable i : this.e.keySet()) {
                S2.put(i, this.e.get(i)); // Met à jour l'état avec les effets de l'action
            }
        }
        return S2; // Renvoie l'état résultant après l'application de l'action
    }

    @Override
    public int getCost() {
        return this.cout;
    }

    @Override
    public String toString() {
        return "p:" + this.p + " ---> e:" + this.e;
    }
}