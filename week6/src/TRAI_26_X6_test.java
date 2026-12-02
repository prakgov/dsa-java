// TRAI_26_X6_test.java SJ

import java.util.*;

public class TRAI_26_X6_test {

  static TRAI_26_X6 mySolution = new TRAI_26_X6_prakigov();

	static Random rnd = null;

	public static void main(String[] args) {

		int N = 6;
		if (args.length > 0)
			N = Integer.parseInt(args[0]);
		int M = 12;
		if (args.length > 1)
			N = Integer.parseInt(args[1]);
		int K = 4;
		if (args.length > 2)
			K = Integer.parseInt(args[2]);
		int print = 4;
		if (args.length > 3)
			print = Integer.parseInt(args[3]);

		rnd = new Random(N);

		boolean ok = true;

		// test some smallish sets, then larger
		ok &= testX6(3, 6, 3, false, print);
		ok &= testX6(4, 0, 2, false, print);
		ok &= testX6(0, 3, 2, false, print);
		ok &= testX6(1, 3, 2, false, print);
		ok &= testX6(2, 5, 2, false, print);
		ok &= testX6(N, M, K, false, print);
		ok &= testX6(N, M, K, true, print);

		// you can add more tests here

		System.out.println("=== set new random seed");
		rnd.setSeed(System.currentTimeMillis());
		System.out.println("\n== test many random inputs");
		int nTest = 300;
		int test = 0;
		int errors = 0;
		for (test = 0; test < nTest; test++) {
			if (!testX6(rnd.nextInt(test+1), rnd.nextInt(test+1)*2, 4, rnd.nextBoolean(), 0))
				errors++;
			if (errors >= 30) {
				test++;
				break;
			}
		}
		if (errors > 0)
			ok &= false;

		System.out.println("\nOut of " + test + " random tests, " + (test-errors) + " were correct.");


		if (ok)
			System.out.println("\nAll tests gave correct answer.\n\nRemeber self-evaluation.");
		else
			System.out.println("\nSome tests had errors.");


	} // main()


	static boolean testX6(int sets, int elements, int factor, boolean uniqueElement, int print) {

		boolean ok = true;

		if (print > 0) System.out.println("\n===========\ntestX6 " + sets + " " + elements + "\n");

		Set<Set<Integer>> SS = new HashSet<>(sets*2);
		Set<Set<Integer>> SScopy = new HashSet<>(sets*2);


		Map<Set<Integer>, Set<Set<Integer>>> reference = new HashMap<>(sets*2);

		makeInput(sets, elements, factor, uniqueElement, SS, SScopy, reference);



		if (print > 2) {
			System.out.println("Inputs:");
			printInput(SS);
		}

		if (print > 2) {
			System.out.println("Expected result:");
			printOutput(reference);
		}
		if (print > 1)
			System.out.println("Call method.");

		Map<Set<Integer>, Set<Set<Integer>>> result = mySolution.intersectingSets(SS);

		if (print > 2) {
			System.out.println("intersectingSets result:");
			printOutput(result);
		}


		if (! SScopy.equals(SS)) {
			System.out.println("Input set has changed!!");
			ok = false;
		}

		if (reference.equals(result)) {
			if (print > 1)
				System.out.println("Test result as expected!");
		} else {
			ok = false;
			System.out.println("Result does not match expected!");

			// some other checks, mostly more accurate prints
			if (! SScopy.equals(result.keySet())) {
				System.out.println("Keyset of result does not match input set!");
			}

			// Check that set itself is not in its own intersecting sets
			for (Map.Entry<Set<Integer>, Set<Set<Integer>>> E : result.entrySet()) {
				if (E.getValue().contains(E.getKey()))
					System.out.println("Set " + E.getKey() + " intersections has set itself!");
			}

			// union of all intersecting sets and check that they are in input
		    Set<Set<Integer>> all = new HashSet<>();
			for (Map.Entry<Set<Integer>, Set<Set<Integer>>> E : result.entrySet())
				all.addAll(E.getValue());
			for (Set<Integer> S : all)
				if (! SS.contains(S))
					System.out.println("Set  " + S + " of result is not in input set!");

		}

		return ok;

	}

