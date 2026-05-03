package com.test.selenium.testng.config;

public class SeleniumConfig {

private static final String HEADLESS_PROPERTY = "headless";
	
    private static final boolean DEFAULT_HEADLESS = false;
    
	public static final int LOAD_WAIT = Integer.parseInt(ConfigReader.getProperty("selenium.load.wait"));

	public static final int IMPLICIT_WAIT = Integer.parseInt(ConfigReader.getProperty("selenium.implicit.wait"));

	public static final int SCRIPT_WAIT = Integer.parseInt(ConfigReader.getProperty("selenium.script.wait"));

	public static final int EXPLICIT_WAIT = Integer.parseInt(ConfigReader.getProperty("selenium.explicit.wait"));
	
	public static final int HEADLESS_WIDTH = Integer.parseInt(ConfigReader.getProperty("selenium.headless.width"));
	
	public static final int HEADLESS_HEIGHT = Integer.parseInt(ConfigReader.getProperty("selenium.headless.height"));
	
	public static boolean isHeadless() {
        return Boolean.parseBoolean(
            System.getProperty(HEADLESS_PROPERTY, String.valueOf(DEFAULT_HEADLESS))
        );
    }
		
	public static final String BASE_URL = ConfigReader.getProperty("base.url"); 
	
	public static final String CAMPAIGN_URL = BASE_URL + ConfigReader.getProperty("campaign.url");

    public static final String CONTACT_US_URL = BASE_URL + ConfigReader.getProperty("contact.us.url");

    public static final String SIGN_IN_URL = BASE_URL + ConfigReader.getProperty("sign.in.url");

    public static final String CART_URL = BASE_URL + ConfigReader.getProperty("cart.url");

    public static final String CLOTHES_MEN_URL = BASE_URL + ConfigReader.getProperty("clothes.men.url");

    public static final String CLOTHES_WOMEN_URL = BASE_URL + ConfigReader.getProperty("clothes.women.url");

    public static final String ACCESSORIES_STATIONERY_URL = BASE_URL + ConfigReader.getProperty("accessories.stationery.url");

    public static final String ACCESSORIES_HOME_ACCESSORIES_URL = BASE_URL + ConfigReader.getProperty("accessories.home.accessories.url");

    public static final String ART_URL = BASE_URL + ConfigReader.getProperty("art.url");

    public static final String PRODUCTS_PRICES_DROP_URL = BASE_URL + ConfigReader.getProperty("products.prices.drop.url");

    public static final String PRODUCTS_NEW_PRODUCTS_URL = BASE_URL + ConfigReader.getProperty("products.new.products.url");

    public static final String PRODUCTS_BEST_SALES_URL = BASE_URL + ConfigReader.getProperty("products.best.sales.url");

    public static final String OUR_COMPANY_DELIVERY_URL = BASE_URL + ConfigReader.getProperty("company.delivery.url");

    public static final String OUR_COMPANY_LEGAL_NOTICE_URL = BASE_URL + ConfigReader.getProperty("company.legal.notice.url");

    public static final String OUR_COMPANY_TERMS_AND_CONDITIONS_OF_USE_URL = BASE_URL + ConfigReader.getProperty("company.terms.url");

    public static final String OUR_COMPANY_ABOUT_US_URL = BASE_URL + ConfigReader.getProperty("company.about.us.url");

    public static final String OUR_COMPANY_SECURE_PAYMENT_URL = BASE_URL + ConfigReader.getProperty("company.secure.payment.url");

    public static final String OUR_COMPANY_CONTACT_US_URL = BASE_URL + ConfigReader.getProperty("company.contact.us.url");

    public static final String OUR_COMPANY_PERSONAL_INFO_URL = BASE_URL + ConfigReader.getProperty("company.personal.info.url");

    public static final String OUR_COMPANY_ORDERS_URL = BASE_URL + ConfigReader.getProperty("company.orders.url");

    public static final String OUR_COMPANY_CREDIT_SLIPS_URL = BASE_URL + ConfigReader.getProperty("company.credit.slips.url");

    public static final String OUR_COMPANY_ADDRESSES_URL = BASE_URL + ConfigReader.getProperty("company.addresses.url");
}




