package datamining;

import java.util.Comparator;
import java.util.Set;

import modelling.BooleanVariable;

public abstract class AbstractItemsetMiner implements ItemsetMiner {

    BooleanDatabase base;

    public static final Comparator<BooleanVariable> COMPARATOR = (var1, var2) -> var1.getName()
            .compareTo(var2.getName());

    public AbstractItemsetMiner(BooleanDatabase base) {
        this.base = base;
    }

    @Override
    public BooleanDatabase getDatabase() {
        return this.base;
    }

    public float frequency(Set<BooleanVariable> items) {
        int count = 0; // Compteur pour compter combien de fois le sous-ensemble "items" apparaît dans
                       // les transactions

        // Pour chaque transaction dans la base de données
        for (Set<BooleanVariable> transaction : this.base.getTransactions()) {
            // Je vérifie si la transaction contient tous les éléments de "items"
            if (transaction.containsAll(items)) {
                count++; // Elle incrémente le compteur si "items" est un sous-ensemble de la transaction
            }
        }

        // Je calcule la fréquence en divisant le nombre de fois où "items" apparaît par
        // le nombre total de transactions
        return (float) count / this.base.getTransactions().size();
    }

    @Override
    public String toString() {
        return "(items : " + this.base.getItems() + " , transaction : " + this.base.getTransactions() + ")";
    }

}
