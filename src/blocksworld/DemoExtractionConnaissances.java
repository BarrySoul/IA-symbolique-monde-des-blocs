package blocksworld;

import java.util.List;
import java.util.Random;
import java.util.Set;

import bwgeneratordemo.Demo;
import datamining.Apriori;
import datamining.AssociationRule;
import datamining.BooleanDatabase;
import datamining.BruteForceAssociationRuleMiner;
import datamining.Itemset;
import modelling.BooleanVariable;

public class DemoExtractionConnaissances {
    public static void main(String[] args) {
        final int BLOCKS = 10;
        final int PILES = 10;

        int n = 10_000;
        BlockWorldBooleanVariable blockWorldBooleanVariable = new BlockWorldBooleanVariable(BLOCKS, PILES);

        BooleanDatabase boolData = new BooleanDatabase(blockWorldBooleanVariable.getAllBooleanVariable());

        Random random = new Random();

        for (int i = 0; i < n; i++) {
            // Drawing a state at random
            List<List<Integer>> state = Demo.getState(random);
            // Converting state to instance
            Set<BooleanVariable> instance = blockWorldBooleanVariable.getStateBooleanVariables(state);
            // Adding state to database
            boolData.add(instance);
        }

        Apriori apriori = new Apriori(boolData);
        System.out.println("Extraction de motifs : ");
        long startTimeItems = System.nanoTime();
        Set<Itemset> items = apriori.extract((float) 2 / 3);
        long endTimeItems = System.nanoTime();
        System.out.println("Fin de l'extraction de motifs : \n");
        long durationMotifs = endTimeItems - startTimeItems;

        BruteForceAssociationRuleMiner bruteForceAssociationRuleMiner = new BruteForceAssociationRuleMiner(boolData);
        System.out.println("Extraction de règles d'association : ");
        long startTime = System.nanoTime();
        Set<AssociationRule> associationRule = bruteForceAssociationRuleMiner.extract((float) 2 / 3, 0.95f);
        long endTime = System.nanoTime();
        System.out.println("Fin de l'extraction de règle d'association : \n");

        long durationAssociationRule = endTime - startTime;

        float totalSecondsMotif = (float) (durationMotifs / 1_000_000_000.0);
        float totalSecondsRule = (float) (durationAssociationRule / 1_000_000_000.0);

        System.out.println(
                "Le temps de calcul de l'extraction de motifs (en secondes) :  " + totalSecondsMotif);
        System.out.println(
                "Le temps de calcul de l'extraction de règle d'association (en secondes) :  " + totalSecondsRule
                        + "\n");
        System.out.println("Ensemble de motifs :\n" + items);
        System.out.println("\n\nEnsemble de regles d'association :\n" + associationRule);

    }
}
