package blocksworld;

import java.util.*;

import javax.swing.JFrame;
import bwmodel.BWState;
import bwui.*;
import cp.*;
import modelling.*;

public class DemoSatisfactionContraintes {

    static int demanderNombre(Scanner scanner, String text) {
        int nombre = 0;
        while (true) {
            System.out.println(text);
            if (scanner.hasNextInt()) {
                nombre = scanner.nextInt();
                if (nombre >= 0) {
                    break;
                } else {
                    System.out.println("Veuillez entrer un nombre supérieur ou égal à 0.");

                }
            } else {
                System.out.println("Veuillez entrer un nombre valide.");
                scanner.next();
            }
        }
        return nombre;
    }

    public static void main(String[] args) {

        int BLOCKS = 6;
        int PILES = 3;

        Scanner scanner = new Scanner(System.in);

        System.out.println("############## CONFIGURATION BLOCKS WORLD ##############");
        BLOCKS = demanderNombre(scanner, "Entrez le nombre de blocs que vous voulez dans votre monde : ");

        PILES = demanderNombre(scanner, "Entrez le nombre de piles que vous voulez dans votre monde : ");

        FactoryVariable pilesEtBlocs = new FactoryVariable(BLOCKS, PILES);
        ConfigurationReguliere configurationReguliere = new ConfigurationReguliere(BLOCKS, PILES);
        ConfigurationCroissantes configurationCroissantes = new ConfigurationCroissantes(BLOCKS, PILES);
        ConfigurationAlterner configurationAlterner = new ConfigurationAlterner(BLOCKS, PILES);
        ConfigurationUnePile configurationUnePile = new ConfigurationUnePile(BLOCKS, PILES);

        Set<Variable> variables = pilesEtBlocs.getAllVariables();

        Set<Constraint> contraintes = new HashSet<>(configurationAlterner.getContraintes());

        int choix = demanderNombre(scanner, "Voulez-vous une configuration régulière ? (Oui:1/Non:0) : ");

        String textConfig = "";
        if (choix == 1) {
            contraintes.addAll(configurationReguliere.getContraintesConfig());
            textConfig += ", Régulière";
        }

        choix = demanderNombre(scanner, "Voulez-vous une configuration croissante ? (Oui:1/Non:0) : ");

        if (choix == 1) {
            contraintes.addAll(configurationCroissantes.getContraintesConfig());
            textConfig += ", Croissante";
        }

        choix = demanderNombre(scanner, "Voulez-vous une configuration sur une seule pile ? (Oui:1/Non:0) : ");

        if (choix == 1) {
            contraintes.addAll(configurationUnePile.getContraintesConfig());
            textConfig += ", Une Pile";

        }

        choix = demanderNombre(scanner, "Voulez-vous une configuration alternée ? (Oui:1/Non:0) : ");

        if (choix == 1) {
            contraintes.addAll(configurationAlterner.getContraintesConfig());
            textConfig += ", Alternée";

        }

        System.out.println("Nombre de contraintes : " + contraintes.size());
        System.out.println("Nombre de variables : " + variables.size());

        if (textConfig == "") {
            System.out.println("Lancement de la recherche pour une configuration basique");
        } else {
            System.out.println("Lancement de la recherche pour une configuration" + textConfig);
        }

        // --------------------------------BacktrackSolver--------------------------------

        BacktrackSolver backtrackSolver = new BacktrackSolver(variables, contraintes);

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
        MACSolver macSolver = new MACSolver(variables, contraintes);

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
                contraintes, true);
        Random random = new Random();
        RandomValueHeuristic randomValueHeuristic = new RandomValueHeuristic(random);
        HeuristicMACSolver HeuristicMACSolver = new HeuristicMACSolver(variables, contraintes,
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
