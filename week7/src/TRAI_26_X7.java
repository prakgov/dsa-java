
import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * Interface of ADT ring.
 * next() -operaation gives elements infinitely
 */
public interface TRAI_26_X7<E> extends Iterable<E> {

        /**
         * Number of elements in the ring.
         * @return number of elements.
         */
        int size();


        /**
         * Adds an element to ring.
         * Position of add does not matter
         * @param x element to add
         * @return true
         */
        boolean add(E x);


        /**
         * Returns next element from ring.
         * @return next element if there are elements in ring
         * @throws NoSuchElementException if ring is empty
         */
        E next();


        /**
         * Is ring empty or not?
         * @return true if ring is empty, false otherwise
         */
        default boolean isEmpty() {
            return this.size() == 0;
        }


        /**
         * Returns true if next() can be called.
         * @return true if ring has elements, false otherwise
         */
        default boolean hasNext() {
            return this.size() > 0;
        }

        /**
         * Create a new iterator
         * @return new iterator
         */
        default Iterator<E> iterator() {
            throw new UnsupportedOperationException("iterator() not yet implemented!");
        }


        /**
         * Removes and returns the element that was previously returned by next().
         * @return removed element
         * @throws NoSuchElementException if ring is empty
         * @throws IllegalStateException if next() has not been called
         */
        default E remove() {
            throw new UnsupportedOperationException("remove() not yet implemented!");
        }

} // interface

