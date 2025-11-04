package com.api.clientCredentialsOAuth.files;

public class TokenData {
    public static String accessToken = "";

    public static void addNewAccessToken(String accessToken){
        TokenData.accessToken = accessToken;
    }
}
