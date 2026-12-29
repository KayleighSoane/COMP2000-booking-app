package com.example.bookingapp;

public class UserSession {
// stores current user logged in to allow access and privileges across fragments
    private static UserSession instance;
    private UserDataModel currentUser;


    // private to prevent external instantiation
    private UserSession() {}

    // synchronized = singleton: only one instance of a class can exist
    public static synchronized UserSession getInstance() {
        if (instance == null) { instance = new UserSession(); } // if no session is already created, create one
        return instance;
    }

    // set current user
    public void setCurrentUser(UserDataModel user) { this.currentUser = user; } // when user logs in, set current user in session

    // get current user - returns null if no user is logged in
    public UserDataModel getCurrentUser() {
        return currentUser;
    }

    // returns true if user is a manager, allows manager-only access
    public boolean isManager() {
        return currentUser != null && "manager".equalsIgnoreCase(currentUser.getRole());
    }

    // clear session when user logs out
    public void logout() {
        currentUser = null; // remove user from session
    }




}
