package datamining;

import java.util.HashSet;
import java.util.Set;

import modelling.BooleanVariable;

public abstract class AbstractAssociationRuleMiner implements AssociationRuleMiner {

    BooleanDatabase database;

    public AbstractAssociationRuleMiner(BooleanDatabase database) {
        this.database = database;
    }

    @Override
    public BooleanDatabase getDataBase() {
        return this.database;
    }

    public static float frequency(Set<BooleanVariable> items, Set<Itemset> itemsets) {
        for (Itemset itemset : itemsets) {
            if (itemset.getItems().equals(items)) {
                return itemset.getFrequency();
            }
        }

        throw new IllegalArgumentException("L'ensemble d'items n'apparaît pas dans l'ensemble d'itemsets");
    }

    public static float confidence(Set<BooleanVariable> premise, Set<BooleanVariable> conclusion,
            Set<Itemset> frequence) {
        Set<BooleanVariable> premiseUConclusion = new HashSet<>(premise);
        premiseUConclusion.addAll(conclusion);
        float XY = AbstractAssociationRuleMiner.frequency(premiseUConclusion, frequence);
        float Y = AbstractAssociationRuleMiner.frequency(premise, frequence);
        return (float) XY / Y;
    }
}
