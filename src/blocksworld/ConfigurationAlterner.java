package blocksworld;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import modelling.Constraint;
import modelling.Implication;

public class ConfigurationAlterner extends BlocksWorldContrainte implements Configuration {

    public ConfigurationAlterner(int nBlocks, int mPiles) {
        super(nBlocks, mPiles);
    }

    @Override
    public Set<Constraint> getContraintesConfig() {
        // On initialise un ensemble pour stocker les contraintes
        Set<Constraint> contraintes = new HashSet<>(super.getContraintes());

        // On crée une instance de FactoryVariable pour obtenir des variables liées aux
        // piles et aux blocs
        FactoryVariable pilesEtBlocs = new FactoryVariable(this.nBlocks, this.mPiles);

        // Pour chaque pile
        for (int p = 0; p < super.mPiles - 1; p++) {
            // Si la pile p n'est pas libre, alors la pile adjacente à la pile p est libre
            // Si free p = false ---> free p + 1 = true
            Constraint implicationConstraint = new Implication(pilesEtBlocs.getVariablesFree(-(p + 1)),
                    new HashSet<>(Arrays.asList(false)), pilesEtBlocs.getVariablesFree(-(p + 2)),
                    new HashSet<>(Arrays.asList(true)));
            contraintes.add(implicationConstraint);
        }

        return contraintes;
    }

}
