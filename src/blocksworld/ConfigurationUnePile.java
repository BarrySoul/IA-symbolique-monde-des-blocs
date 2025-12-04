package blocksworld;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import modelling.Constraint;
import modelling.Implication;

public class ConfigurationUnePile extends BlocksWorldContrainte implements Configuration {

    public ConfigurationUnePile(int nBlocks, int mPiles) {
        super(nBlocks, mPiles);
    }

    @Override
    public Set<Constraint> getContraintesConfig() {
        // On initialise un ensemble pour stocker les contraintes
        Set<Constraint> contraintes = new HashSet<>(super.getContraintes());

        // On crée une instance de PilesEtBlocs pour obtenir des variables liées aux
        // piles et aux blocs
        FactoryVariable pilesEtBlocs = new FactoryVariable(this.nBlocks, this.mPiles);

        // On initialise un ensemble pour le domaine des blocs
        Set<Object> domaineBlock = new HashSet<>();
        for (int i = 0; i < super.nBlocks; i++) {
            domaineBlock.add(i);
        }

        // Pour chaque pile
        for (int p = -super.mPiles; p < 0; p++) {
            // Pour chaque block
            for (int b = 0; b < super.nBlocks; b++) {
                // Si la pile p n'est pas libre alors pour tout b, Onb ne peut prendre comme
                // valeur que [p,0,..,n-1]      ( p car onb aurait pris la valeur de ce dernier (onb posé sur p) c'est pourquoi la pile ne serait pas libre)
                // free p = false ----> Onb = [p,0,..,n-1]
                Set<Object> choixPossible = new HashSet<>(domaineBlock);
                // On supprime le bloc lui-même et j'ajoute la pile concernée
                choixPossible.remove(b);
                choixPossible.add(p);
                Constraint implicationConstraint = new Implication(pilesEtBlocs.getVariablesFree(p),
                        new HashSet<>(Arrays.asList(false)), pilesEtBlocs.getVariableOnb(b), choixPossible);
                contraintes.add(implicationConstraint);
            }
        }
        return contraintes;

    }

}
