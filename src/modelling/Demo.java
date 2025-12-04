package modelling;

import java.util.HashSet;
import java.util.Set;
import java.lang.Object;
import java.util.Map;
import java.util.HashMap;
import java.util.Arrays;

public class Demo{

    public static void main (String[] args){
        
        Variable var1 = new Variable("var1", new HashSet<>(Arrays.asList(1, 2, 3)));
        Variable var2 = new Variable("var2", new HashSet<>(Arrays.asList(2, 3, 4)));

        Constraint diffConstraint = new DifferenceConstraint(var1, var2);
        Constraint implicationConstraint = new Implication(var1, new HashSet<>(Arrays.asList(1, 2)), var2, new HashSet<>(Arrays.asList(3, 4)));
        Constraint unaryConstraint = new UnaryConstraint(var2, new HashSet<>(Arrays.asList(2, 3, 4)));

        Map<Variable, Object> instantiation = new HashMap<>();
        instantiation.put(var1, 1);
        instantiation.put(var2, 3);

        System.out.println("Contrainte de différence satisfaite : " + diffConstraint.isSatisfiedBy(instantiation));
        System.out.println("Contrainte d'implication satisfaite : " + implicationConstraint.isSatisfiedBy(instantiation));
        System.out.println("Contrainte unaire satisfaite : " + unaryConstraint.isSatisfiedBy(instantiation));

        /**Exhibation de cas où les instanciations ne satisfont pas les contraintes */
        Map<Variable, Object> instantiation2 = new HashMap<>();
        instantiation2.put(var1, 1);
        instantiation2.put(var2, 1);

        System.out.println("\nContrainte de différence insatisfaite : " + diffConstraint.isSatisfiedBy(instantiation2));
        System.out.println("Contrainte d'implication insatisfaite : " + implicationConstraint.isSatisfiedBy(instantiation2));
        System.out.println("Contrainte unaire insatisfaite : " + unaryConstraint.isSatisfiedBy(instantiation2));
        
    }
}

