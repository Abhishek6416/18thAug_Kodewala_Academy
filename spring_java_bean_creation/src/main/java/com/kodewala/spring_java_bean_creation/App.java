package com.kodewala.spring_java_bean_creation;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.kodewala.pojo.User;
import com.kodewala.springconfig.SpringConfig;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
       
    
    	ApplicationContext context=new AnnotationConfigApplicationContext(SpringConfig.class);
    	
    	
    	
    	User user=(User)context.getBean("user1");
    	
    	
    	System.out.println("App.main() "+" "+user.getLastName()+" "+user.getUserName());
    
    }
}
