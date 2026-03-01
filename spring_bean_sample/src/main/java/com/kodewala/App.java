package com.kodewala;

import org.springframework.context.ApplicationContext;
//import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.pojo.Account;

public class App 
{
    public static void main( String[] args )
    {
       
    	
    	String path="resources/applicationContext.xml";
    	
    	
    	ApplicationContext context=new ClassPathXmlApplicationContext(path);
    	
    	Account account= (Account)context.getBean("acc1");
    	
    	
    	System.out.println(account.getAge()+" "+account.getFirstName()+" "+account.getLastName());
    	
    	
    }
}
