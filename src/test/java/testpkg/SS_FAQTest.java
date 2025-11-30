package testpkg;

import org.testng.annotations.Test;

import basepkg.BaseClass;

public class SS_FAQTest extends BaseClass
{
	@Test
	public void screenshotAndPageDown() throws Exception
	{
		FAQ.FAQClick();
		//AbtUs.notification();
		FAQ.screenshot();
	}
}


//<class name="testpkg.AboutUsTest"/>