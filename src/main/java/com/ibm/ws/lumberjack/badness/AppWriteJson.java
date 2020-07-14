package com.ibm.ws.lumberjack.badness;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * AppWriteJson servlet writes JSON to SystemOut Use to test JSON wrapping with
 * appWriteJson logging attribute
 */
@WebServlet("/AppWriteJson")
public class AppWriteJson extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final String msgOut = "{\"message\":\"Print JSON to SystemOut.\", \"module\":\"com.ibm.ws.lumberjack.badness.AppWriteJson\"}";
    private static final String msgErr = "{\"message\":\"Print JSON to SystemErr.\", \"module\":\"com.ibm.ws.lumberjack.badness.AppWriteJson\"}";
            
    private static volatile int nextMsg = 0;

    public AppWriteJson() {

    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        int index = nextMsg++;
        PrintWriter pw = response.getWriter();

        //alternate print to System.out/System.err

        if ((index % 2) == 0) {
            System.err.println(msgErr);
            pw.print("Printed message to logs: " + msgErr);
        }
        else {
            System.out.println(msgOut);
            pw.print("Printed message to logs: " + msgOut);
        }

    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }

}
