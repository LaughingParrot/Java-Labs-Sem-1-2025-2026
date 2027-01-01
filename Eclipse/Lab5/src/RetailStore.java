public class RetailStore {
	private int[] itemId;
	private double[] price;
	private String itemName[];

	/* The constructor is used here for the initialization purpose */
	public RetailStore() {
		itemId = new int[] { 1001, 1002, 1003, 1004, 1005 };
		price = new double[] { 950.00, 750.00, 450.00, 350.00, 250.00 };
		itemName = new String[] { "Yonex Tennis Racket-950", "Yonex Badminton Racket-750",
				"Silvers Badminton Racket-450", "Cosco Badminton shuttle-350", "Cosco Tennis Racket-250" };
	}

	protected double computePrice(int value) {
		for(int i=0;i<itemId.length;i++) {
			if(value==itemId[i]) return price[i];
		}
		/*
		 * TODO: Complete this method exactly as per the first exercise
		 */
		return 0.0;
	}

	protected String fetchDescription(int value) {
		for(int i=0;i<itemId.length;i++) {
			if(value==itemId[i]) return itemName[i];
		}
		return null;
		/*
		 * TODO: Complete the method so that it returns the description (itemName) of
		 * the product with price equal to the value parameter passed to the method
		 */
	}
}