import java.util.ArrayList;
import java.util.ListIterator;

/**
 * TASK 11: Remove consecutive duplicates from an array of strings
 * 
 Write an efficient algorithm that removes the later elements from runs of identical consecutive elements in an unordered list (ArrayList). If the same element (for which equals() returns true) occurs more than once consecutively in the list, remove all occurrences except the first.
 If an element occurs again with other elements in between, that occurrence does not cause any removal. However, duplicates within this new run are removed as well. The remaining elements must retain their order. The algorithm returns the number of elements removed.
 For example, the list (e, a, a, i, i, c, c, c, a, a, c) becomes (e, a, i, c, a, c). Since we are practising the use of ArrayList and careful algorithm design, you may not use sets/maps, streams (Stream), or an approach in which the elements to be retained are copied to another list or collection, the original list is cleared, and the retained elements are added back to it. Note that the ArrayList operations set() and removing the last element (removeLast()) take constant time, so you can use them to devise a linear-time solution.
 * 
 */

/**
 * PSEUDO CODE:
int removedCount;
init ListIterator iter for inputArray size;
iterate from last element 
elementN = iter.previous();
while(iter.hasPrevious()):
  if elementN.equals(elementN-1):
    iter.remove()
    removedCount++;
  else: break

  return removedCount;
 *
 * @author prakgov
**/

public class task11 {

  public int removeDuplicates(ArrayList<String> inputArr){
    int removedCount = 0;
    // ListIterators account for adjustments of shifting indices during remove operations
    ListIterator<String> iter = inputArr.listIterator(inputArr.size());
    while(iter.hasPrevious()){
      String elementN = iter.previous();
      if(iter.hasPrevious()){
        String elementNMinus1 = iter.previous();
        if(elementN.equals(elementNMinus1)){
          iter.remove();
          removedCount++;
          // Move the iterator back to the current element after removal
          iter.next();
        } else {
          // Move the iterator back to the current element for the next iteration
          iter.next();
        }
      }

    }

    return removedCount;
  } 
}
