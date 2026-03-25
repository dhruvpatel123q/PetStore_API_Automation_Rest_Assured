package api.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import api.endpoints.UserEndPoint;
import api.payload.User;
import api.utilities.DataProviders;   // ✅ IMPORT THIS
import io.restassured.response.Response;

public class DDTests {

    @Test(priority = 1, dataProvider = "Data", dataProviderClass = DataProviders.class)
    public void testDDT(String UserId, String UserName, String FirstName, String LastName, String Email, String Password, String Phone)
    {
        User userPayload = new User();

        userPayload.setId(Integer.parseInt(UserId));
        userPayload.setUsername(UserName);
        userPayload.setFirstName(FirstName);
        userPayload.setLastName(LastName);
        userPayload.setEmail(Email);
        userPayload.setPassword(Password);
        userPayload.setPhone(Phone);

        Response response = UserEndPoint.createUser(userPayload);
        Assert.assertEquals(response.getStatusCode(), 200);
    }

    @Test(priority = 2, dataProvider = "Names", dataProviderClass = DataProviders.class)
    public void testDeleteDT2(String UserName)
    {
        Response response = UserEndPoint.deleteUser(UserName);
        Assert.assertEquals(response.getStatusCode(), 200);
    }
}