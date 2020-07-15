package com.ibm.ws.lumberjack.badness;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * AngryJson servlet to write json messages to SystemOut/SystemErr
 */
@WebServlet("/AngryJson")
public class AngryJson extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final String[] msgs = { "{\"message\":\"BADAP0001W: quit bugging me.\"}",
                                           "{\"message\":\"BADAP0002W: go away.\"}",
                                           "{\"message\":\"BADAP0003W: why don't you go find an app that likes you?\"}",
                                           "{\"message\":\"BADAP0010E: you should have gone to the other presentation.\"}",
                                           "{\"message\":\"BADAP0011E: if you leave now you can still get cookies in the hallway.\"}" };

    private static final int numMsgs = msgs.length;
    private static volatile int nextMsg = 0;

    public AngryJson() {

    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        int index = nextMsg++;
        String msg = msgs[index % numMsgs];

        String printStream = null;

        // print W to SystemOut, print E to SystemErr

        if (msg.charAt(21) == 'W') {
            System.out.println(msg);
            printStream = "SystemOut";
        } else {
            System.err.println(msg);
            printStream = "SystemErr";
        }

        PrintWriter pw = response.getWriter();
        pw.print("Printed message to " + printStream + ": " + msg);

    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }

}