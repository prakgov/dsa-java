import java.util.ConcurrentModificationException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class TRAI_26_X7_test {

    public static void main(String[] args) {

        // input size
        int N = 10;
        if (args.length > 0)
            N = Integer.parseInt(args[0]);

        boolean ok = true;

    // class to test
    TRAI_26_X7<Integer> R = new TRAI_26_X7_prakigov<>(); // own id here

        // Rerefence sets        
        HashSet<Integer> elementsAdded = new HashSet<>();
        HashSet<Integer> elementsRetrieved = new HashSet<>();


        // test next() from empty ring
        try {
            Integer x = R.next();
            System.out.println("Wrong element from empty ring : " + x);
            ok = false;
        } catch (NoSuchElementException e) {
            System.out.println("\n.next from empty correct exception : " + e);
        } catch (Exception e) {
            System.out.println("\n.next from empty wrong exception : " + e);
            ok = false;
        }

        int n = R.size(); // test size
        if (n == 0)
            System.out.println("Empty size correct.");
        else {
            System.out.println("Wrong: " + n + " (expected 0)");
            ok = false;
        }

        // add one 0
        System.out.println("\nadd(0)");
        R.add(0);
        elementsAdded.add(0);

        // test next, should give 0 repeatedly
        System.out.println("N next():");
        for (int i = 0; i < N; i++) {
            Integer x = R.next();
            System.out.print(x + " ");
            if (x != 0) {
                System.out.print("Wrong element ");
                ok = false;
            }
        }
        System.out.println();

        n = R.size();
        if (n == 1)
            System.out.println("One element ring size is correct.");
        else {
            System.out.println("Wrong size: " + n + " (expected 1)");
            ok = false;
        }


        // test a couple of add
        System.out.println("\nN/2 add():");
        for (int i = 1; i <= N / 2; i++) {
            System.out.print(i + " ");
            R.add(i);
            elementsAdded.add(i);
        }
        System.out.println();

        n = R.size();
        if (n == 1 + N / 2)
            System.out.println("Multielement ring size is correct.");
        else {
            System.out.println("Wrong size: " + n + " (expected " + (1 + N / 2) + ")");
            ok = false;
        }


        // test again next
        System.out.println("\nN*2 next():");
        for (int i = 0; i < N * 2; i++) {
            Integer x = R.next();
            System.out.print(x + " ");
            if (!elementsAdded.contains(x)) {
                System.out.print("Wrong element");
                ok = false;
            }
            elementsRetrieved.add(x);
        }
        System.out.println();
        // all elements should have been retrievec
        if (!elementsAdded.equals(elementsRetrieved)) {
            System.out.println("Some elements not retrieved with next().");
            ok = false;
        } else
            System.out.println("next() returned all elements");

        // alternate next and add
        System.out.println("\nN next() add():");
        for (int i = 0; i < N; i++) {
            Integer x = R.next() + N;
            while (!elementsAdded.add(x))
                x++;
            System.out.print(x + " ");
            R.add(x);
        }
        System.out.println();

        elementsRetrieved.clear();
        // test while hasNext-next
        System.out.println("\nN*4 hasNext() next():");
        int ii = N * 4;
        while (R.hasNext()) {
            Integer x = R.next();
            System.out.print(x + " ");
            if (!elementsAdded.contains(x)) {
                System.out.print("Wrong element");
                ok = false;
            }
            elementsRetrieved.add(x);
            // hasNext is always true, thus break otherwise
            if (ii-- < 0)
                break;
        }
        System.out.println();
        // all elements were supposed to be retrieved
        if (!elementsAdded.equals(elementsRetrieved)) {
            System.out.println("Some elements not retrieved with next().");
            ok = false;
        } else
            System.out.println("next() returned all elements.");

        // test iterator
        // try-catch if not yet implemented

        try {
            System.out.println("\nN*4 foreach");
            elementsRetrieved.clear();
            int i = N * 4;
            for (Integer x : R) {

                System.out.print(x + " ");
                if (!elementsAdded.contains(x)) {
                    System.out.print("Wrong element");
                    ok = false;
                }
                elementsRetrieved.add(x);
                // foreach in ring is infinite, thus break otherwise
                if (i-- < 0)
                    break;
            }
            System.out.println();
            if (!elementsAdded.equals(elementsRetrieved)) {
                System.out.println("Some elements not retrieved with foreach.");
                ok = false;
            } else
                System.out.println("foreach() returned all elements");


        } catch (Exception e) {
            System.out.println("foreach got exception : " + e);
            ok = false;
        }

        try {
            System.out.println("\nN*4 using iterator ");
            int i = N * 4;
            Iterator<Integer> it = R.iterator();
            while (it.hasNext()) {
                Integer x = it.next();
                System.out.print(x + " ");
                // iterator in ring is infinite, thus break otherwise
                if (i-- < 0)
                    break;
            }
            System.out.println();

        } catch (Exception e) {
            System.out.println("iterator agot exception : " + e);
            ok = false;
        }

        try {
            System.out.println("\nTest two iterators ");
            n = R.size();
            if (n % 2 != 0) {   // make element number even
                R.add(12345);
                elementsAdded.add(12345);
                n++;
            }
            elementsRetrieved.clear();

            Iterator<Integer> i1 = R.iterator();
            Iterator<Integer> i2 = R.iterator();
            // n2 consecutive i1.next() should give all elements even if i2 is used
            for (int i = 0; i < n; i++) {
                Integer x = i1.next();
                System.out.print(x + " ");
                elementsRetrieved.add(x);
                i2.next(); // i2 progresses
            }
            System.out.println();

            if (!elementsAdded.equals(elementsRetrieved)) {
                System.out.println("Some elements not retrieved when using two iterators");
                ok = false;
            } else
                System.out.println("two iterators retrieved correct");

        } catch (Exception e) {
            System.out.println("two iterator gor exception : " + e);
            ok = false;
        }

        if (ok)
            System.out.println("\nX7 initial tests ok ok.");
        else
            System.out.println("\nX7 initial tests had some problem(s).");

        // test next-remove
        // try-catch in case of not yet implemented
        try {

            System.out.println("\nN/2 next&remove():");
            for (int i = 0; i < N / 2; i++) {
                Integer x = R.next();
                Integer xr = R.remove();
                System.out.print(" n:" + x);
                System.out.print(" r:" + xr + " | "); // should always match
                elementsAdded.remove(xr);
                if (!x.equals(xr)) {
                    System.out.print("Wrong removed");
                    ok = false;
                }
            }
            System.out.println();

            // test next
            System.out.println("\nN*3 next():");
            elementsRetrieved.clear();
            for (int i = 0; i < N * 3; i++) {
                Integer x = R.next();
                System.out.print(x + " ");
                if (!elementsAdded.contains(x)) {
                    System.out.print("Wrong element");
                    ok = false;
                }
                elementsRetrieved.add(x);
            }
            System.out.println();
            if (!elementsAdded.equals(elementsRetrieved)) {
                System.out.println("Some elements not retrieved with  next()");
                ok = false;
            } else
                System.out.println("next() correct");

            // test tupla-remove()
            try {
                System.out.println("\nTest double remove:");
                Iterator<Integer> it = R.iterator();
                Integer x = it.next();
                it.remove();
                System.out.println("First remove() done");
                it.remove();
                System.out.println("Double remove() of iterator did not throw exception as expected!");
                ok = false;
            } catch (IllegalStateException e) {
                System.out.println("Double remove() of iterator threw correct exception." + e);
            } catch (Exception e) {
                System.out.println("Double remove() of iterator threw wrong exception: " + e);
                ok = false;
            }




            // test Fail-Fast
            try {
                System.out.println("\nFail-fast -test:");
                Iterator<Integer> it = R.iterator();
                Integer x1 = it.next();
                R.add(4321);
                x1 = it.next();
                System.out.println("Iterator next() did not detect concurrent modification!");
                ok = false;
            } catch (ConcurrentModificationException e) {
                System.out.println("Iterator concurrent modification threw correct exception: " + e);
            } catch (Exception e) {
                System.out.println("Iterator concurrent modification threw wrong exception: " + e);
                ok = false;
            }


            // remove rest
            System.out.println("\nwhile next()&remove():");
            elementsRetrieved.clear();
            while (!R.isEmpty()) {
                Integer x = R.next();
                Integer xr = R.remove();
                System.out.print(" n:" + x);
                System.out.print(" r:" + xr + " | "); // should always match
                elementsAdded.remove(xr);
                if (!x.equals(xr)) {
                    System.out.print("Wrong removed");
                    ok = false;
                }
            }
            System.out.println();

            // test next() from empty ring
            try {
                Integer x = R.next();
                System.out.println("\nGot from empty ring : " + x);
                ok = false;
            } catch (NoSuchElementException e) {
                System.out.println("\n.next from empty correct exception : " + e);
            } catch (Exception e) {
                System.out.println("\n.next from empty wrong exception : " + e);
                ok = false;
            }

        } catch (Exception e) {
            System.out.println("remove() got exception : " + e);
            ok = false;
        }


        elementsAdded.clear();
        try {
            System.out.println("\nAdd a lot of elements:");
            // just in case remove was not implemented
            if (R.hasNext()) {
                for (int i = 0; i < R.size()+1; i++)
                    elementsAdded.add(R.next());
            }

            // add many negative elements
            for (int i = -1; i > -1000000; i--) {
                R.add(i);
                elementsAdded.add(i);
            }

            // iterate all
            elementsRetrieved.clear();
            for (int i = 0; i < R.size()+1; i++)
                elementsRetrieved.add(R.next());

            // check for content
            if (elementsAdded.equals(elementsRetrieved)) {
                System.out.println("A lot of elements working");
            } else {
                System.out.println("Problems with very many elements??");
                ok = false;
            }


        } catch (Exception e) {
            System.out.println("Exception with many elements : " + e);
            ok = false;
        }




        if (ok)
            System.out.println("\nX7, 31, and 32 test ok.");
        else
            System.out.println("\nX7, 31, or 32 had some problem(s).");



    } // main()
} // class

