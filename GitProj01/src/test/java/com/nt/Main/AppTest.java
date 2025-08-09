package com.nt.Main;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.nt.service.Arithmetic;


public class AppTest {
		@Test
		public void testsumWithPositives() {
			int x=10;
			int y=20;
			int expected=30;
			
			//find result
			Arithmetic ar=new Arithmetic();
			int actual= ar.sum(x, y);
			assertEquals(expected, actual);
			//find result
		}
		
		@Test
		public void testsumWithNegatives() {
			int x=-10;
			int y=-20;
			int expected=-30;
			
			//find result
			Arithmetic ar=new Arithmetic();
			int actual= ar.sum(x, y);
			assertEquals(expected, actual);
			//find result
		}
		
		@Test
		public void testsumWithMixedValues() {
			int x=-10;
			int y=20;
			int expected=10;
			
			//find result
			Arithmetic ar=new Arithmetic();
			int actual= ar.sum(x, y);
			assertEquals(expected, actual);
			//find result
		}
		
		@Test
		public void testsumWithZeros() {
			int x=0;
			int y=0;
			int expected=0;
			
			//find result
			Arithmetic ar=new Arithmetic();
			int actual= ar.sum(0,0);
			assertEquals(expected, actual);
		}
}
