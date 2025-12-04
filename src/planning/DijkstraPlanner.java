package planning;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import modelling.Variable;

public class DijkstraPlanner implements Planner {
    Map<Variable, Object> initialState;
    Set<Action> actions;
    Goal goal;
    Boolean activate;
    int sonde;

    public DijkstraPlanner(Map<Variable, Object> initialState, Set<Action> actions, Goal goal) {
        this.initialState = initialState;
        this.actions = actions;
        this.goal = goal;
        this.activate = false;
        this.sonde = 0;
    }

    // Méthode pour trouver l'etat avec la plus petite distance parmis les open
    public Map<Variable, Object> argmin(Map<Map<Variable, Object>, Float> distance, List<Map<Variable, Object>> open) {
        List<Map<Variable, Object>> order = new ArrayList<>(open);
        if (order.size() == 0) {
            return null; // Retourne null si la liste est vide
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

    // Méthode pour trouver l'élément avec la plus petite distance en fonction du
    // coup de l'action
    public List<Action> Dijkstra(Map<Map<Variable, Object>, Action> plan, Map<Map<Variable, Object>, Float> distance,
            Map<Map<Variable, Object>, Map<Variable, Object>> father) {
        List<Map<Variable, Object>> goals = new ArrayList<>();
        father.put(this.getInitialState(), null);
        distance.put(this.getInitialState(), 0.f);
        List<Map<Variable, Object>> open = new ArrayList<>();
        open.add(this.getInitialState());

        while (open.size() != 0) {
            // Sélectionne l'état avec la plus petite distance
            Map<Variable, Object> instantiation = argmin(distance, open);
            open.remove(instantiation);
            if (this.activate) {
                this.sonde++;
            }
            // Vérifie si l'état actuel satisfait l'objecti
            if (this.getGoal().isSatisfiedBy(instantiation)) {
                goals.add(instantiation);
            }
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
                        father.put(next, instantiation); // Met à jour la relation parent-enfant

                        plan.put(next, a); // Enregistre l'action associée à l'état

                        open.add(next);// Ajoute le prochain état à la liste ouverte
                    }
                }

            }
        }

        if (goals.isEmpty()) {
            return null; // Retourne null si aucune solution n'est trouvée
        } else {

            return get_dijkstra_plan(father, plan, goals, distance); // Retourne le plan de Dijkstra
        }
    }

    // Méthode pour obtenir le plan Dijkstra dans l'ordre
    public List<Action> get_dijkstra_plan(Map<Map<Variable, Object>, Map<Variable, Object>> father,
            Map<Map<Variable, Object>, Action> plan, List<Map<Variable, Object>> goals,
            Map<Map<Variable, Object>, Float> distance) {

        List<Action> DIJ_plan = new ArrayList<>();
        Map<Variable, Object> goal2 = argmin(distance, goals);
        while (father.get(goal2) != null) {
            DIJ_plan.add(plan.get(goal2));
            goal2 = father.get(goal2);
        }

        Collections.reverse(DIJ_plan); // Inverse l'ordre pour obtenir le plan correct

        return DIJ_plan;
    }

    @Override
    public List<Action> plan() {
        Map<Map<Variable, Object>, Action> plan = new HashMap<>();
        Map<Map<Variable, Object>, Float> distance = new HashMap<>();
        Map<Map<Variable, Object>, Map<Variable, Object>> father = new HashMap<>();
        return this.Dijkstra(plan, distance, father); // Appelle la méthode Dijkstra pour trouver le plan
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
