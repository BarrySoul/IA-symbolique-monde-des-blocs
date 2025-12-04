package blocksworld;

import java.util.Map;

import modelling.Variable;
import planning.Heuristic;

public class HeuristicMalPlacerFixer implements Heuristic {
    Map<Variable, Object> goal;
    FactoryVariable pilesEtBlocs;

    public HeuristicMalPlacerFixer(Map<Variable, Object> goal, FactoryVariable pilesEtBlocs) {
        this.goal = goal;
        this.pilesEtBlocs = pilesEtBlocs;
    }

    // Le nombre de blocs mal placés
    @Override
    public float estimate(Map<Variable, Object> state) {

        float compt = 0;

        for (int b = 0; b < this.pilesEtBlocs.getNbBlocks(); b++) {
            Variable On_b = this.pilesEtBlocs.getVariableOnb(b);

            Variable fixed_b = this.pilesEtBlocs.getVariableFixed(b);

            // On récupère la valeur de goal
            Object goalObject = this.goal.get(On_b);

            // On récupère la valeur de l'etat
            Object stateObject = state.get(On_b);
            // -------------------------------------------
            Object goalFixed = this.goal.get(fixed_b);

            Object stateFixed = state.get(fixed_b);

            // Si les deux valeurs sont différentes, on incrémente le compteur
            // (Si le bloc est mal placé)
            if (!goalObject.equals(stateObject)) {
                compt++;
            }

            if (!goalFixed.equals(stateFixed)) {
                compt++;
            }
        }

        return compt;
    }

}
