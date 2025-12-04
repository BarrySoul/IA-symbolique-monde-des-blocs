package planning;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import modelling.Variable;

public class AStarPlanner implements Planner {
    Map<Variable, Object> initialState;
    Set<Action> actions;
    Goal goal;
    Heuristic heuristic;
    boolean activate;
    int sonde;

    public AStarPlanner(Map<Variable, Object> initialState, Set<Action> actions, Goal goal, Heuristic heuristic) {
        this.initialState = initialState;
        this.actions = actions;
        this.goal = goal;
        this.heuristic = heuristic;
        this.activate = false;
        this.sonde = 0;
    }

    // Méthode pour trouver l'etat avec la plus petite distance parmis les open
    public Map<Variable, Object> argmin(Map<Map<Variable, Object>, Float> distance, List<Map<Variable, Object>> open) {
        List<Map<Variable, Object>> order = new ArrayList<>(open);
        if (order.size() == 0) {
            return null;
        } else {
            Map<Variable, Object> minInstantion = order.get(0);
            Float min = distance.get(minInstantion);

            for (Map<Variable, Object> ins : order) {
                if (distance.get(ins) < min) {
                    minInstantion = ins;
                    min = distance.get(ins);
                }
            }
            return minInstantion;
        }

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

    // Méthode principale de l'algorithme Astar
    public List<Action> Astar(Map<Map<Variable, Object>, Action> plan,
            Map<Map<Variable, Object>, Map<Variable, Object>> father, Map<Map<Variable, Object>, Float> distance,
            Map<Map<Variable, Object>, Float> value) {
        List<Map<Variable, Object>> open = new ArrayList<>();
        open.add(this.getInitialState());
        father.put(initialState, null);
        distance.put(initialState, 0.f);
        value.put(initialState, this.heuristic.estimate(initialState));
        while (!open.isEmpty()) {
            Map<Variable, Object> instantiation = argmin(value, open);
            if (this.activate) {
                this.sonde++;
            }
            // Vérifie si l'état actuel satisfait l'objectif
            if (this.getGoal().isSatisfiedBy(instantiation)) {
                return this.get_bfs_plan(father, plan, instantiation); // Retourne le plan basé sur BFS si l'objectif
                                                                       // est atteint
            } else {
                open.remove(instantiation);
                for (Action a : this.getAction()) {

                    if (a.isApplicable(instantiation)) {
                        Map<Variable, Object> next = a.successor(instantiation);
                        // Initialise la distance du prochain état à l'infini s'il n'a pas été exploré
                        if (!distance.containsKey(next)) {
                            distance.put(next, Float.POSITIVE_INFINITY);
                        }
                        // Met à jour la distance si un meilleur chemin est trouvé

                        if (distance.get(next) > (distance.get(instantiation) + a.getCost())) {
                            distance.put(next, (distance.get(instantiation) + a.getCost()));
                            value.put(next, (distance.get(next) + this.heuristic.estimate(next)));
                            father.put(next, instantiation); // Met à jour la relation parent-enfant (next ,
                                                             // instantiation)
                            plan.put(next, a);// Enregistre l'action associée à l'état
                            open.add(next);
                        }
                    }

                }
            }
        }
        return null; // Retourne null si aucune solution n'est trouvée

    }

    @Override
    public List<Action> plan() {
        Map<Map<Variable, Object>, Action> plan = new HashMap<>();
        Map<Map<Variable, Object>, Float> distance = new HashMap<>();
        Map<Map<Variable, Object>, Map<Variable, Object>> father = new HashMap<>();
        Map<Map<Variable, Object>, Float> value = new HashMap<>();

        return Astar(plan, father, distance, value);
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
