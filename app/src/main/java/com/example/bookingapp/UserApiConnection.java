package com.example.bookingapp;

import android.content.Context;
import android.util.Log;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.JsonRequest;
import com.android.volley.toolbox.Volley;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import org.json.JSONArray;
import org.json.JSONObject;

import java.lang.reflect.Type;
import java.util.List;

public class UserApiConnection {

    private static final String BASE_URL = "https://jsonplaceholder.typicode.com/users";
            // "http://10.0.2.2/comp2000/coursework/read_all_users/10860938"; // API endpoint
    private final RequestQueue requestQueue;
    private static final Gson gson = new Gson();

    // take user's entered credentials, check if they exist in the API database
    public interface AuthCallback {
        void onSuccess(UserDataModel user); // if user exists, return user data
        void onError(String errorMessage); // if user doesn't exist, return error message
    }

    public UserApiConnection(Context context) {
        this.requestQueue = Volley.newRequestQueue(context.getApplicationContext());
    }

    public void authenticate(String email, String password, AuthCallback callback) {
        JsonArrayRequest request = new JsonArrayRequest(
                Request.Method.GET, // GET request
                BASE_URL,
                null,
                response -> {
                    try {
                        Type listType = new TypeToken<List<UserDataModel>>() {}.getType();
                        List<UserDataModel> users = gson.fromJson(response.toString(), listType);

                        UserDataModel matchedUser = null;
                        for (UserDataModel u : users) {
                            if (u.getEmail().equals(email) && u.getPassword().equals(password)) {
                                matchedUser = u;
                                Log.d("Matched user found", matchedUser.toString());
                                break;
                            }
                        }

                        if (matchedUser != null) {
                            callback.onSuccess(matchedUser);
                        } else {
                            callback.onError("User not found");
                        }
                    } catch (Exception e) {
                        callback.onError("Gson parsing error: " + e.getMessage());
                    }
                },
                error -> {
                    Log.e("UserApiConnection", "Volley Network Error: " + error.toString(), error);
                    String errorMsg = (error.networkResponse != null) ? "Server Error: " + error.networkResponse.statusCode
                    : "Unable to connect to API server. Check Wi-Fi connection.";
                    callback.onError(errorMsg);
                }
        );
        requestQueue.add(request);
    }
}
