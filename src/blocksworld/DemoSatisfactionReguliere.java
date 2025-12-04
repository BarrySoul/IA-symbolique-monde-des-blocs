package blocksworld;

import java.util.Map;
import java.util.Random;
import java.util.Set;

import javax.swing.JFrame;

import bwmodel.BWState;
import bwui.BWComponent;
import bwui.BWIntegerGUI;
import cp.BacktrackSolver;
import cp.HeuristicMACSolver;
import cp.MACSolver;
import cp.NbConstraintsVariableHeuristic;
import cp.RandomValueHeuristic;
import modelling.Constraint;
import modelling.Variable;

public class DemoSatisfactionReguliere {
        public static void main(String[] args) {
                final int BLOCKS = 6;   // final, la valeur de la variable ne peut pas etre modifiée apres cette initialisation 
                final int PILES = 2;

                FactoryVariable pilesEtBlocs = new FactoryVariable(BLOCKS, PILES);
                ConfigurationReguliere configurationReguliere = new ConfigurationReguliere(BLOCKS, PILES);

                Set<Variable> variables = pilesEtBlocs.getAllVariables();

                Set<Constraint> contraintesRegulier = configurationReguliere.getContraintesConfig();
                System.out.println("############## CONFIGURATION BLOCKS WORLD ##############");
                System.out.println("Nombre de contraintes : " + contraintesRegulier.size());
                System.out.println("Nombre de variables : " + variables.size());

                // --------------------------------BacktrackSolver--------------------------------

                BacktrackSolver backtrackSolver = new BacktrackSolver(variables, contraintesRegulier);

                System.out.println("\nRecherche pour BacktrackSolver : ");
                long startTime = System.nanoTime();
                Map<Variable, Object> solveBacktrack = backtrackSolver.solve();
                long endTime = System.nanoTime();
                long durationSolveBacktrack = endTime - startTime;
                System.out.println("Fin de la recherche pour BacktrackSolver : ");

                System.out.println(
                                "Le temps de calcul de 'BacktrackSolver' (Secondes):"
                                                + durationSolveBacktrack / 1_000_000_000.0 + "\n");

                // --------------------------------MACSolver--------------------------------
                MACSolver macSolver = new MACSolver(variables, contraintesRegulier);

                System.out.println("Recherche pour MACSolver : ");
                startTime = System.nanoTime();
                Map<Variable, Object> solveMac = macSolver.solve();
                endTime = System.nanoTime();
                long durationSolveMac = endTime - startTime;
                System.out.println("Fin de la recherche pour MACSolver : ");

                System.out.println(
                                "Le temps de calcul de 'MACSolver' (millisecondes):" + durationSolveMac / 1_000_000.0
                                                + "\n");

                // --------------------------------HeuristicMACSolver--------------------------------
                NbConstraintsVariableHeuristic nbConstraintsVariableHeuristic = new NbConstraintsVariableHeuristic(
                                contraintesRegulier, true);
                Random random = new Random();
                RandomValueHeuristic randomValueHeuristic = new RandomValueHeuristic(random);
                HeuristicMACSolver HeuristicMACSolver = new HeuristicMACSolver(variables, contraintesRegulier,
                                nbConstraintsVariableHeuristic, randomValueHeuristic);

                System.out.println("Recherche pour HeuristicMACSolver : ");
                startTime = System.nanoTime();
                Map<Variable, Object> solveHeuristicMAC = HeuristicMACSolver.solve();
                endTime = System.nanoTime();
                System.out.println("Fin de la recherche pour HeuristicMACSolver : ");

                long durationSolveHeuristicMAC = endTime - startTime;
                System.out.println(
                                "Le temps de calcul de 'HeuristicMACSolver' (millisecondes):"
                                                + durationSolveHeuristicMAC / 1_000_000.0 + "\n");

                // ---------------------------------------------------------------------------------------

                BWIntegerGUI gui = new BWIntegerGUI(BLOCKS);
                JFrame frame = new JFrame("Demo Satisfaction Alterner");
                frame.setSize(800, 600);
                BWState<Integer> bwState = DemoPlanification.makeBWState(solveHeuristicMAC,
                                pilesEtBlocs, BLOCKS);
                BWComponent<Integer> component = gui.getComponent(bwState);
                frame.add(component);
                // frame.pack();
                frame.setVisible(true);
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                System.out.println(solveHeuristicMAC);

        }
}
