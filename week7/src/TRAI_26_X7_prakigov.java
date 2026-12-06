import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class TRAI_26_X7_prakigov<E> implements TRAI_26_X7<E> {
  /**
   * SELF-EVALUATION HERE:
   *
   *
   *  I chose array to implement the ring because it is simpler to implement and gives O(1) time complexty for add() and next() operations at the cost of O(n) for remove() operation. 
   * The ring's cursor is an index into the array, and the last returned index is also stored. The array is resized when full by doubling the capacity, and null elements are rejected.
   * The iterator has its own cursor and last returned index, and it checks for concurrent modifications using a modCount variable.
   * lastReturned (ring) and lastRet (iterator) are -1 when there is no element to remove; each remove() throws IllegalStateException in that case.
   * An additional removeAt() method is used to shift elements left when an element is removed, and the cursors are adjusted accordingly.
   * modCount is incremented on structural changes to make iterators fail-fast.
   * 
   * For tasks 31 and 32, the ring's remove() method, modCount variable, and the iterator's remove() method are implemented. 
   * To handle concurrent modifications, the iterator checks if the modCount has changed.
   * add() and every removal (the ring's remove() and the iterator's remove(), both via removeAt()) increment modCount. Each iterator saves modCount as expectedModCount when it is created. Its next() and remove() call checkForComodification(), which throws ConcurrentModificationException if the ring was changed by anything other than that iterator.
   * After iterator's remove() method, the expectedModCount is updated so it does not fail on itself.
   * 
   * 
   */

  private E[] items;
  private int size;
  private int currentIndex;  // index of the element the ring's next() returns
  private int lastReturned;  // index the ring's next() last returned, -1 if none
  private int modCount;      // structural changes, lets iterators fail fast

  /**
   * Constructor for the ring
   */
  @SuppressWarnings("unchecked")
  public TRAI_26_X7_prakigov() {
    items = (E[]) new Object[1];  // initial capacity
    size = 0;
    currentIndex = 0;
    lastReturned = -1;
    modCount = 0;
  }

  /**
   * Number of elements in the ring.
   *
   * @return number of elements.
   */
  @Override
  public int size() {
    return size;
  }

  /**
   * Checks if the ring is empty or not.
   *
   * @return true if ring is empty, false otherwise
   */
  @Override
  public boolean isEmpty() {
    return size == 0;
  }

  /**
   * Adds an element to ring. Position of add does not matter
   *
   * @param x element to add
   * @return true
   */
  @Override
  public boolean add(E x) {
    if (x == null) {
      throw new IllegalArgumentException("Cannot add null element to the ring");
    }
    if (size == items.length) {
      resize();
    }
    // Appending shifts nothing, so lastReturned stays valid.
    items[size++] = x;
    modCount++;
    return true;
  }

  /**
   * Resizes the internal array when it is full
   */
  @SuppressWarnings("unchecked")
  private void resize() {
    E[] newItems = (E[]) new Object[items.length * 2];
    System.arraycopy(items, 0, newItems, 0, size);
    items = newItems;
  }

  /**
   * Returns next element from ring.
   *
   * @return next element if there are elements in ring
   * @throws NoSuchElementException if ring is empty
   */
  @Override
  public E next() {
    if (size == 0) {
      throw new NoSuchElementException("ring is empty");
    }
    lastReturned = currentIndex;
    E element = items[currentIndex];
    currentIndex = (currentIndex + 1) % size;
    return element;
  }

  /**
   * Removes and returns the element that was previously returned by next().
   *
   * @return removed element
   * @throws NoSuchElementException if ring is empty
   * @throws IllegalStateException if next() has not been called
   */
  @Override
  public E remove() {
    if (isEmpty()) {
      throw new NoSuchElementException("remove from empty ring");
    }
    if (lastReturned < 0) {
      throw new IllegalStateException("next() not called or already removed");
    }
    E element = items[lastReturned];
    removeAt(lastReturned);
    return element;
  }

  // Removes slot r by shifting the tail left, then keeps the cursor valid.
  private void removeAt(int r) {
    System.arraycopy(items, r + 1, items, r, size - r - 1);
    items[--size] = null;        // let GC reclaim the last slot
    if (r < currentIndex) {
      currentIndex--;            // elements before the cursor shifted down
    }
    if (currentIndex >= size) {
      currentIndex = 0;          // wrap (also covers size == 0)
    }
    // Indices after r have shifted, so the saved index can no longer be trusted.
    lastReturned = -1;
    modCount++;
  }

  /**
   * iterator for the ring
   * @return a new instance of a class implementing Iterator
   */
  @Override
  public Iterator<E> iterator() {
    return new RingIter();
  }

  private class RingIter implements Iterator<E> {
    private int pos = currentIndex;          // iterator's own cursor
    private int lastRet = -1;                // index of last returned element, -1 if none
    private int expectedModCount = modCount; // ring state this iterator trusts

    /**
     * Returns {@code true} if the Ring has elements
     *
     * @return {@code true} if the iteration has elements
     */
    @Override
    public boolean hasNext() {
      return size > 0;
    }

    /**
     * Returns the next element in the iteration.
     *
     * @return the next element in the iteration
     * @throws NoSuchElementException if the iteration has no elements
     * @throws ConcurrentModificationException if the ring was modified
     */
    @Override
    public E next() {
      checkForComodification();
      if (!hasNext()) {
        throw new NoSuchElementException("No more elements in the ring");
      }
      lastRet = pos;
      E element = items[pos];
      pos = (pos + 1) % size;
      return element;
    }

    // task 31
    @Override
    public void remove() {
      if (lastRet < 0) {
        throw new IllegalStateException("next() not called or already removed");
      }
      checkForComodification();
      removeAt(lastRet);
      pos = (size == 0) ? 0 : lastRet % size;  // the successor slid into lastRet
      lastRet = -1;
      // This iterator made the change itself, so it must not fail on its next call.
      expectedModCount = modCount;
    }

    /*
    * Checks for concurrent modification of the ring.
    *
    * Throws ConcurrentModificationException if the ring was modified.
    */
    private void checkForComodification() {
      if (modCount != expectedModCount) {
        throw new ConcurrentModificationException("ring modified during iteration");
      }
    }
  }

}
