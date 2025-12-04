package planning;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Collections;
import java.util.HashMap;

import modelling.Variable;

public class BFSPlanner implements Planner {
    Map<Variable, Object> initialState;
    Set<Action> actions;
    Goal goal;
    boolean activate;
    int sonde;

    public BFSPlanner(Map<Variable, Object> initialState, Set<Action> actions, Goal goal) {
        this.initialState = initialState;
        this.actions = actions;
        this.goal = goal;
        this.activate = false;
        this.sonde = 0;
    }

    // Méthode de recherche en largeur d'abord (BFS)
    public List<Action> BFS(Map<Map<Variable, Object>, Map<Variable, Object>> father,
            Map<Map<Variable, Object>, Action> plan) {

        List<Map<Variable, Object>> closed = new ArrayList<>();
        closed.add(this.initialState);
        List<Map<Variable, Object>> open = new ArrayList<>();
        open.add(this.initialState);
        father.put(initialState, null);

        // Vérifie si l'état initial satisfait l'objectif
        if (this.getGoal().isSatisfiedBy(this.getInitialState())) {
            List<Action> act = new ArrayList<>();
            return act; // Retourne une liste vide si l'objectif est déjà atteint
        }

        Map<Variable, Object> next = null;
        while (open.size() != 0) {
            Map<Variable, Object> instantiation = open.get(0);
            open.remove(0);
            closed.add(instantiation);
            // Si activate est vrai, elle s'incrémente à chaque visite de noeud
            if (this.activate) {
                sonde++;
            }
            for (Action a : this.getAction()) {
                if (a.isApplicable(instantiation)) {
                    next = a.successor(instantiation);
                }
                if (!closed.contains(next) && !open.contains(next)) {
                    father.put(next, instantiation); // Établit la relation parent-enfant (next et l'instantiation)
                    plan.put(next, a); // Enregistre l'action associée à l'état
                    if (this.getGoal().isSatisfiedBy(next)) {

                        return this.get_bfs_plan(father, plan, next); // Retourne le plan BFS si l'objectif est atteint
                    } else {
                        open.add(next); // Ajoute l'état suivant à la liste ouverte
                    }
                }
            }
        }
        return null; // Retourne null si aucune solution n'est trouvée
    }

    // Méthode pour récupérer le plan BFS
    public List<Action> get_bfs_plan(Map<Map<Variable, Object>, Map<Variable, Object>> father,
            Map<Map<Variable, Object>, Action> plan, Map<Variable, Object> goal2) {

        List<Action> BFS_plan = new ArrayList<>();
        while (father.get(goal2) != null) {
            BFS_plan.add(plan.get(goal2));
            goal2 = father.get(goal2);
        }
        Collections.reverse(BFS_plan); // Inverse l'ordre pour obtenir le plan correct
        return BFS_plan;
    }

    @Override
    public List<Action> plan() {
        Map<Map<Variable, Object>, Map<Variable, Object>> father = new HashMap<>();
        Map<Map<Variable, Object>, Action> plan = new HashMap<>();
        return this.BFS(father, plan); // Appelle la méthode BFS pour trouver le plan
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
