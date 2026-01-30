package demo;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class log4demo {
private static Logger logger=LogManager.getLogger(log4demo.class);

public static void main(String[] args)
{
	  System.out.println("Hello World!");
	  
	  logger.fatal("this will run");
	  logger.info("this is a information message");
	  logger.trace("this is debug message");
	  
	  
     System.out.println("ended");
}
}
