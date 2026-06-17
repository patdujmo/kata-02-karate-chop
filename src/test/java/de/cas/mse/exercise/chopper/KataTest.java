package de.cas.mse.exercise.chopper;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

public class KataTest {

	KarateChop iterativeChopper = new IterativeChop();

	KarateChop recursiveChopper = new RecursiveChop();

	@Test
	void testEmptyArrayIterative() {
		List<Integer> testList = new ArrayList<Integer>();
		assertEquals(-1, iterativeChopper.chop(3, testList));
	}
	
	@Test
	void testArrayWithOneElementIterative() {
		List<Integer> testList = new ArrayList<Integer>();
		testList.add(1);
		
		assertEquals(0, iterativeChopper.chop(1, testList));
		assertEquals(-1, iterativeChopper.chop(3, testList));
	}
	
	@Test
	void testArrayWithTwoElementsIterative() {
		List<Integer> testList = new ArrayList<Integer>();
		testList.add(1);
		testList.add(3);
		
		assertEquals(0, iterativeChopper.chop(1, testList));
		assertEquals(1, iterativeChopper.chop(3, testList));
	}
	
	@Test
	void testArrayWithThreeElementsIterative() {
		List<Integer> testList = new ArrayList<Integer>();
		testList.add(1);
		testList.add(3);
		testList.add(5);
		
		assertEquals(0, iterativeChopper.chop(1, testList));
		assertEquals(1, iterativeChopper.chop(3, testList));
		assertEquals(2, iterativeChopper.chop(5, testList));
		
		assertEquals(-1, iterativeChopper.chop(0, testList));
		assertEquals(-1, iterativeChopper.chop(2, testList));
		assertEquals(-1, iterativeChopper.chop(4, testList));
		assertEquals(-1, iterativeChopper.chop(6, testList));
	}
	@Test
	void testArrayWithFourElementsIterative() {
		List<Integer> testList = new ArrayList<Integer>();
		testList.add(1);
		testList.add(3);
		testList.add(5);
		testList.add(7);
		
		assertEquals(0, iterativeChopper.chop(1, testList));
		assertEquals(1, iterativeChopper.chop(3, testList));
		assertEquals(2, iterativeChopper.chop(5, testList));
		assertEquals(3, iterativeChopper.chop(7, testList));
		
		assertEquals(-1, iterativeChopper.chop(0, testList));
		assertEquals(-1, iterativeChopper.chop(2, testList));
		assertEquals(-1, iterativeChopper.chop(4, testList));
		assertEquals(-1, iterativeChopper.chop(6, testList));
		assertEquals(-1, iterativeChopper.chop(8, testList));
	}

	@Test
	void testEmptyArrayRecursive() {
		List<Integer> testList = new ArrayList<Integer>();
		assertEquals(-1, recursiveChopper.chop(3, testList));
	}
	
	@Test
	void testArrayWithOneElementRecursive() {
		List<Integer> testList = new ArrayList<Integer>();
		testList.add(1);
		
		assertEquals(0, recursiveChopper.chop(1, testList));
		assertEquals(-1, recursiveChopper.chop(3, testList));
	}
	
	@Test
	void testArrayWithTwoElementsRecursive() {
		List<Integer> testList = new ArrayList<Integer>();
		testList.add(1);
		testList.add(3);
		
		assertEquals(0, recursiveChopper.chop(1, testList));
		assertEquals(1, recursiveChopper.chop(3, testList));
	}
	
	@Test
	void testArrayWithThreeElementsRecursive() {
		List<Integer> testList = new ArrayList<Integer>();
		testList.add(1);
		testList.add(3);
		testList.add(5);
		
		assertEquals(0, recursiveChopper.chop(1, testList));
		assertEquals(1, recursiveChopper.chop(3, testList));
		assertEquals(2, recursiveChopper.chop(5, testList));
		
		assertEquals(-1, recursiveChopper.chop(0, testList));
		assertEquals(-1, recursiveChopper.chop(2, testList));
		assertEquals(-1, recursiveChopper.chop(4, testList));
		assertEquals(-1, recursiveChopper.chop(6, testList));
	}
	@Test
	void testArrayWithFourElementsRecursive() {
		List<Integer> testList = new ArrayList<Integer>();
		testList.add(1);
		testList.add(3);
		testList.add(5);
		testList.add(7);
		
		assertEquals(0, recursiveChopper.chop(1, testList));
		assertEquals(1, recursiveChopper.chop(3, testList));
		assertEquals(2, recursiveChopper.chop(5, testList));
		assertEquals(3, recursiveChopper.chop(7, testList));
		
		assertEquals(-1, recursiveChopper.chop(0, testList));
		assertEquals(-1, recursiveChopper.chop(2, testList));
		assertEquals(-1, recursiveChopper.chop(4, testList));
		assertEquals(-1, recursiveChopper.chop(6, testList));
		assertEquals(-1, recursiveChopper.chop(8, testList));
	}

	/*@Test
	public void diamond3_shouldPrint() {
		StringBuffer expected = new StringBuffer();
		expected.append(" *\n");
		expected.append("***\n");
		expected.append(" *\n");

		String actual = new Diamond().print(3);
		assertEquals(expected.toString(), actual);
		System.out.println(actual);
	}

	@Test
	public void diamond5_shouldPrint() {
		StringBuffer expected = new StringBuffer();
		expected.append("  *\n");
		expected.append(" ***\n");
		expected.append("*****\n");
		expected.append(" ***\n");
		expected.append("  *\n");

		String actual = new Diamond().print(5);
		assertEquals(expected.toString(), actual);
		System.out.println(actual);
	}

	@Test
	public void diamond0_shouldReturnNull() {
		assertEquals(null, new Diamond().print(0));
	}

	@Test
	public void diamondNegative_shouldReturnNull() {
		assertEquals(null, new Diamond().print(-1));
	}

	@Test
	public void diamondEven_shouldReturnNull() {
		assertEquals(null, new Diamond().print(10));
	}*/
}
