package planning;

import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import modelling.Variable;

public class Demo {
        public static void main(String[] args) {
                // Implémentation du 3ème graphe du CM planification (Exercice : appliquez
                // l’algorithme de Dijkstra):

                // Définition du domaine des valeurs possibles
                Set<Object> domaine = new HashSet<>(Set.of("a", "b", "c", "d", "e", "f", "g"));
                Map<Variable, Object> initialState = new HashMap<>();

                // Initialiser l'état initial avec une valeur "a"
                Variable variable = new Variable("State", domaine);
                initialState.put(variable, "a");

                // Définir l'état final (le but) qui "g"
                Map<Variable, Object> stateGoal = new HashMap<>();
                stateGoal.put(variable, "g");
                BasicGoal goal = new BasicGoal(stateGoal);

                // Créer un ensemble d'actions possibles
                Set<Action> actions = new HashSet<>();

                // Définition des transitions d'état possibles avec des coûts
                // A------------------------------------------------
                BasicAction action_a_to_b = new BasicAction(
                                Collections.singletonMap(variable, "a"),
                                Collections.singletonMap(variable, "b"),
                                7);
                actions.add(action_a_to_b);

                BasicAction action_a_to_d = new BasicAction(
                                Collections.singletonMap(variable, "a"),
                                Collections.singletonMap(variable, "d"),
                                5);
                actions.add(action_a_to_d);

                // B-------------------------------------------------
                BasicAction action_b_to_a = new BasicAction(
                                Collections.singletonMap(variable, "b"),
                                Collections.singletonMap(variable, "a"),
                                7);
                actions.add(action_b_to_a);

                BasicAction action_b_to_c = new BasicAction(
                                Collections.singletonMap(variable, "b"),
                                Collections.singletonMap(variable, "c"),
                                8);
                actions.add(action_b_to_c);

                BasicAction action_b_to_d = new BasicAction(
                                Collections.singletonMap(variable, "b"),
                                Collections.singletonMap(variable, "d"),
                                9);
                actions.add(action_b_to_d);

                BasicAction action_b_to_e = new BasicAction(
                                Collections.singletonMap(variable, "b"),
                                Collections.singletonMap(variable, "e"),
                                7);
                actions.add(action_b_to_e);

                // C--------------------------------------------------
                BasicAction action_c_to_b = new BasicAction(
                                Collections.singletonMap(variable, "c"),
                                Collections.singletonMap(variable, "b"),
                                8);
                actions.add(action_c_to_b);

                BasicAction action_c_to_e = new BasicAction(
                                Collections.singletonMap(variable, "c"),
                                Collections.singletonMap(variable, "e"),
                                5);
                actions.add(action_c_to_e);

                // D------------------------------------------------------------
                BasicAction action_d_to_a = new BasicAction(
                                Collections.singletonMap(variable, "d"),
                                Collections.singletonMap(variable, "a"),
                                5);
                actions.add(action_d_to_a);

                BasicAction action_d_to_b = new BasicAction(
                                Collections.singletonMap(variable, "d"),
                                Collections.singletonMap(variable, "b"),
                                9);
                actions.add(action_d_to_b);

                BasicAction action_d_to_e = new BasicAction(
                                Collections.singletonMap(variable, "d"),
                                Collections.singletonMap(variable, "e"),
                                15);
                actions.add(action_d_to_e);

                BasicAction action_d_to_f = new BasicAction(
                                Collections.singletonMap(variable, "d"),
                                Collections.singletonMap(variable, "f"),
                                6);
                actions.add(action_d_to_f);

                // E----------------------------------------------------
                BasicAction action_e_to_b = new BasicAction(
                                Collections.singletonMap(variable, "e"),
                                Collections.singletonMap(variable, "b"),
                                7);
                actions.add(action_e_to_b);

                BasicAction action_e_to_c = new BasicAction(
                                Collections.singletonMap(variable, "e"),
                                Collections.singletonMap(variable, "c"),
                                5);
                actions.add(action_e_to_c);

                BasicAction action_e_to_g = new BasicAction(
                                Collections.singletonMap(variable, "e"),
                                Collections.singletonMap(variable, "g"),
                                9);
                actions.add(action_e_to_g);

                BasicAction action_e_to_f = new BasicAction(
                                Collections.singletonMap(variable, "e"),
                                Collections.singletonMap(variable, "f"),
                                8);
                actions.add(action_e_to_f);

                BasicAction action_e_to_d = new BasicAction(
                                Collections.singletonMap(variable, "e"),
                                Collections.singletonMap(variable, "d"),
                                15);
                actions.add(action_e_to_d);

                // F----------------------------------------------------
                BasicAction action_f_to_d = new BasicAction(
                                Collections.singletonMap(variable, "f"),
                                Collections.singletonMap(variable, "d"),
                                6);
                actions.add(action_f_to_d);

                BasicAction action_f_to_e = new BasicAction(
                                Collections.singletonMap(variable, "f"),
                                Collections.singletonMap(variable, "e"),
                                8);
                actions.add(action_f_to_e);

                BasicAction action_f_to_g = new BasicAction(
                                Collections.singletonMap(variable, "f"),
                                Collections.singletonMap(variable, "g"),
                                11);
                actions.add(action_f_to_g);

                // G------------------------------------------------------
                BasicAction action_g_to_e = new BasicAction(
                                Collections.singletonMap(variable, "g"),
                                Collections.singletonMap(variable, "e"),
                                9);
                actions.add(action_g_to_e);

                BasicAction action_g_to_f = new BasicAction(
                                Collections.singletonMap(variable, "g"),
                                Collections.singletonMap(variable, "f"),
                                11);
                actions.add(action_g_to_f);

                // Instancier différents planificateurs
                DFSPlanner dfs = new DFSPlanner(initialState, actions, goal);
                BFSPlanner bfs = new BFSPlanner(initialState, actions, goal);
                DijkstraPlanner dijkstraPlanner = new DijkstraPlanner(initialState, actions, goal);
                AStarPlanner aStar = new AStarPlanner(initialState, actions, goal, new Heuristic() {

                        @Override
                        public float estimate(Map<Variable, Object> state) {
                                return 0;
                        }

                });

                dfs.activateNodeCount(true);
                bfs.activateNodeCount(true);
                dijkstraPlanner.activateNodeCount(true);
                aStar.activateNodeCount(true);

                List<Action> actionsReturnDFS = dfs.plan();
                List<Action> actionsReturnBFS = bfs.plan();
                List<Action> actionsReturnDijkstar = dijkstraPlanner.plan();
                List<Action> actionsAStar = aStar.plan();

                for (Action i : actionsReturnDijkstar) {
                        System.out.println(i);
                }
                System.out.println("DFS nombres de noeuds explorés : " + dfs.getSonde());
                System.out.println("BFS nombres de noeuds explorés : " + bfs.getSonde());
                System.out.println("DijkstraPlanner nombres de noeuds explorés : " + dijkstraPlanner.getSonde());
                System.out.println("Astart nombres de noeuds explorés : " + aStar.getSonde());

        }
}
