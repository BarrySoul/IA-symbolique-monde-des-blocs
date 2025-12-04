package datamining;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;

import modelling.BooleanVariable;

public class Demo {
    public static void main(String[] args) {
        Set<BooleanVariable> items = new HashSet<>();
        items.add(new BooleanVariable("A"));
        items.add(new BooleanVariable("B"));
        items.add(new BooleanVariable("C"));
        items.add(new BooleanVariable("D"));
        items.add(new BooleanVariable("E"));
        BooleanDatabase boolData = new BooleanDatabase(items);
        // Collections.singletonHas(variable, "a")
        Set<BooleanVariable> item1 = new HashSet<>();
        item1.add(new BooleanVariable("A"));
        item1.add(new BooleanVariable("B"));
        item1.add(new BooleanVariable("C"));
        item1.add(new BooleanVariable("D"));
        item1.add(new BooleanVariable("E"));

        boolData.add(item1);
        Set<BooleanVariable> item2 = new HashSet<>();
        item2.add(new BooleanVariable("A"));
        item2.add(new BooleanVariable("C"));
        boolData.add(item2);

        Set<BooleanVariable> item3 = new HashSet<>();
        item3.add(new BooleanVariable("A"));
        item3.add(new BooleanVariable("B"));
        item3.add(new BooleanVariable("C"));
        item3.add(new BooleanVariable("D"));
        boolData.add(item3);

        Set<BooleanVariable> item4 = new HashSet<>();
        item4.add(new BooleanVariable("B"));
        item4.add(new BooleanVariable("C"));
        boolData.add(item4);

        Set<BooleanVariable> item5 = new HashSet<>();
        item5.add(new BooleanVariable("A"));
        item5.add(new BooleanVariable("B"));
        item5.add(new BooleanVariable("C"));
        boolData.add(item5);

        Set<BooleanVariable> item6 = new HashSet<>();
        item6.add(new BooleanVariable("E"));
        boolData.add(item6);

        System.out.println(boolData.getTransactions());

        BruteForceAssociationRuleMiner bruteForceAssociationRuleMiner = new BruteForceAssociationRuleMiner(boolData);
        System.out.println(bruteForceAssociationRuleMiner.extract(0.2f, 0.5f));
        // System.out.println();
        // Apriori apriori = new Apriori(boolData);

        // Set<BooleanVariable> itemTest = new HashSet<>();
        // // itemTest.add(new BooleanVariable("A"));
        // // itemTest.add(new BooleanVariable("B"));
        // itemTest.add(new BooleanVariable("C"));
        // // itemTest.add(new BooleanVariable("D"));
        // // itemTest.add(new BooleanVariable("E"));

        // // SortedSet<BooleanVariable> items1 = new
        // // TreeSet<>(AbstractItemsetMiner.COMPARATOR);

        // // items1.add(new BooleanVariable("A"));

        // // items1.add(new BooleanVariable("C"));
        // // items1.add(new BooleanVariable("B"));
        // // items1.add(new BooleanVariable("E"));

        // // SortedSet<BooleanVariable> items2 = new
        // // TreeSet<>(AbstractItemsetMiner.COMPARATOR);
        // // items2.add(new BooleanVariable("A"));

        // // items2.add(new BooleanVariable("C"));
        // // items2.add(new BooleanVariable("B"));
        // // items2.add(new BooleanVariable("D"));

        // // System.out.println(items1);

        // System.out.println(apriori.frequency(itemTest));
        // System.out.println("\nReturn " + apriori.extract(0.5f));
        // // apriori.test(0.6f);
        // // apriori.extract(0.4f);
    }
}
