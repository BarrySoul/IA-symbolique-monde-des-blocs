package planning;

import modelling.Variable;

import java.util.List;
import java.util.Map;
import java.util.Set;

public interface Planner {
    public List<Action> plan();

    public Map<Variable, Object> getInitialState();

    public Set<Action> getAction();

    public Goal getGoal();

    // Méthode pour activer/désactiver le compteur de noeuds explorés
    public void activateNodeCount(boolean activate);

    // Méthode pour obtenir le nombre de nœuds explorés
    public int getSonde();
}
