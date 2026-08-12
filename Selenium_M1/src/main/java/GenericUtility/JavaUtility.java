package GenericUtility;

import java.util.Random;

public class JavaUtility {
	
	public int randomNumber(int ran) {
		Random random = new Random();
		int r_num = random.nextInt(ran);
		return r_num;
	}

}
