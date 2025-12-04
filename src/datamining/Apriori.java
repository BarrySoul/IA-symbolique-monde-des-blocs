package datamining;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;

import modelling.BooleanVariable;

public class Apriori extends AbstractItemsetMiner {

    public Apriori(BooleanDatabase base) {
        super(base);
    }

    public Set<Itemset> frequentSingletons(float frequence) {
        // Je crée un ensemble pour stocker les ensembles d'items fréquents
        Set<Itemset> frequentSingletons = new HashSet<>();

        // Je récupere les items à partir de la base de données
        Set<BooleanVariable> items = super.base.getItems();

        // je parcoure chaque item pour calculer sa fréquence
        for (BooleanVariable item : items) {

            Set<BooleanVariable> singleton = new HashSet<>();
            singleton.add(item);
            // Je calcule la fréquence de l'item avec la méthode frequency
            float frequency = super.frequency(singleton);

            // Si la fréquence de l'item est supérieure ou égale à la fréquence minimale
            // spécifiée,
            // je crée une Itemset avec l'item et sa fréquence, puis l'ajoute à la
            // liste des ensembles d'items fréquents
            if (frequency >= frequence) {
                Itemset itemset = new Itemset(singleton, frequency);
                frequentSingletons.add(itemset);
            }
        }

        // Je retourne l'ensemble des ensembles d'items fréquents
        return frequentSingletons;
    }

    public static SortedSet<BooleanVariable> combine(SortedSet<BooleanVariable> items1,
            SortedSet<BooleanVariable> items2) {
        // Je vérifie si les deux ensembles ont la même taille et ne sont pas vides
        if (items1.size() == items2.size() && (!items1.isEmpty())) {
            // Je récupère des itérateurs pour parcourir les deux ensembles
            Iterator itemIterator1 = items1.iterator();
            Iterator itemIterator2 = items2.iterator();

            // Si les deux derniers éléments sont égaux, retournez null
            if (items1.last().equals(items2.last())) {
                return null;
            }

            // Je parcour les k-1ème éléments
            for (int i = 0; i < items1.size() - 1; i++) {
                // Je récupère les éléments actuels des deux ensembles
                BooleanVariable item1 = (BooleanVariable) itemIterator1.next();
                BooleanVariable item2 = (BooleanVariable) itemIterator2.next();

                // Si les éléments ne sont pas égaux, retournez null
                if (!item1.equals(item2)) {
                    return null;
                }
            }

            // Je crée un nouvel ensemble trié pour les k éléments combinés
            SortedSet<BooleanVariable> itemsSorted = new TreeSet<>(items1); // items1 en argument, permet copier ses
                                                                            // elements dans ce nouvel ensemble
            itemsSorted.addAll(items2);

            // Je retourne l'ensemble trié contenant les k éléments combinés
            return itemsSorted;

        } else {
            // Si les ensembles n'ont pas la même taille ou sont vides, retournez null
            return null;
        }
    }

    public static boolean allSubsetsFrequent(Set<BooleanVariable> items,
            Collection<SortedSet<BooleanVariable>> frequentSets) {

        // Je parcoure tous les éléments de l'ensemble d'items
        for (BooleanVariable item : items) {
            // Je crée un sous-ensemble en supprimant l'élément actuel de l'ensemble
            Set<BooleanVariable> subset = new HashSet<>(items);
            subset.remove(item);

            if (!frequentSets.contains(subset)) {
                return false;
            }
        }
        return true; // Si tous les sous-ensembles sont fréquents, retournez true
    }

    @Override
    public Set<Itemset> extract(float frequence) {
        // Extraction des items fréquents
        List<SortedSet<BooleanVariable>> ensembleList = new ArrayList<>();

        for (Itemset item : this.frequentSingletons(frequence)) {

            SortedSet<BooleanVariable> tab = new TreeSet<>(AbstractItemsetMiner.COMPARATOR);
            Set<BooleanVariable> it = item.getItems();
            tab.add(it.iterator().next());
            ensembleList.add(tab);

        }

        List<SortedSet<BooleanVariable>> k = new ArrayList<>();
        k.addAll(ensembleList);

        // Génération des ensembles fréquents de taille k+1 jusqu'à ce qu'il n'y en ait
        // plus
        while (!k.isEmpty()) {
            // Tant que la liste k n'est pas vide (contient des ensembles de niveau k)
            // je continu à générer des ensembles de niveau k+1 fréquents
            List<SortedSet<BooleanVariable>> kPlus1 = this.niveauKPlus1(k, frequence);

            if (kPlus1.isEmpty()) {
                // Si aucune ensemble de niveau k+1 fréquent n'a été trouvé, je sort de la
                // boucle
                break;
            }

            // J'ajoute les ensembles de niveau k+1 fréquents à la liste ensembleList ()
            ensembleList.addAll(kPlus1);

            // j'efface la liste k (niveaux k courant) pour la préparer à stocker
            // les ensembles de niveau k+1 lors de la prochaine itération
            k.clear();

            // Copier tous les ensembles de niveau k+1 dans la liste k pour les utiliser
            // comme base pour générer les ensembles de niveau k+2 lors de la prochaine
            // itération
            k.addAll(kPlus1);
        }

        return this.convertToItemsets(ensembleList);

    }

    // Méthode pour générer les ensembles d’items k+1 fréquents découverts au
    // niveau k
    public List<SortedSet<BooleanVariable>> niveauKPlus1(List<SortedSet<BooleanVariable>> itemsK, float frequence) {

        Set<SortedSet<BooleanVariable>> tempSet = new HashSet<>();

        List<SortedSet<BooleanVariable>> kPlus1 = new ArrayList<>();

        for (SortedSet<BooleanVariable> i : itemsK) {
            for (SortedSet<BooleanVariable> j : itemsK) {
                SortedSet<BooleanVariable> combine = combine(i, j);
                if (combine != null) {
                    float frequenceCurrent = super.frequency(combine);
                    if (frequenceCurrent >= frequence) {
                        tempSet.add(combine);
                    }
                }
            }
        }
        kPlus1.addAll(tempSet);
        return kPlus1;
    }

    // Méthode pour convertir une liste de "SortedSet<BooleanVariable>"" en ensemble
    // de Itemset
    private Set<Itemset> convertToItemsets(List<SortedSet<BooleanVariable>> ensembleList) {
        Set<Itemset> itemsets = new HashSet<>();

        for (SortedSet<BooleanVariable> i : ensembleList) {
            itemsets.add(new Itemset(i, super.frequency(i)));
        }

        return itemsets;
    }

}
