package com.kodewala;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.kodewala.pojo.DriverUser;
import com.kodewala.springConfig.SpringContextConfig;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
    	
    	
    	ApplicationContext context =new AnnotationConfigApplicationContext(SpringContextConfig.class);
    	
    	
    	DriverUser user=(DriverUser)context.getBean("user1");
    	
    	
    	DriverUser user2=(DriverUser)context.getBean("user2");
    	
    	System.out.println("App.main() "+user.getFirstName()+" "+user.getLastName());
    	
    	System.out.println("App "+user2.getFirstName()+" "+user2.getLastName());
    }
    
    
}
