class AddressList {
	public static int countAddressWithCity(Address[] addressList, String city) {
		int count=0;
		for(Address addres:addressList) {
			if(addres.getCity()==city) count++;
		}
		return count;
		/*
		 * TODO: Complete this method so that it returns the count of the addresses from
		 * addressList which have the city attribute equals to city parameter passed for
		 * this method.
		 */
	}// End of method countAddressWithCity()

	public static int countAddressWithPin(Address[] addressList, String strP) {
		int count=0;
		for(Address addres:addressList) {
			String pin=addres.getPin();
			if((pin==null)||(pin.length()==0)) return -1;
			if(pin.startsWith(strP)) count++;
		}
		return count;
		/*
		 * TODO: Complete this method so that it returns the count of the addresses from
		 * addressList which have the pin attribute starting with strP parameter passed
		 * for this method. For this and the above method, if the length of any passed
		 * argument is zero or value of any passed argument is null then it returns -1.
		 */
	}// End of method countAddressWithCity()

	public static Address[] getAddressWithCity(Address[] addressList, String city) {
		int AddressWithCitycount=countAddressWithCity(addressList, city);
		if(AddressWithCitycount==0) return null;
		var AddressList=new Address[AddressWithCitycount];
		int count=0;
		for(Address addres:addressList) {
			if(addres.getCity()==city) {
				AddressList[count++]=addres;
			}
		}
		/*
		 * TODO: Complete this method so that it returns all the addresses from
		 * addressList by storing them in String[] which have the city attribute equals
		 * to city parameter passed for this method. If addressList does not contain any
		 * address with city attribute value equal to city parameter passed for this
		 * method even then it returns null.
		 */
		return AddressList;
	}// End of method getAddressWithCity()

	public static Address[] getAddressWithPin(Address[] addressList, String strP) {		int AddressWithCitycount=countAddressWithPin(addressList, strP);
	if(AddressWithCitycount==0) return null;
	var AddressList=new Address[AddressWithCitycount];
	int count=0;
	for(Address addres:addressList) {
		if(addres.getPin()==strP) {
			AddressList[count++]=addres;
		}
	}
	/*
	 * TODO: Complete this method so that it returns all the addresses from
	 * addressList by storing them in String[] which have the city attribute equals
	 * to city parameter passed for this method. If addressList does not contain any
	 * address with city attribute value equal to city parameter passed for this
	 * method even then it returns null.
	 */
	return AddressList;
		/*
		 * TODO: Complete this method so that it returns all the addresses from
		 * addressList by storing them in String[] which have their pin attribute
		 * starting with strP parameter passed for this method. For this and the above
		 * method, if the length of any passed argument is zero or value of any passed
		 * argument is null then it returns null. If addressList does not contain any
		 * address whose pins attribute value starts with strP parameter passed for this
		 * method even then it returns null.
		 */
	}// End of method getAddressWithCity()
}// End of class AddressList