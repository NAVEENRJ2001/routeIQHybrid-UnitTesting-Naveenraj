package Utilities;

import com.github.javafaker.Faker;

public class FakerUtils {

	private static final Faker faker = new Faker();

	// Name
	public String getName() {
		return faker.name().fullName();
	}

	public String getFirstName() {
		return faker.name().firstName();
	}

	public String getLastName() {
		return faker.name().lastName();
	}

	// Contact details
	public String getEmail() {
		return "testing" + System.currentTimeMillis() + "@gmail.com";
	}

	public String getPhoneNumber() {
		return "9" + faker.number().digits(9);
	}

	// Address
	public String getAddress() {
		return faker.address().fullAddress();
	}

	public String getStreetAddress() {
		return faker.address().streetAddress();
	}

	public String getCity() {
		return faker.address().city();
	}

	public String getState() {
		return faker.address().state();
	}

	public String getZipCode() {
		return faker.address().zipCode();
	}

	// Professional details
	public String getCompanyName() {
		return faker.company().name();
	}

	public String getJobTitle() {
		return faker.job().title();
	}

//	    Date
	public String getCurrentDate() {
		return java.time.LocalDate.now().format(java.time.format.DateTimeFormatter.ofPattern("dd-MM-yyyy"));
	}

	public String getFutureDate() {
		return faker.date().future(10, java.util.concurrent.TimeUnit.DAYS).toString();
	}

	public String getPastDate() {
		return faker.date().past(10, java.util.concurrent.TimeUnit.DAYS).toString();
	}
	// VehicleNumber 
	public String getVehicleNumber() {
		return "TN39W" + faker.number().digits(4);
		

	}
	//CustomerCode 
	public String getCustomerCode() {
		return "CUST-" + faker.number().digits(3);
		
		

	}
	//GST Number 
	public String getGstNumber() {
		return "GSTIN3" + faker.number().digits(11);
		

	}
	//AdharrNumber 
	public String getAdharNumber() {
		return "8" + faker.number().digits(11);
		

	}
	//DrivingLicence 
	public String getLicenceNumber() {
		return "TN94-W-" + faker.number().digits(9);
		

	}
	
	

}
