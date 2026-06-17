package de.cas.mse.exercise.chopper;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

public class KataTest {

	KarateChop iterativeChopper = new KarateChop();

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

}
