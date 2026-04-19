package ru.praktikum.stellarburgers.api;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import ru.praktikum.stellarburgers.api.model.CreateUserRequest;
import ru.praktikum.stellarburgers.api.model.LoginRequest;

import static io.restassured.RestAssured.given;

public class UserApi {

    private static final String BASE_URL = "https://stellarburgers.education-services.ru/api";

    @Step("Создать пользователя через API")
    public static Response createUser(String email, String password, String name) {
        CreateUserRequest request = new CreateUserRequest(email, password, name);
        return given()
                .header("Content-type", "application/json")
                .body(request)
                .post(BASE_URL + "/auth/register");
    }

    @Step("Авторизоваться через API")
    public static String login(String email, String password) {
        LoginRequest request = new LoginRequest(email, password);
        return given()
                .header("Content-type", "application/json")
                .body(request)
                .post(BASE_URL + "/auth/login")
                .then()
                .extract()
                .path("accessToken");
    }

    @Step("Удалить пользователя через API")
    public static void deleteUser(String accessToken) {
        if (accessToken != null) {
            given()
                    .header("Authorization", accessToken)
                    .delete(BASE_URL + "/auth/user");
        }
    }
}