	static void printInput(Set<Set<Integer>> SS) {
		System.out.println("-------");
		for (Set<Integer> S : SS)
			System.out.println(" " + S);
		System.out.println("-------");
	}


	static void printOutput(Map<Set<Integer>, Set<Set<Integer>>> M) {
		System.out.println("-------");
		for (Map.Entry<Set<Integer>, Set<Set<Integer>>> E : M.entrySet()) {
			System.out.print(" " + E.getKey() + " : [ ");
			for (Set<Integer> S : E.getValue())
				System.out.print(S + " ");
			System.out.println("]");
		}
		System.out.println("\n-------");
	}


	/**
	 * Generoi syÃ¶tteen ja verrokkituloksen tehtÃ¤vÃ¤Ã¤n X6.
	 * @param sets joukkojen mÃ¤Ã¤rÃ¤
	 * @param elements erilaisten alkioiden mÃ¤Ã¤rÃ¤
	 * @param probability todennÃ¤kÃ¶isyys alkion sijoittumiselle kuhunkin joukkoon, 1=aina, isompi = harvemmin
	 * @param uniqueElement sijoitetaanko jokaiseen joukkoon yksi uniikki (negatiivinen) alkio vai ei
	 * @param SS joukkojen joukko johon generoitu tulos talletetaan
	 * @param SScopy syvÃ¤kopio joukosta SS
	 * @param expected kuvaus johon verrokkitulos tallennetaan
	 */
	static void makeInput(int sets, int elements, int probability,
						  boolean uniqueElement, Set<Set<Integer>> SS,
						  Set<Set<Integer>> SScopy, Map<Set<Integer>, Set<Set<Integer>>> expected) {

		if (probability < 1)
			probability = 1;
		ArrayList<Set<Integer>> SSA = new ArrayList<>(sets);
		ArrayList<Set<Set<Integer>>> LA = new ArrayList<>(sets);
		// luodaan syÃ¶tejoukot ja verrokkitulokseen kuvaus
		// kuhunkin syÃ¶tejoukkoon yksi uniikki alkio (-j)
		// koska muuten joukot voivat olla samanlaisia, eikÃ¤ siten niitÃ¤
		// voisi kÃ¤yttÃ¤Ã¤
		for (int j = 0; j < sets; j++) {
			Set<Integer> S = new HashSet<>(elements * 2);
			Set<Set<Integer>> LS = new HashSet<>(elements * 2);
			if (uniqueElement)
				S.add(-(j+1));
			SSA.add(S);
			LA.add(LS);
		}

		ArrayList<ArrayList<Integer>> kaikkiLeikkaavuudet = new ArrayList<>(elements);

		// lisÃ¤tÃ¤Ã¤n syÃ¶tejoukkoihin elements
		// ja muistetaan mitkÃ¤ syÃ¶tejoukot saavat minkÃ¤kin alkion
		for (int x = 0; x < elements; x++) {
			ArrayList<Integer> alkionSisaltavatJoukot = new ArrayList<>(sets);
			for (int j = 0; j < SSA.size(); j++) {
				Set<Integer> S = SSA.get(j);
				if (rnd.nextInt(probability) == 0) {
					S.add(x);
					alkionSisaltavatJoukot.add(j);
				}
			}
			kaikkiLeikkaavuudet.add(alkionSisaltavatJoukot);
		}

		for (ArrayList<Integer> saavat : kaikkiLeikkaavuudet) {
			// lisÃ¤tÃ¤Ã¤n leikkaavuuksiin ne jotka saivat tÃ¤mÃ¤n alkion
			for (int j : saavat) {
				for (int j2 : saavat)
					if (! SSA.get(j).equals(SSA.get(j2)))
						LA.get(j).add(SSA.get(j2));
			}
		}

		// taulukot parametreina saatuihin joukkojen joukkoon ja kuvaukseen
		for (int j = 0; j < sets; j++) {
			expected.put(SSA.get(j), LA.get(j));
		}
		SS.addAll(SSA);

		// haluttaessa vielÃ¤ syÃ¶tejoukosta SS tehdÃ¤Ã¤n syvÃ¤kopio
		if (SScopy != null) {
			for (Set<Integer> S : SSA)
				SScopy.add(new HashSet<>(S));
		}

	}


} // class TRAI_26_X6_test
