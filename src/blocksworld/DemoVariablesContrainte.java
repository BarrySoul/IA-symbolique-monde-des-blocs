package blocksworld;

import java.util.ArrayList;
import java.util.Arrays;

import java.util.List;
import java.util.Map;
import modelling.Constraint;
import modelling.Variable;

public class DemoVariablesContrainte {

    /**
     * Vérifie si un monde de blocs satisfait toutes les contraintes d'une
     * configuration donnée.
     *
     * @param config     La configuration contenant les contraintes à vérifier.
     * @param blockWorld L'instance à évaluer.
     * @return True si toutes les contraintes sont satisfaites, sinon False.
     */
    public static boolean satisfactionContraintes(Configuration config, Map<Variable, Object> blockWorld) {

        boolean test = true;
        // Parcourt toutes les contraintes de la configuration
        for (Constraint contrainte : config.getContraintesConfig()) {
            // Vérifie si la contrainte est satisfaite par le monde de blocs actuel
            test = test && contrainte.isSatisfiedBy(blockWorld);
        }
        // Retourne le résultat global de la satisfaction des contrainte
        return test;
    }

    public static void main(String[] args) {
        final int BLOCKS = 10;
        final int PILES = 7;

        FactoryVariable pilesEtBlocs = new FactoryVariable(BLOCKS, PILES);

        ConfigurationReguliere configurationReguliere = new ConfigurationReguliere(BLOCKS, PILES);
        ConfigurationCroissantes configurationCroissante = new ConfigurationCroissantes(BLOCKS, PILES);
        ConfigurationAlterner configurationAlterner = new ConfigurationAlterner(BLOCKS, PILES);
        ConfigurationUnePile configurationUnePile = new ConfigurationUnePile(BLOCKS, PILES);

        // --------------------------------------------------------------------------------------------
        List<List<List<Integer>>> listMondeBloc = new ArrayList<>();
        // Regulier
        List<List<Integer>> configRegulier = new ArrayList<>();
        configRegulier.add(Arrays.asList(1, 3, 5, 7));
        configRegulier.add(Arrays.asList(8, 4, 0));
        configRegulier.add(Arrays.asList(2, 9));
        configRegulier.add(Arrays.asList(6));
        configRegulier.add(Arrays.asList());
        configRegulier.add(Arrays.asList());
        configRegulier.add(Arrays.asList());

        listMondeBloc.add(configRegulier);

        // Croissante et Régulier
        List<List<Integer>> configCroisantRegulier = new ArrayList<>();
        configCroisantRegulier.add(Arrays.asList(1, 3, 5, 7));
        configCroisantRegulier.add(Arrays.asList(0, 4, 8));
        configCroisantRegulier.add(Arrays.asList(2, 9));
        configCroisantRegulier.add(Arrays.asList(6));
        configCroisantRegulier.add(Arrays.asList());
        configCroisantRegulier.add(Arrays.asList());
        configCroisantRegulier.add(Arrays.asList());
        listMondeBloc.add(configCroisantRegulier);

        // Une pile
        List<List<Integer>> configUnePile = new ArrayList<>();
        configUnePile.add(Arrays.asList(1, 3, 5, 7, 6, 2, 9, 0, 4, 8));
        configUnePile.add(Arrays.asList());
        configUnePile.add(Arrays.asList());
        configUnePile.add(Arrays.asList());
        configUnePile.add(Arrays.asList());
        configUnePile.add(Arrays.asList());
        configUnePile.add(Arrays.asList());
        listMondeBloc.add(configUnePile);

        // Alterner pile
        List<List<Integer>> configAlterner = new ArrayList<>();
        configAlterner.add(Arrays.asList(1, 3, 5, 0));
        configAlterner.add(Arrays.asList());
        configAlterner.add(Arrays.asList(7, 6));
        configAlterner.add(Arrays.asList());
        configAlterner.add(Arrays.asList(2, 9));
        configAlterner.add(Arrays.asList());
        configAlterner.add(Arrays.asList(4, 8));
        listMondeBloc.add(configAlterner);

        List<List<Integer>> configAll = new ArrayList<>();
        configAll.add(Arrays.asList(0, 1, 2, 3, 4, 5, 6, 7, 8, 9));
        configAll.add(Arrays.asList());
        configAll.add(Arrays.asList());
        configAll.add(Arrays.asList());
        configAll.add(Arrays.asList());
        configAll.add(Arrays.asList());
        configAll.add(Arrays.asList());
        listMondeBloc.add(configAll);

        for (List<List<Integer>> mondeBloc : listMondeBloc) {

            System.out.println("Monde : " + mondeBloc);

            Map<Variable, Object> CONFIGU = DemoPlanification.getInstanciationList(mondeBloc,
                    pilesEtBlocs);
            // ---------------------------Contraintes régulière----------------------------

            System.out.println("Satisfait toutes les contraintes régulière : "
                    + satisfactionContraintes(configurationReguliere, CONFIGU));

            // ---------------------------Contraintes croissante----------------------------

            System.out.println("Satisfait toutes les contraintes croissante : " +
                    satisfactionContraintes(configurationCroissante, CONFIGU));

            // ---------------------------Contraintes croissante----------------------------

            System.out.println("Satisfait toutes les contraintes Alterner : " +
                    satisfactionContraintes(configurationAlterner, CONFIGU));

            // ---------------------------Contraintes croissante----------------------------

            System.out.println("Satisfait toutes les contraintes une pile : " +
                    satisfactionContraintes(configurationUnePile, CONFIGU) + "\n");
        }

    }
}
