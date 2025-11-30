package testpkg;

import org.testng.annotations.Test;

import basepkg.BaseClass;
import pagepkg.RegistrationPage;


public class RegistrationPageTest extends BaseClass
{
	
	@Test
	public void RegisterTest() throws Exception
	{
		Reg.RegNowBtn();
		Reg.setValues("Aswathy", "I", "6786556789", "zxzxzx@gmail.com", "zxzxzx123*");
		Thread.sleep(1000);
		Reg.RegisterBtnClick();
	}
}

