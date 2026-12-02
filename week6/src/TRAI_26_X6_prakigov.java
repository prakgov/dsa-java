import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class TRAI_26_X6_prakigov implements TRAI_26_X6 {
  /**
   * SELF-EVALUATION HERE:
   * This was a challenging and complicated three-level nested comparison in reference with the outermost element.
   * Building the logic of the problem based on an example (below) helped realise the implementation.
   * Although the logic was clear in my head it was not clear until I traced it with an example.
   * The only regret is that I did not have enough time to implement the 'reverse linking' that would have improved the efficiency of the algorithm partly.
   * Also, the tracing lead to a mix of pseudocode and implementation. Hence, just traced out the entire implementation instead.
   * 
   * Time Complexity: O(n * m), since for each element in setK (outer loop) the inner loop runs n times and in worst case the for loop will run through all elements in setK, which is m elements from all input sets. Assuming all Hash Set operations average as constant time.
   * Space Complexity: O(n^2), since in the worst case every set would intersect with every other set. Resulting in n value sets for n input sets.
   * 
   * time complexity parameters: 
   * n = number of input sets,
   * m = _combined_ number of elements in all input sets
  */
  
  /**
   * Example Trace for building the logic:
  Input: { {1,2}, {3,4}, {1,5}, {4,7} }

  - Mark all sets as the keys in the result.
  - Verify if '1' from set1 occurs in any sets at all. If yes, add setX to value of set1, and add set1 to value of setX (reverse linking)
  - Verify if '2' from set1 occurs in any sets at all. If yes, add setX to value of set1, and add set1 to value of setX (reverse linking)
  - Skip the set it already intersects with, and check the rest of the sets other than itself. (For example, once {1,5} intersects with {1,2}, only one shared element is needed to reference it.)
  - Repeat this procedure with every element in every set.

  - Note: We are checking for intersecting sets, not subsets, so a set should not land in its own value.

  - Expected output: { {1,2}: {{1,5}}, {3,4}: {{4,7}}, {1,5}: {{1,2}}, {4,7}: {{3,4}} }
  * 
  */

  /**
   * Return which sets intersect each other.
   * Result is a map that has a key for each set of the input, and the value for
   * that key is a set of those other sets that interset with that set.
   * @param SS input (set of sets)
   * @return map showing the intersecting sets of each input set
   * @param <E> element type
   */
  @Override
  public <E> Map<Set<E>, Set<Set<E>>> intersectingSets(Set<Set<E>> SS) {
    Map<Set<E>, Set<Set<E>>> result = new HashMap<>();

    // setup result map entries
    Iterator<Set<E>> it1 = SS.iterator();
    while (it1.hasNext()) {
      Set<E> s = it1.next();
      result.put(s, new HashSet<>());
    }

    // building comparison between set elements and sets of SS in three levels
    Iterator<Set<E>> outer = SS.iterator();
    // level1, compare each element of iterating set with every set in SS
    while (outer.hasNext()) {
      Set<E> setK = outer.next();   
      Iterator<Set<E>> inner = SS.iterator();
      
      // level2, compare each set in SS and track sets to compare with other sets only  
      while (inner.hasNext()) {   
        Set<E> setK2 = inner.next();                 
        if (setK == setK2) continue;    // skips itself

        // level3, compares setK elements with setK2, if present add to result and move to next setK2 in inner
        for (E ele : setK) {
          if (setK2.contains(ele)) {
            result.get(setK).add(setK2);         
            break;
          }
        }
      }
    }

    return result;
  }

}
