import java.util.Map;
import java.util.Set;

public interface TRAI_26_X6 {

    /**
     * Return which sets intersect each other.
     * Result is a map that has a key for each set of the input, and the value for
     * that key is a set of those other sets that interset with that set.
     * @param SS input (set of sets)
     * @return map showing the intersecting sets of each input set
     * @param <E> element type
     */
    public <E> Map<Set<E>, Set<Set<E>>> intersectingSets(Set<Set<E>> SS);
}
