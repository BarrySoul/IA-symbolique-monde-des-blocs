package blocksworld;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.swing.JFrame;

import bwmodel.BWState;
import bwmodel.BWStateBuilder;
import bwui.BWComponent;
import bwui.BWIntegerGUI;

import modelling.Variable;
import planning.*;

public class DemoPlanification {

        public static Map<Variable, Object> getInstanciationList(List<List<Integer>> state,
                        FactoryVariable pilesEtBlocs) {
                Map<Variable, Object> instanciation = new HashMap<>();

                for (int i = 0; i < state.size(); i++) {
                        int pile = -(i + 1);

                        if (state.get(i).size() == 0) {
                                // Si la pile est vide, elle est donc libre (Free p)
                                instanciation.put(pilesEtBlocs.getVariablesFree(pile), true);
                        } else {
                                // On récupère les blocs qui sont sur une table
                                int blockOnTable = state.get(i).get(0);
                                // Si la pile n'est pas vide, elle n'est donc pas libre (Free p)
                                instanciation.put(pilesEtBlocs.getVariablesFree(pile), false);
                                // Le premier bloc est sur une pile (On b)
                                instanciation.put(pilesEtBlocs.getVariableOnb(blockOnTable), pile);
                                // Le dernier bloc est toujours libre (Fixed b)
                                int dernierBloc = state.get(i).size() - 1;
                                instanciation.put(pilesEtBlocs.getVariableFixed(state.get(i).get(dernierBloc)),
                                                false);
                        }
                        for (int j = 0; j < state.get(i).size(); j++) {
                                int blockHaut = state.get(i).get(j);
                                // S'il y a un bloc en dessous de blockHaut
                                if (j - 1 >= 0) {
                                        int blockBas = state.get(i).get(j - 1);
                                        // Le bloc du bas n'est pas libre (Fixed b)
                                        instanciation.put(pilesEtBlocs.getVariableFixed(blockBas), true);
                                        // Le bloc du haut va sur celui du bas (On b)
                                        instanciation.put(pilesEtBlocs.getVariableOnb(blockHaut), blockBas);
                                }

                        }
                }
                return instanciation;
        }

        public static BWState<Integer> makeBWState(Map<Variable, Object> instanciation, FactoryVariable pilesEtBlocs,
                        int n) {
                // Building state
                BWStateBuilder<Integer> builder = BWStateBuilder.makeBuilder(n);
                for (int b = 0; b < n; b++) {
                        Variable onB = pilesEtBlocs.getVariableOnb(b); // get instance of Variable for "on_b"
                        int under = (int) instanciation.get(onB);
                        if (under >= 0) { // if the value is a block (as opposed to a stack)
                                builder.setOn(b, under);
                        }
                }
                BWState<Integer> state = builder.getState();
                return state;

        }

