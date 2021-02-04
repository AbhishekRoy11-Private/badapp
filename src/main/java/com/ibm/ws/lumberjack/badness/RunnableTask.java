package com.ibm.ws.lumberjack.badness;

import java.math.BigInteger;

public class RunnableTask implements Runnable{

	// Force all threads to run within this method
	// Threads will run in this method until the last thread is executed to run
	@Override
	public void run() {
		while(!Spinny.finished) {
			// Stay in this loop until all threads have been executed
			
			// Run CPU intensive task -- Compute a large factorial
			factorial(200);
			
		}
		
	}
	
	public static BigInteger factorial(int n) {
		BigInteger fact = BigInteger.valueOf(1);
	    for (int i = 1; i <= n; i++)
	        fact = fact.multiply(BigInteger.valueOf(i));
	    return fact;
	}

}
