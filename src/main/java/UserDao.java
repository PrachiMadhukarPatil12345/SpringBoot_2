import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

public class UserDao implements InitializingBean,DisposableBean
{
	public void init()
	{
		System.out.println("Getting connection");
	}
	
	public void getData()
	{
		System.out.println("getting data from db");
	}
	
	@Override
	public void destroy()  // method of DisposableBean
	{
		System.out.println("Closing the db connection");
	}

	@Override
	public void afterPropertiesSet() throws Exception
	{
		System.out.println("Getting the DB Connection !!! this is afterPropertiesSet()method");
		
	}
	// we r not calling above 2 methods utomcally calld by IOC

}
