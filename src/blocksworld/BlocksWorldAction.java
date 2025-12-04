package blocksworld;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import modelling.Variable;
import planning.Action;
import planning.BasicAction;

public class BlocksWorldAction {
    int nBlocks;
    int mPiles;

    public BlocksWorldAction(int nBlocks, int mPiles) {
        this.nBlocks = nBlocks;
        this.mPiles = mPiles;
    }

    public Set<Action> getActions() {
        Set<Action> actions = new HashSet<>();
        FactoryVariable pilesEtBlocs = new FactoryVariable(this.nBlocks, this.mPiles);

        // b : le bloc que je déplace ; i : position initiale ; d : position de
        // destination
        for (int b = 0; b < this.nBlocks; b++) {
            // Je parcours tout l'ensemble {-m, ..., -1, 0, ..., n - 1}
            for (int i = -this.mPiles; i < this.nBlocks; i++) {
                // Je parcours tout l'ensemble {-m, ..., -1, 0, ..., n - 1}
                for (int d = -this.mPiles; d < this.nBlocks; d++) {
                    Map<Variable, Object> precondition = new HashMap<>();
                    Map<Variable, Object> effet = new HashMap<>();

                    // Action1
                    // Déplacer un bloc b du dessus d’un bloc i vers le dessus d’un bloc d
                    if (i >= 0 && d >= 0) {
                        precondition.put(pilesEtBlocs.getVariableOnb(b), i);
                        precondition.put(pilesEtBlocs.getVariableFixed(b), false);
                        precondition.put(pilesEtBlocs.getVariableFixed(d), false);

                        effet.put(pilesEtBlocs.getVariableOnb(b), d);
                        effet.put(pilesEtBlocs.getVariableFixed(i), false);
                        effet.put(pilesEtBlocs.getVariableFixed(d), true);
                    }
                    // Action2
                    // Déplacer un bloc b du dessus d’un bloc i vers une pile vide d
                    else if (i >= 0 && d < 0) {
                        precondition.put(pilesEtBlocs.getVariableOnb(b), i);
                        precondition.put(pilesEtBlocs.getVariableFixed(b), false);
                        precondition.put(pilesEtBlocs.getVariablesFree(d), true);

                        effet.put(pilesEtBlocs.getVariableOnb(b), d);
                        effet.put(pilesEtBlocs.getVariableFixed(i), false);
                        effet.put(pilesEtBlocs.getVariablesFree(d), false);

                    }
                    // Action3
                    // Déplacer un bloc b du dessous d’une pile p vers le dessus d’un bloc b
                    else if (i < 0 && d >= 0) {
                        precondition.put(pilesEtBlocs.getVariableOnb(b), i);
                        precondition.put(pilesEtBlocs.getVariableFixed(b), false);
                        precondition.put(pilesEtBlocs.getVariableFixed(d), false);

                        effet.put(pilesEtBlocs.getVariableOnb(b), d);
                        effet.put(pilesEtBlocs.getVariableFixed(d), true);
                        effet.put(pilesEtBlocs.getVariablesFree(i), true);
                    }
                    // Action4
                    // Déplacer un bloc b du dessous d’une pile p vers une pile vide p
                    else {
                        precondition.put(pilesEtBlocs.getVariableOnb(b), i);
                        precondition.put(pilesEtBlocs.getVariableFixed(b), false);
                        precondition.put(pilesEtBlocs.getVariablesFree(d), true);

                        effet.put(pilesEtBlocs.getVariableOnb(b), d);
                        effet.put(pilesEtBlocs.getVariablesFree(d), false);
                        effet.put(pilesEtBlocs.getVariablesFree(i), true);
                    }
                    actions.add(new BasicAction(precondition, effet, 1));

                }
            }

        }

        return actions;
    }
}