package com.kodewala;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.kodewala.springAccess.UserService;
import com.kodewala.springConfig.SpringConfig;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
       
    
    
    	ApplicationContext context=new AnnotationConfigApplicationContext(SpringConfig.class);
    	
    	
    	UserService user=(UserService)context.getBean(UserService.class);
    	
    	
    	user.display();;
    }
    
    
}
