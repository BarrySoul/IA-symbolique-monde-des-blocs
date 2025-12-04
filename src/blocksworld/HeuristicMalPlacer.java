package blocksworld;

import java.util.Map;

import modelling.Variable;
import planning.Heuristic;

public class HeuristicMalPlacer implements Heuristic {
    Map<Variable, Object> goal;
    FactoryVariable pilesEtBlocs;

    public HeuristicMalPlacer(Map<Variable, Object> goal, FactoryVariable pilesEtBlocs) {
        this.goal = goal;
        this.pilesEtBlocs = pilesEtBlocs;
    }

    // Le nombre de blocs mal placés
    @Override
    public float estimate(Map<Variable, Object> state) {

        float comptOn = 0;

        for (int b = 0; b < this.pilesEtBlocs.getNbBlocks(); b++) {
            Variable On_b = this.pilesEtBlocs.getVariableOnb(b);

            // On récupère la valeur de goal
            Object goalObject = this.goal.get(On_b);

            // On récupère la valeur de l'etat
            Object stateObject = state.get(On_b);

            // Si les deux valeurs sont différentes, on incrémente le compteur
            // (Si le bloc est mal placé)
            if (!goalObject.equals(stateObject)) {
                comptOn++;
            }

        }

        return comptOn;
    }

}
