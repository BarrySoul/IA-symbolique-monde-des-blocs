package planning;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

import modelling.Variable;

public class DFSPlanner implements Planner {
    Map<Variable, Object> initialState;
    Set<Action> actions;
    Goal goal;
    boolean activate;
    int sonde;

    public DFSPlanner(Map<Variable, Object> initialState, Set<Action> actions, Goal goal) {
        this.initialState = initialState;
        this.actions = actions;
        this.goal = goal;
        this.activate = false;
        this.sonde = 0;
    }

    // Méthode de recherche en profondeur d'abord (DFS)
    public List<Action> DFS(Map<Variable, Object> init, List<Action> plan, List<Map<Variable, Object>> closed) {
        // Si activate est vrai, elle s'incrémente à chaque visite de noeud
        if (this.activate) {

            this.sonde++;
        }
        // Vérifie si l'état actuel satisfait le but si oui elle retourne le plan
        if (this.getGoal().isSatisfiedBy(init)) {
            return plan;
        } else {
            for (Action a : this.actions) {
                if (a.isApplicable(init)) {

                    // Génère l'état suivant en appliquant l'action
                    Map<Variable, Object> next = a.successor(init);

                    if (!closed.contains(next)) {
                        // Ajoute l'action à la liste du plan et l'état à la liste fermée
                        plan.add(a);
                        closed.add(next);
                        List<Action> subplan = DFS(next, plan, closed);
                        if (!(subplan == null)) {
                            return subplan;
                        } else {
                            // Si le sous-plan est nul elle retire la dernière action ajoutée
                            int taille = plan.size() - 1;
                            plan.remove(taille);
                        }
                    }
                }
            }
            return null; // Retourne null si aucune solution n'est trouvée
        }

    }

    @Override
    public List<Action> plan() {
        List<Map<Variable, Object>> close = new ArrayList<>();
        List<Action> act = new ArrayList<>();
        close.add(this.initialState);
        // Appelle la méthode DFS pour trouver le plan
        return this.DFS(this.getInitialState(), act, close);
    }

    @Override
    public Map<Variable, Object> getInitialState() {
        return this.initialState;
    }

    @Override
    public Set<Action> getAction() {
        return this.actions;
    }

    @Override
    public Goal getGoal() {
        return this.goal;
    }

    @Override
    public void activateNodeCount(boolean activate) {
        this.activate = activate;
    }

    @Override
    public int getSonde() {
        return this.sonde;
    }

}
