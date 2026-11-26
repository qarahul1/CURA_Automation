package dataproviders;

import org.testng.annotations.DataProvider;

public class TestDataProvider {

    @DataProvider(name = "loginData")
    public Object[][] loginData() {

        return new Object[][]{

                {
                        "John Doe",
                        "ThisIsNotAPassword"
                },

                {
                        "WrongUser",
                        "WrongPassword"
                }
        };
    }
}

