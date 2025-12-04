package datamining;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;

import modelling.BooleanVariable;

public class BruteForceAssociationRuleMiner extends AbstractAssociationRuleMiner {

    public BruteForceAssociationRuleMiner(BooleanDatabase database) {
        super(database);
    }

    @Override
    public Set<AssociationRule> extract(float minFrequency, float minConfidence) {
        // long startTime = System.currentTimeMillis();

        Set<AssociationRule> associationRules = new HashSet<>();
        // J'utilise l'algorithme Apriori pour générer les ensembles d'items fréquents
        Apriori apriori = new Apriori(super.getDataBase());

        Set<Itemset> frequentItemsets = apriori.extract(minFrequency);

        for (Itemset X : frequentItemsets) {
            // Je parcoure tous les ensembles fréquents
            Set<BooleanVariable> XSet = X.getItems();
            // Je génère tous les sous-ensembles de X (Y) pour explorer les règles
            // potentielles
            Set<Set<BooleanVariable>> allCandidatePremises = BruteForceAssociationRuleMiner.allCandidatePremises(XSet);

            if (!allCandidatePremises.isEmpty()) {

                // Je parcours tous les sous-ensembles de X
                for (Set<BooleanVariable> Y : allCandidatePremises) {
                    Set<BooleanVariable> premise = new HashSet<>(XSet);
                    premise.removeAll(Y);

                    if (!premise.isEmpty()) {
                        // Je calcule la confiance
                        float confidence = AbstractAssociationRuleMiner.confidence(premise, XSet, frequentItemsets);

                        if (confidence >= minConfidence) {
                            // Puis crée la règle d'association et ajoutez-la à l'ensemble de règles
                            Set<BooleanVariable> conclusion = new HashSet<>();
                            conclusion.addAll(Y);
                            associationRules
                                    .add(new AssociationRule(premise, conclusion, X.getFrequency(), confidence));

                        }
                    }

                }
            }

        }
        // long endTime = System.currentTimeMillis();
        // long executionTime = endTime - startTime;
        // System.out.println("Temps d'exécution de extract : " + executionTime + "
        // millisecondes");

        return associationRules;
    }

    public static Set<Set<BooleanVariable>> allCandidatePremises(Set<BooleanVariable> items) {

        List<SortedSet<BooleanVariable>> allCandidateList = new ArrayList<>();

        for (BooleanVariable item : items) {

            SortedSet<BooleanVariable> itemsSorted = new TreeSet<>(AbstractItemsetMiner.COMPARATOR);
            itemsSorted.add(item);
            allCandidateList.add(itemsSorted);
        }

        List<SortedSet<BooleanVariable>> k = new ArrayList<>();
        k.addAll(allCandidateList);

        // Génération des ensembles fréquents de taille k+1 jusqu'à ce qu'il n'y en ait
        // plus
        while (!k.isEmpty()) {
            // Tant que la liste k n'est pas vide (contient des ensembles de niveau k)
            // je continu à générer des ensembles de niveau k+1 fréquents
            List<SortedSet<BooleanVariable>> kPlus1 = BruteForceAssociationRuleMiner.niveauKPlus1(k);

            if (kPlus1.isEmpty()) {
                // Si aucune ensemble de niveau k+1 fréquent n'a été trouvé, je sort de la
                // boucle
                break;
            }

            // J'ajoute les ensembles de niveau k+1 fréquents à la liste ensembleList ()
            allCandidateList.addAll(kPlus1);

            // j'efface la liste k (niveaux k courant) pour la préparer à stocker
            // les ensembles de niveau k+1 lors de la prochaine itération
            k.clear();

            // Copier tous les ensembles de niveau k+1 dans la liste k pour les utiliser
            // comme base pour générer les ensembles de niveau k+2 lors de la prochaine
            // itération
            k.addAll(kPlus1);
        }

        allCandidateList.remove(items);

        return new HashSet<>(allCandidateList);
    }

    // Méthode pour générer les ensembles d’items k+1 fréquents découverts au
    // niveau k
    public static List<SortedSet<BooleanVariable>> niveauKPlus1(List<SortedSet<BooleanVariable>> itemsK) {
        // Utilisez un ensemble temporaire pour stocker les ensembles d'items k+1
        // potentiels
        Set<SortedSet<BooleanVariable>> tempSet = new HashSet<>();

        List<SortedSet<BooleanVariable>> kPlus1 = new ArrayList<>();

        for (SortedSet<BooleanVariable> i : itemsK) {
            for (SortedSet<BooleanVariable> j : itemsK) {
                // J'essaye de combiner les ensembles d'items i et j pour obtenir un ensemble
                // d'items k+1
                SortedSet<BooleanVariable> combine = Apriori.combine(i, j);
                // Si l'ensemble d'items k+1 est valide (non null), je l'ajoute à l'ensemble
                // temporair
                if (combine != null) {
                    tempSet.add(combine);
                }
            }
        }
        // J'ajoutez tous les ensembles d'items k+1 valides à la liste kPlus1
        kPlus1.addAll(tempSet);
        return kPlus1;
    }

    @Override
    public String toString() {
        return super.getDataBase().toString();
    }

}
