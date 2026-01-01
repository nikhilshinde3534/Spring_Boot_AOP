package Demo;

import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;

@Aspect
public class Logfile {
	
	@Before("execution(* Demo.Student.display(..))")
	public void beforeDisplay()
	{
		System.out.println("Before Display");
	}
	
	
	@After("execution(* Demo.Student.display(..))")
	public void afterDisplay()
	{
		System.out.println("After Display");
	}
}

