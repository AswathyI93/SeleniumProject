package testpkg;

import org.testng.annotations.Test;

import basepkg.BaseClass;

public class LoginTest extends BaseClass
{
	@Test
	public void LoginTest() throws Exception
	{
		Log.SetValuesLogin("zxzxzx@gmail.com", "zxzxzx123*");
		Log.LoginClick();
		
		
	}
}