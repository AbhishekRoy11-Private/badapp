package com.ibm.ws.lumberjack.badness;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Spinny servlet runs a particular number of threads (specified in the URL field) 
 * where after each thread that is created, a delay will occur (also specified in the URL field)
 */
@WebServlet("/Spinny")
public class Spinny extends HttpServlet{
	private static final long serialVersionUID = 1L;
	public static volatile boolean finished = false;
	
	public Spinny() {
	        
	}
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		// Set variables to default values
		int threadsToRun = 8;
		int delay = 0;
		
		// Extract the delay and number of threads to create -- specified within the URL
		String delayAsString = request.getParameter("delay");
		String threadsAsString = request.getParameter("threads");
		
		Logger logger = Logger.getLogger("com.ibm.ws.lumberjack.badness.Spinny");
		
		// Convert values into Integer format
		try {
			if (delayAsString != null) {
				delay = Integer.valueOf(delayAsString);
			}
			if (threadsAsString != null) {
				threadsToRun = Integer.valueOf(threadsAsString);
			}
		} catch (NumberFormatException e) {
		}
		
		
		Thread[] listOfThreads = new Thread[threadsToRun];
		
		logger.log(Level.INFO, ">>>>> Create threads");
		
		// Create threads
		for(int i = 0; i < threadsToRun; i++) {
			RunnableTask task = new RunnableTask();
			listOfThreads[i] = new Thread(task);
		}
		
		logger.log(Level.INFO, "\n>>>>> Start executing threads..");
		// Run threads
		for(int i =0; i < threadsToRun; i++) {
			
			listOfThreads[i].start();
			logger.log(Level.INFO, "\nThread-" + (i + 1) + " started.");
			
			// Simulate delay
			try {
				logger.log(Level.INFO, "Waiting " + delay + " seconds to run next thread..");
				Thread.sleep(delay * 1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
		// Now break the loop that the threads are trapped in
		finished = true;
		logger.log(Level.INFO, "\n\n>>>>> Threads finished");
	}
			
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}
	
	
			

}
