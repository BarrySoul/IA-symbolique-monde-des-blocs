package blocksworld;

import java.util.Map;

import modelling.Variable;
import planning.Heuristic;

public class HeuristiqueDifference implements Heuristic {

    Map<Variable, Object> goal;

    public HeuristiqueDifference(Map<Variable, Object> goal) {
        this.goal = goal;
    }

    @Override
    public float estimate(Map<Variable, Object> state) {
        float comptOn = 0;

        for (Variable var : this.goal.keySet()) {
            // On récupère la valeur de goal
            Object goalObject = this.goal.get(var);

            // On récupère la valeur de l'etat
            Object stateObject = state.get(var);

            if (!goalObject.equals(stateObject)) {   // on incremente le compteur si les deux valeurs sont differentes
                comptOn++;
            }
        }
        return comptOn;

    }

}
