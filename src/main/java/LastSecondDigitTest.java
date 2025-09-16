import org.junit.Test;

import junit.framework.Assert;
public class LastSecondDigitTest {
	@Test
	public void testCase1()
	{
		Assert.assertEquals(2,LastSecondDigit.lastSecondDigit(123));
	}
	@Test
	public void testCase2()
	{
		Assert.assertEquals(2,LastSecondDigit.lastSecondDigit(-123));
	}
}
