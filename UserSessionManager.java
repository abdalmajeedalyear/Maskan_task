package com.example.maskan;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;

public class UserSessionManager {
    private static final String PREF_NAME = "UserSessionPrefs";
    private static final String KEY_USER_ID = "userId";
    private static final String KEY_USER_EMAIL = "userEmail";
    private static final String KEY_IS_LOGGED_IN = "isLoggedIn";

    private SharedPreferences sharedPreferences;
    private SharedPreferences.Editor editor;
    private Context context;

    // Constructor
    public UserSessionManager(Context context) {
        this.context = context;
        sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        editor = sharedPreferences.edit();
    }

    // ✅ حفظ بيانات تسجيل دخول المستخدم
    public void createUserLoginSession(int userId, String email) {
        editor.putBoolean(KEY_IS_LOGGED_IN, true);
        editor.putInt(KEY_USER_ID, userId);
        editor.putString(KEY_USER_EMAIL, email);
        editor.commit(); // أو editor.apply();
        Log.d("UserSession", "تم حفظ جلسة المستخدم، المعرف: " + userId);
    }

    // ✅ الحصول على معرف المستخدم الحالي
    public int getCurrentUserId() {
        int userId = sharedPreferences.getInt(KEY_USER_ID, -1); // -1 تعني عدم وجود مستخدم
        Log.d("UserSession", "جلب معرف المستخدم من الجلسة: " + userId);
        return userId;
    }

    // ✅ التحقق مما إذا كان أي مستخدم قد سجل دخوله
    public boolean isUserLoggedIn() {
        return sharedPreferences.getBoolean(KEY_IS_LOGGED_IN, false);
    }

    // ✅ تسجيل خروج المستخدم (مسح بيانات الجلسة)
    public void logoutUser() {
        editor.clear();
        editor.commit();
        Log.d("UserSession", "تم تسجيل خروج المستخدم");
    }
}