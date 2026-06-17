package de.cas.mse.exercise.chopper;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

public class KataTest {

	IKarateChop chopper = new IterativeChop();

	@Test
	void testEmptyArray() {
		List<Integer> testList = new ArrayList<Integer>();
		assertEquals(-1, chopper.chop(3, testList));
	}
	
	@Test
	void testArrayWithOneElement() {
		List<Integer> testList = new ArrayList<Integer>();
		testList.add(1);
		
		assertEquals(0, chopper.chop(1, testList));
		assertEquals(-1, chopper.chop(3, testList));
	}
	
	@Test
	void testArrayWithTwoElements() {
		List<Integer> testList = new ArrayList<Integer>();
		testList.add(1);
		testList.add(3);
		
		assertEquals(0, chopper.chop(1, testList));
		assertEquals(1, chopper.chop(3, testList));
	}
	
	@Test
	void testArrayWithThreeElements() {
		List<Integer> testList = new ArrayList<Integer>();
		testList.add(1);
		testList.add(3);
		testList.add(5);
		
		assertEquals(0, chopper.chop(1, testList));
		assertEquals(1, chopper.chop(3, testList));
		assertEquals(2, chopper.chop(5, testList));
		
		assertEquals(-1, chopper.chop(0, testList));
		assertEquals(-1, chopper.chop(2, testList));
		assertEquals(-1, chopper.chop(4, testList));
		assertEquals(-1, chopper.chop(6, testList));
	}
	@Test
	void testArrayWithFourElements() {
		List<Integer> testList = new ArrayList<Integer>();
		testList.add(1);
		testList.add(3);
		testList.add(5);
		testList.add(7);
		
		assertEquals(0, chopper.chop(1, testList));
		assertEquals(1, chopper.chop(3, testList));
		assertEquals(2, chopper.chop(5, testList));
		assertEquals(3, chopper.chop(7, testList));
		
		assertEquals(-1, chopper.chop(0, testList));
		assertEquals(-1, chopper.chop(2, testList));
		assertEquals(-1, chopper.chop(4, testList));
		assertEquals(-1, chopper.chop(6, testList));
		assertEquals(-1, chopper.chop(8, testList));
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
