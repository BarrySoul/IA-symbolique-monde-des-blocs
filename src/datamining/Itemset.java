package datamining;

import java.util.Set;

import modelling.BooleanVariable;

public class Itemset {
    Set<BooleanVariable> itmes;
    float frequence;

    public Itemset(Set<BooleanVariable> itmes, float frequence) {
        this.itmes = itmes;
        this.frequence = frequence;
    }

    public Set<BooleanVariable> getItems() {
        return this.itmes;
    }

    public float getFrequency() {
        return this.frequence;
    }

    @Override
    public String toString() {
        return "(items : " + this.itmes + " , fréquence : " + this.frequence + ")";
    }

}