        public static void main(String[] args) {
                final int BLOCKS = 4;
                final int PILES = 5;

                FactoryVariable pilesEtBlocs = new FactoryVariable(BLOCKS, PILES);

                // Configuration initiale.
                // [0]
                // [2]
                // [1][3]
                // -5 -4 -3 -2 -1
                List<List<Integer>> configInit = new ArrayList<>();
                configInit.add(Arrays.asList());
                configInit.add(Arrays.asList());
                configInit.add(Arrays.asList());
                configInit.add(Arrays.asList(3));
                configInit.add(Arrays.asList(1, 2, 0));

                Map<Variable, Object> initiale = getInstanciationList(configInit, pilesEtBlocs);

                // Configuration souhaitée.
                //
                // ---[0]
                // ---[3][2][1]
                // -5 -4 -3 -2 -1
                List<List<Integer>> configGoal = new ArrayList<>();
                configGoal.add(Arrays.asList());
                configGoal.add(Arrays.asList(1));
                configGoal.add(Arrays.asList(2));
                configGoal.add(Arrays.asList(3, 0));
                configGoal.add(Arrays.asList());

                Map<Variable, Object> goal = getInstanciationList(configGoal, pilesEtBlocs);

                BasicGoal basicGoal = new BasicGoal(goal);

                BlocksWorldAction blocksWorldAction = new BlocksWorldAction(BLOCKS, PILES);
                Set<Action> actions = blocksWorldAction.getActions();

                DFSPlanner dfs = new DFSPlanner(initiale, actions, basicGoal);
                BFSPlanner bfs = new BFSPlanner(initiale, actions, basicGoal);
                DijkstraPlanner dijkstraPlanner = new DijkstraPlanner(initiale, actions,
                                basicGoal);

                HeuristicMalPlacer heuristicBlocksWorld = new HeuristicMalPlacer(goal,
                                pilesEtBlocs);

                HeuristiqueDifference heuristiqueDifference = new HeuristiqueDifference(goal);

                AStarPlanner aStar = new AStarPlanner(initiale, actions, basicGoal,
                                heuristiqueDifference);

                dfs.activateNodeCount(true);
                bfs.activateNodeCount(true);
                dijkstraPlanner.activateNodeCount(true);
                aStar.activateNodeCount(true);

                System.out.println("Recherche pour DFS : ");
                long startTime = System.nanoTime();
                List<Action> actionsReturnDFS = dfs.plan();
                long endTime = System.nanoTime();
                long durationDFS = endTime - startTime;
                System.out.println("Fin de la recherche pour DFS : \n");

                // Mesurer le temps pour BFS
                System.out.println("Recherche pour BFS : ");
                startTime = System.nanoTime();
                List<Action> actionsReturnBFS = bfs.plan();
                endTime = System.nanoTime();
                long durationBFS = endTime - startTime;
                System.out.println("Fin de la recherche pour BFS : \n");

                // Mesurer le temps pour Dijkstra
                System.out.println("Recherche pour Dijkstra : ");
                startTime = System.nanoTime();
                List<Action> actionsReturnDijkstra = dijkstraPlanner.plan();
                endTime = System.nanoTime();
                long durationDijkstar = endTime - startTime;
                System.out.println("Fin de la recherche pour Dijkstra : \n");

                // Mesurer le temps pour A*
                System.out.println("Recherche pour A* : ");
                startTime = System.nanoTime();
                List<Action> actionsAStar = aStar.plan();
                endTime = System.nanoTime();
                long durationAStar = endTime - startTime;
                System.out.println("Fin de recherche pour A* : \n");

                System.out.println(
                                "DFS nombres de noeuds explorés : " + dfs.getSonde()
                                                + " et le temps de calcul (millisecondes): "
                                                + durationDFS / 1_000_000.0);

                System.out.println(
                                "BFS nombres de noeuds explorés : " + bfs.getSonde()
                                                + " et le temps de calcul (millisecondes): "
                                                + durationBFS / 1_000_000.0);

                System.out.println("DijkstraPlanner nombres de noeuds explorés : " +
                                dijkstraPlanner.getSonde()
                                + " et le temps de calcul (millisecondes): " + durationDijkstar /
                                                1_000_000.0);

                System.out.println(
                                "Astart nombres de noeuds explorés : " + aStar.getSonde()
                                                + " et le temps de calcul (millisecondes): "
                                                + durationAStar / 1_000_000.0 + "\n");

                // --------------------------------------------------------------------------
                Map<Variable, Object> state = new HashMap<>(initiale);

                BWIntegerGUI gui = new BWIntegerGUI(BLOCKS);
                JFrame frame = new JFrame("DemoPlanification");
                frame.setSize(800, 600);

                BWState<Integer> bwState = makeBWState(initiale,
                                pilesEtBlocs, BLOCKS);
                BWComponent<Integer> component = gui.getComponent(bwState);
                frame.add(component);
                // frame.pack();
                frame.setVisible(true);
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

                if (actionsAStar != null) {
                        // Playing plan
                        for (Action a : actionsAStar) {
                                System.out.println("Action : " + a);
                                try {
                                        Thread.sleep(1_000);
                                } catch (InterruptedException e) {
                                        e.printStackTrace();
                                }
                                state = a.successor(state);
                                component.setState(DemoPlanification.makeBWState(state, pilesEtBlocs,
                                                BLOCKS));
                        }
                        System.out.println("\nSimulation of plan: done.");
                } else {
                        System.out.println("Aucun plan trouvé");
                }

                // System.out.println(configInit);

                // System.out.println(configGoal);

                // System.out.println(initiale);

        }

}
