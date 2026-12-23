package com.has_a;

public class PhoneMain {
	 public static void main(String[] args) {

	        System.out.println("CellPhone Details !!!");

	        CellPhone phone2 = new CellPhone();
	        phone2.acceptCellPhoneDetails();
	        System.out.println(phone2);

	        System.out.println("SmartPhone Details !!!");

	        SmartPhone phone1 = new SmartPhone();
	        phone1.acceptSmartPhoneDetails();
	        System.out.println(phone1);

	        System.out.println("LandLinePhone Details !!!");

	        LandlinePhone phone = new LandlinePhone();
	        phone.acceptLandLinePhoneDEtails();
	        System.out.println(phone);
	    }
	}




