package blocksworld;

import java.util.HashSet;
import java.util.Set;

import modelling.Constraint;
import modelling.UnaryConstraint;

public class ConfigurationCroissantes extends BlocksWorldContrainte implements Configuration {

    public ConfigurationCroissantes(int nBlocks, int mPiles) {
        super(nBlocks, mPiles);
    }

    @Override
    public Set<Constraint> getContraintesConfig() {
        // Set<Constraint> contraintes = new
        // HashSet<>(blocksWorldContrainte.getContraintes());
        Set<Constraint> contraintes = new HashSet<>(super.getContraintes());

        FactoryVariable pilesEtBlocs = new FactoryVariable(super.nBlocks, super.mPiles);

        for (int i = 0; i < super.nBlocks; i++) {   // i est un bloc ou (posé sur un bloc)
            Set<Object> possibility = new HashSet<>();
            for (int j = -super.mPiles; j < super.nBlocks; j++) {  // j peut etre posé sur une pile ou sur un bloc
                if (j < i) {
                    possibility.add(j);   // possibility prend toutes les valeurs de son domaine inferieures à i 
                }
            }
            Constraint unaryConstraint = new UnaryConstraint(pilesEtBlocs.getVariableOnb(i), possibility);  // pour une variable i donné, son domaine sera l'ensemble "possibility" correspondant
            contraintes.add(unaryConstraint);

        }
        return contraintes;
    }

}
