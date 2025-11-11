package org.example;

import org.apache.catalina.Context;
import org.apache.catalina.LifecycleException;
import org.apache.catalina.startup.Tomcat;

public class App
{
    public static void main( String[] args ) throws LifecycleException
    {
//        ✅ Correct order:
//        1. Create Tomcat
//        2. Set port
//        3. Get connector
//        4. Add context
//        5. Add servlet
//        6. Add servlet mapping
//        7. Start Tomcat
//        8. Await (keeps running)

        System.out.println( "Hello World!" );
        Tomcat tomcat = new Tomcat();   //creates the Tomcat instance (but it’s not listening yet).
        tomcat.getConnector();  //forces Tomcat to create a default HTTP connector on port 8080 (if none exists).
        tomcat.setPort(8080);



        // now we need to map 8080/something -> servlet
        Context context = tomcat.addContext("",null); // when you call tomcat.addContext(...), you’re essentially adding a webapp to the embedded Tomcat instance.
        Tomcat.addServlet(context,"ServletDemo", new ServletDemo()); // takes context, nameOfServlet,Servlet Object
        context.addServletMappingDecoded("/home", "ServletDemo"); // mapping servlet <-> URL

        tomcat.start(); // start the server
        tomcat.getServer().await(); // keeps the server running and prevents your Java program from exiting.


    }
}
