package com.kodewala;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.kodewala.logic.UserService;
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
    	
    	UserService user=(UserService)context.getBean(UserService.class);
    	
    	user.displayName();

    }
}
