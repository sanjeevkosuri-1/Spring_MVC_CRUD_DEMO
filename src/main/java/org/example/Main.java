package org.example;

import org.apache.catalina.startup.Tomcat;
import java.io.File;

public class Main {

    public static void main(String[] args) throws Exception {

        System.out.println("Hello World");

        // Create Tomcat object
        Tomcat tomcat = new Tomcat();

        // Set port number
        tomcat.setPort(8080);

        // Initialize connector
        tomcat.getConnector();

        // Set web application path
        String contextPath = "";

        String docBase = new File("src/main/webapp")
                .getAbsolutePath();

        // Add web application
        tomcat.addWebapp(contextPath, docBase);

        // Start Tomcat
        tomcat.start();

        // Keep server running
        tomcat.getServer().await();
    }
}