package blocksworld;

import java.util.HashSet;
import java.util.Set;

import modelling.*;

public class FactoryVariable {
    int nBlocks;
    int mPiles;

    public FactoryVariable(int nBlocks, int mPiles) {
        this.nBlocks = nBlocks;
        this.mPiles = mPiles;
    }

    public int getNbBlocks() {
        return this.nBlocks;
    }

    public int getNbPiles() {
        return this.mPiles;
    }

    // Retourne une variable On b
    public Variable getVariableOnb(int b) {

        Set<Object> domaineOnb = new HashSet<>();

        // Le domaine de On b est [-mPile,..,-1,0,..., nBlocks-1] \ {b}
        for (int j = -this.mPiles; j < nBlocks; j++) {

            if (j != b) {
                domaineOnb.add(j);
            }
        }

        return new Variable("ON" + b, domaineOnb);
    }

    // Retourne une variable Fixed b
    public Variable getVariableFixed(int b) {
        return new BooleanVariable("Fixed" + b);
    }

    // Retourne une variable Free p
    public Variable getVariablesFree(int p) {
        return new BooleanVariable("Free" + p);
    }

    // Retourne l'ensemble des variables de type on b
    public Set<Variable> getVariablesOn() {
        Set<Variable> ensembleVariableOn = new HashSet<>();

        // Pour chaque bloc, [0,..., nBlocks-1]
        for (int i = 0; i < this.nBlocks; i++) {
            ensembleVariableOn.add(this.getVariableOnb(i));
        }
        return ensembleVariableOn;
    }

    // Retourne l'ensemble des variables de type Fixed b
    public Set<Variable> getVariablesFixedb() {
        Set<Variable> fixedbVariables = new HashSet<>();
        // Pour chaque bloc, [0,..., nBlocks-1]
        for (int b = 0; b < nBlocks; b++) {
            fixedbVariables.add(this.getVariableFixed(b));
        }
        return fixedbVariables;
    }

    // Retourne l'ensemble des variables de type Free p
    public Set<Variable> getVariablesFreep() {
        // L'ensemble des variables de type Free p
        Set<Variable> freepVariables = new HashSet<>();

        // Pour chaque pile, [-1,.., -mPile]
        for (int i = 0; i < this.mPiles; i++) {
            // Ajoute l'avariable à l'ensemble
            freepVariables.add(this.getVariablesFree(-(i + 1)));
        }
        return freepVariables;
    }

    // Retourne l'ensemble de toutes les valeurs
    public Set<Variable> getAllVariables() {
        Set<Variable> variables = new HashSet<>();
        variables.addAll(this.getVariablesOn());
        variables.addAll(this.getVariablesFixedb());
        variables.addAll(this.getVariablesFreep());

        return variables;
    }

}
