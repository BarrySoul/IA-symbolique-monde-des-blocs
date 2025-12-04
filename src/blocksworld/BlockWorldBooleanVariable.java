package blocksworld;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import modelling.BooleanVariable;

public class BlockWorldBooleanVariable {
    int nBlocks;
    int mPiles;

    public BlockWorldBooleanVariable(int nBlocks, int mPiles) {
        this.nBlocks = nBlocks;
        this.mPiles = mPiles;
    }

    public BooleanVariable getVariableOnb_d(int b, int d) {
        return new BooleanVariable("On" + b + "," + d);
    }

    public BooleanVariable getVariableOnTableb_p(int b, int p) {
        return new BooleanVariable("OnTable" + b + "," + p);
    }

    public BooleanVariable getVariableFixed(int b) {
        return new BooleanVariable("Fixed" + b);
    }

    public BooleanVariable getVariablesFree(int p) {
        return new BooleanVariable("Free" + p);
    }

    // Retourne l'ensemble de toutes les BooleanVariable
    public Set<BooleanVariable> getAllBooleanVariable() {
        // On initialise un ensemble pour stocker toutes les variables booléennes
        Set<BooleanVariable> variables = new HashSet<>();

        // Parcourt tous les blocs
        for (int b = 0; b < this.nBlocks; b++) {
            // Crée et ajoute la variable booléenne 'Fixed' dans l'ensemble des variables
            variables.add(this.getVariableFixed(b));
            // Parcourt à nouveau tous les blocs
            for (int d = 0; d < this.nBlocks; d++) {
                // Vérifie si le bloc actuel est différent du bloc en cours d'itération
                if (b != d) {
                    // Crée et ajoute la variables boolean On b,b' dans l'ensemble des variables
                    variables.add(this.getVariableOnb_d(b, d));
                }

            }
        }

        // Parcourt tous les blocs
        for (int b = 0; b < this.nBlocks; b++) {
            // Et toutes les piles
            for (int p = 0; p < this.mPiles; p++) {
                // Crée et ajoute la variable booléenne OnTable b,p dans l'ensemble des
                // variables
                variables.add(this.getVariableOnTableb_p(b, -(p + 1)));
            }
        }

        // Parcourt toutes les piles
        for (int p = 0; p < this.mPiles; p++) {
            // Crée et ajoute la variable booléenne 'Free p' dans l'ensemble des variables
            variables.add(this.getVariablesFree(-(p + 1)));
        }

        return variables;
    }

    // List<List<Integer>> state représente une liste de piles, et à partir de cela,
    // on récupère l'ensemble des variables boolean
    public Set<BooleanVariable> getStateBooleanVariables(List<List<Integer>> state) {
        Set<BooleanVariable> variables = new HashSet<>();

        // Pour chaque pile
        for (int i = 0; i < state.size(); i++) {
            int pile = -(i + 1);

            // Si la pile est non vide
            if (state.get(i).size() != 0) {
                // On récupère seulement les block tout en bas de la pile
                int blockOnTable = state.get(i).get(0);
                // Ajout de la variable OnTable b, p
                variables.add(this.getVariableOnTableb_p(blockOnTable, pile));
            } else {
                // Ajout de la variable Free p
                // Telle que p appartienne à [-1, .., -(state.size() + 1)]
                variables.add(this.getVariablesFree(pile));
            }

            for (int j = 0; j < state.get(i).size(); j++) {
                // Pour chaque block de la pile
                int block = state.get(i).get(j);

                if (j + 1 < state.get(i).size()) {
                    // On calcule le bloc au-dessus de block
                    int blockEnHaut = state.get(i).get(j + 1);

                    // Ajout de la variable Onb, b'
                    variables.add(this.getVariableOnb_d(blockEnHaut, block));
                    // Ajout de la variable Fixed b
                    variables.add(this.getVariableFixed(block));
                }

            }
        }
        return variables;
    }
}
