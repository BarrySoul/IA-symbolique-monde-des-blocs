package blocksworld;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import modelling.Constraint;
import modelling.Implication;

public class ConfigurationReguliere extends BlocksWorldContrainte implements Configuration {

    public ConfigurationReguliere(int nBlocks, int mPiles) {
        super(nBlocks, mPiles);
    }

    @Override
    public Set<Constraint> getContraintesConfig() {

        Set<Constraint> contraintes = new HashSet<>(super.getContraintes());
        // Set<Constraint> contraintes = new HashSet<>();

        FactoryVariable pilesEtBlocs = new FactoryVariable(super.nBlocks, super.mPiles);

        Set<Object> domainePile = new HashSet<>();
        for (int p = -1; p >= -super.mPiles; p--) {
            domainePile.add(p);
        }

        for (int i = 0; i < super.nBlocks; i++) {
            for (int j = 0; j < super.nBlocks; j++) {

                if (i != j) {

                    int ecart = i - j;
                    // Exemple : Si On5 est sur [3] --> On3 est sur [1 ou table] car l'écart entre 5
                    // et 3 est de 2, donc le bloc 3 doit forcément être sur 1 ou une table, car
                    // (3 - écart) équivaut à (3 - 2) = 1
                    int blockSousJ = j - ecart;
                    // Si le calcule du block sous j est plus petit que 0 ou plus grand que n je
                    // fais rien
                    if (blockSousJ >= 0 && blockSousJ < super.nBlocks) {  // si la variable(bloc) en dessous de j est un bloc,
                        Set<Object> blockPossible = new HashSet<>(domainePile);
                        blockPossible.add(blockSousJ);     // blockSousJ est l'ensemble de domaine qu'une variable "on" peut prendre
                        Constraint implicationConstraint = new Implication(pilesEtBlocs.getVariableOnb(i),
                                new HashSet<>(Arrays.asList(j)), pilesEtBlocs.getVariableOnb(j), blockPossible);  // si le bloc i est posé sur j, alors le bloc j peut etre posé sur n'importe quel valeur du domaine (soit sur un autre block soit sur une pile)
                        contraintes.add(implicationConstraint);
                    } else {
                        Constraint implicationConstraint = new Implication(pilesEtBlocs.getVariableOnb(i),
                                new HashSet<>(Arrays.asList(j)), pilesEtBlocs.getVariableOnb(j), domainePile);  // Dans ce cas, le bloc i est posé sur le bloc j et ce dernier est forcement posé sur une pile
                        contraintes.add(implicationConstraint);
                    }
                }

            }
        }

        return contraintes;
    }

}
