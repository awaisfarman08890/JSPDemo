package com.awais;

import com.awais.config.WebConfig;
import jakarta.servlet.ServletException;
import org.apache.catalina.Context;
import org.apache.catalina.LifecycleException;
import org.apache.catalina.Wrapper;
import org.apache.catalina.startup.Tomcat;
import org.apache.jasper.servlet.JspServlet;
import org.apache.jasper.servlet.JasperInitializer;
import org.springframework.web.context.support.AnnotationConfigWebApplicationContext;
import org.springframework.web.servlet.DispatcherServlet;

import java.io.File;
import java.util.Set;

public class Main {

    public static void main(String[] args) throws LifecycleException {

        // Create Tomcat server
        Tomcat tomcat = new Tomcat();

        // Set server port
        tomcat.setPort(8080);

        // Initialize connector
        tomcat.getConnector();

        // Web application configuration
        String contextPath = "";
        String baseDoc = new File("src/main/webapp").getAbsolutePath();

        Context context = tomcat.addWebapp(contextPath, baseDoc);

        // JSP Configuration

        context.addServletContainerInitializer(
                new JasperInitializer(),
                Set.of()
        );

        // Create JSP Servlet
        Wrapper jspWrapper = Tomcat.addServlet(
                context,
                "jsp",
                new JspServlet()
        );

        // Load JSP servlet on startup
        jspWrapper.setLoadOnStartup(3);

        // JSP URL mappings
        context.addServletMappingDecoded(
                "*.jsp",
                "jsp"
        );

        context.addServletMappingDecoded(
                "*.jspx",
                "jsp"
        );

        // Spring MVC Configuration

        // Create Spring Web Application Context
        AnnotationConfigWebApplicationContext springContext =
                new AnnotationConfigWebApplicationContext();

        // Register Spring configuration
        springContext.register(WebConfig.class);

        // Create DispatcherServlet
        DispatcherServlet dispatcherServlet =
                new DispatcherServlet(springContext);

        // Register DispatcherServlet with Tomcat
        Tomcat.addServlet(
                context,
                "dispatcherServlet",
                dispatcherServlet
        );

        // Map DispatcherServlet to /
        context.addServletMapping(
                "/",
                "dispatcherServlet"
        );

        // Start Tomcat

        tomcat.start();

        // Keep server running
        tomcat.getServer().await();
    }
}