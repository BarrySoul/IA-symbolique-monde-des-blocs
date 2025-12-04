package cp;

import modelling.Variable;
import modelling.Constraint;
import java.util.Map;
import java.lang.Object;
import java.util.Set;
import java.util.LinkedList;
import java.util.HashMap;

public class BacktrackSolver extends AbstractSolver{

    public BacktrackSolver(Set<Variable> variables,Set<Constraint> contraintes){   
        super(variables,contraintes);
    }

    @Override
    public Map<Variable, Object> solve(){
        Map<Variable, Object> affectation = new HashMap<>();
        if(backTrack(affectation, new LinkedList<>(variables)) != null){
            return affectation;
        }
        return null;
    }

    public Map<Variable, Object> backTrack(Map<Variable, Object> affecPartielle, LinkedList<Variable> listeDeVariablesNonAssignees){
        if(listeDeVariablesNonAssignees.isEmpty()){
            return affecPartielle;  // Cela signifierait que toutes les variables ont été assignées avec succès donc l'affectation partielle sera une solution
        }

        Variable xi = listeDeVariablesNonAssignees.removeFirst();  // On prend(retire) la prémière variable de la liste des variables non assignées
        for (Object val : xi.getDomain()){    // Pour chaque valeur val du domaine de la variable xi:
            affecPartielle.put(xi,val);    // On affecte à la variable xi la prémière valeur val du domaine 

            if(isConsistent(affecPartielle)){   // Si toutes les contraintes sont satisfaites par l'affectation partielle actuelle :
                Map<Variable, Object> solution = backTrack(affecPartielle, listeDeVariablesNonAssignees); // Avec la recursion, l'algorithme continue à explorer plus en profondeur en explorant bien entendu d'autres variables non assigées 
                
                if(solution != null){  // Si la solution renvoyée par la fonction n'est pas nulle, on la retourne
                    return solution;
                }
            }
            //Si les conditions précedentes ne sont pas satifaites,
            affecPartielle.remove(xi);  // On annule l'assignation de xi et la boucle continue avec la prochaine valeur val possible pour xi (donc un retour en arrière )
        }

        // Après avoir exploré toutes les valeurs possibles de xi sans succès,
        listeDeVariablesNonAssignees.addFirst(xi);  // on remet la variable xi en tête de la liste. Donc xi sera réexaminé en prémier lors des iterations suivantes de la boucle for
        
        //Et en fin ... si aucune solution n'a été trouvée après exploration de toutes les valeurs possibles  pour xi !!
        return null;
    }
}