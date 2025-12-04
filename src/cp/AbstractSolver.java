package cp;

import modelling.Variable;
import modelling.Constraint;
import java.util.Map;
import java.lang.Object;
import java.util.Set;

public abstract class AbstractSolver implements Solver{
    protected Set<Variable> variables;
    protected Set<Constraint> contraintes;

    public AbstractSolver(Set<Variable> variables,Set<Constraint> contraintes){   
        this.variables = variables;
        this.contraintes = contraintes;
    }

    // "For me" =>  une methode concrète d'une classe abstraite peut avoir de corps, contrairement à une methode abstraite
    public boolean isConsistent(Map<Variable, Object> affecPartielle) {      
        for (Constraint contrainte : contraintes) {              // Pour chaque contrainte de l'ensemble des contraintes
            Set<Variable> scope = contrainte.getScope();
            
            // Pour verifier si la portée de la contrainte est un sous-ensemble des variables dans l'affectation partielle
            if (affecPartielle.keySet().containsAll(scope)){
                if (!contrainte.isSatisfiedBy(affecPartielle)) {     // S'il existe, ne serait-ce qu'une contrainte qui n'est pas satisfaite par l'affectation partielle :
                    return false;
                }
            }
            
        }
        return true;
    }


}