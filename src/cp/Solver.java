package cp;

import modelling.Variable;
import java.util.Map;
import java.lang.Object;

public interface Solver{
    public Map<Variable, Object> solve();
}