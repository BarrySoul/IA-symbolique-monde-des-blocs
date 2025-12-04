package datamining;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import modelling.BooleanVariable;

public class BooleanDatabase {
    Set<BooleanVariable> items;
    List<Set<BooleanVariable>> transaction;

    public BooleanDatabase(Set<BooleanVariable> items) {
        this.items = items;
        this.transaction = new ArrayList<>();
    }

    public void add(Set<BooleanVariable> booleanVariables) {
        this.transaction.add(booleanVariables);
    }

    public Set<BooleanVariable> getItems() {
        return this.items;
    }

    public List<Set<BooleanVariable>> getTransactions() {
        return this.transaction;
    }

    @Override
    public String toString() {
        return "DataBase(Items : " + this.items + " transaction : " + this.transaction + ")";
    }

}
