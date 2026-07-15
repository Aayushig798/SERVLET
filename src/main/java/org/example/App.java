package org.example;

import org.apache.catalina.Context;
import org.apache.catalina.LifecycleException;
import org.apache.catalina.startup.Tomcat;
import org.example.servlet.UserServlet;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args ) throws LifecycleException {
        Tomcat tomcat = new Tomcat();
        tomcat.setPort(8080);
        tomcat.getConnector();
        Context context = tomcat.addContext("",null);

        Tomcat.addServlet(context,"userServlet", new UserServlet());
        context.addServletMappingDecoded("/users","userServlet");
        tomcat.start();
        System.out.println("SERVER STARTED ");
        tomcat.getServer().await();
//        System.out.println("SERVER STARTED");

    }
}
