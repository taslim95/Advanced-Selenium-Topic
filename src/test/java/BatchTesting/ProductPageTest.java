package BatchTesting;

import org.testng.annotations.Test;

/*
 * 1..AddProductToWishList()
 * 2. AddProductToCart()
 * 3. SelectQuantity()
 */
public class ProductPageTest {
	@Test
	public void AddProductToWishList() {
		System.out.println("AddProductToWishList passed");
	}
	@Test
	public void AddProductToCart() {
		System.out.println("AddProductToCart passed");
	}
	@Test
	public void SelectQuantity() {
		System.out.println("SelectQuantity passed");
	}
}
