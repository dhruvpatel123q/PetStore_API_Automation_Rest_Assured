package api.test;

import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.UserEndPoint;
import api.payload.User;
import io.restassured.response.Response;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class UserTest {

    Faker faker;
    User userPayload;
    Logger logger;

    @BeforeTest
    public void setup() {

        logger = LogManager.getLogger(UserTest.class);

        logger.info("========== SETUP STARTED ==========");

        faker = new Faker();
        userPayload = new User();

        userPayload.setId(faker.idNumber().hashCode());
        userPayload.setUsername(faker.name().username());
        userPayload.setFirstName(faker.name().firstName());
        userPayload.setLastName(faker.name().lastName());
        userPayload.setEmail(faker.internet().emailAddress());
        userPayload.setPassword(faker.internet().password(5,10));
        userPayload.setPhone(faker.phoneNumber().cellPhone());

        logger.info("Generated User Payload: {}", userPayload);

        logger.info("========== SETUP COMPLETED ==========");
    }

    @Test(priority = 1)
    public void testPostUser() {

        logger.info("========== CREATE USER TEST ==========");

        Response response = UserEndPoint.createUser(userPayload);
        response.then().log().all();

        logger.info("Response Code: {}", response.getStatusCode());

        Assert.assertEquals(response.getStatusCode(), 200);

        logger.info("========== USER CREATED SUCCESSFULLY ==========");
    }

    @Test(priority = 2)
    public void testGetUserByName() {

        logger.info("========== GET USER TEST ==========");

        Response response = UserEndPoint.readUser(userPayload.getUsername());
        response.then().log().all();

        logger.info("Response Code: {}", response.getStatusCode());

        Assert.assertEquals(response.getStatusCode(), 200);

        logger.info("========== USER FETCHED SUCCESSFULLY ==========");
    }

    @Test(priority = 3)
    public void testUpdateUserByName() {

        logger.info("========== UPDATE USER TEST ==========");

        // Update payload
        userPayload.setFirstName(faker.name().firstName());
        userPayload.setLastName(faker.name().lastName());
        userPayload.setEmail(faker.internet().emailAddress());

        logger.info("Updated Payload: {}", userPayload);

        Response response = UserEndPoint.UpdateUser(userPayload.getUsername(), userPayload);
        response.then().log().all();

        logger.info("Update Response Code: {}", response.getStatusCode());

        Assert.assertEquals(response.getStatusCode(), 200);

        logger.info("========== VERIFY UPDATED USER ==========");

        Response responseAfterUpdate = UserEndPoint.readUser(userPayload.getUsername());
        responseAfterUpdate.then().log().all();

        logger.info("Fetch After Update Code: {}", responseAfterUpdate.getStatusCode());

        Assert.assertEquals(responseAfterUpdate.getStatusCode(), 200);

        logger.info("========== USER UPDATED SUCCESSFULLY ==========");
    }

    @Test(priority = 4)
    public void testDeleteUserByName() {

        logger.info("========== DELETE USER TEST ==========");

        Response response = UserEndPoint.deleteUser(userPayload.getUsername());
        response.then().log().all();

        logger.info("Delete Response Code: {}", response.getStatusCode());

        Assert.assertEquals(response.getStatusCode(), 200);

        logger.info("========== USER DELETED SUCCESSFULLY ==========");
    }
}