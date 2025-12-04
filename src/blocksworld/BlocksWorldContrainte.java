package blocksworld;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import modelling.Constraint;
import modelling.DifferenceConstraint;
import modelling.Implication;

public class BlocksWorldContrainte {
    protected int nBlocks;
    protected int mPiles;

    public BlocksWorldContrainte(int nBlocks, int mPiles) {
        this.nBlocks = nBlocks;
        this.mPiles = mPiles;
    }

    public Set<Constraint> getContraintes() {
        Set<Constraint> contraintes = new HashSet<>();

        FactoryVariable pilesEtBlocs = new FactoryVariable(this.nBlocks, this.mPiles);

        for (int i = 0; i < this.nBlocks; i++) {

            for (int j = 0; j < this.nBlocks; j++) {
                if (i != j) {
                    // Contrainte d'inégalité : les variables ON-i et ON-j ne peuvent pas prendre la
                    // même valeur
                    Constraint diffConstraint = new DifferenceConstraint(pilesEtBlocs.getVariableOnb(i),
                            pilesEtBlocs.getVariableOnb(j));
                    contraintes.add(diffConstraint);

                    // Contrainte d'implication: Si la variable ON-i a la valeur j, alors la
                    // variable FIXED-j doit avoir la valeur true.
                    // Si le bloc i est sur le bloc j, alors le bloc j n'est pas libre.
                    Constraint implicationConstraint = new Implication(pilesEtBlocs.getVariableOnb(i),
                            new HashSet<>(Arrays.asList(j)), pilesEtBlocs.getVariableFixed(j),
                            new HashSet<>(Arrays.asList(true)));
                    contraintes.add(implicationConstraint);

                }

            }
        }

        for (int b = 0; b < this.nBlocks; b++) {
            for (int p = -1; p >= -this.mPiles; p--) {
                // Contrainte d'implication : Si la variable On b a la valeur p, alors la
                // variable Free p doit avoir la valeur false.
                // Si le bloc b est sur la pile p, alors la pile p n'est pas libre.
                Constraint implicationConstraint = new Implication(pilesEtBlocs.getVariableOnb(b),
                        new HashSet<>(Arrays.asList(p)), pilesEtBlocs.getVariablesFree(p),
                        new HashSet<>(Arrays.asList(false)));
                contraintes.add(implicationConstraint);
            }
        }

        return contraintes;
    }

}
