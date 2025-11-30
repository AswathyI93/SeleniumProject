package testpkg;

import org.testng.annotations.Test;

import basepkg.BaseClass;
import pagepkg.ProductSearch;

public class ProductSearchTest extends BaseClass
{
	@Test
	public void prodSel()
	{
		Prod.MouseHover();
		Prod.ToySelection();
		Prod.BestSeller();
	}
}