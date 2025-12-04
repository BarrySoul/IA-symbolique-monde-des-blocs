package planning;

import java.util.Map;
import modelling.Variable;

public interface Action {
    boolean isApplicable(Map<Variable, Object> s);

    Map<Variable, Object> successor(Map<Variable, Object> s);

    int getCost();
}