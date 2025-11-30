package testpkg;

import org.testng.annotations.Test;

import basepkg.BaseClass;

public class LogOutTest extends BaseClass
{
	@Test
	public void LogOutTest() throws Exception
	{
		LogOut.LogOutClick();
	}
}
