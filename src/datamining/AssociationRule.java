package datamining;

import java.util.Set;

import modelling.BooleanVariable;

public class AssociationRule {
    Set<BooleanVariable> premise;
    Set<BooleanVariable> conclusion;
    float frequence;
    float confidence;

    public AssociationRule(Set<BooleanVariable> premise, Set<BooleanVariable> conclusion, float frequence,
            float confidence) {
        this.premise = premise;
        this.conclusion = conclusion;
        this.frequence = frequence;
        this.confidence = confidence;
    }

    public Set<BooleanVariable> getPremise() {
        return this.premise;
    }

    public Set<BooleanVariable> getConclusion() {
        return this.conclusion;
    }

    public float getFrequency() {
        return this.frequence;
    }

    public float getConfidence() {
        return this.confidence;
    }

    @Override
    public String toString() {
        return "(" + this.confidence + " " + this.premise + "--->" + this.conclusion + ")";
    }
}
