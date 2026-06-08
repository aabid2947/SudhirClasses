package com.tejgroups.SudhirClasses.PushNotification;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.iid.FirebaseInstanceId;
import com.google.firebase.iid.InstanceIdResult;

public final class FcmTokenSync {

    private static final String TAG = "FcmTokenSync";
    private static final String BACKEND_URL =
            "https://sudhirclasses.tejitsolutions.com/webservices/updateFCMToken.php";

    private FcmTokenSync() {}

    public static void registerToken(final Context context, final String inquiryId) {
        if (context == null || TextUtils.isEmpty(inquiryId)) {
            Log.w(TAG, "registerToken skipped: inquiryId=" + inquiryId);
            return;
        }
        final Context appCtx = context.getApplicationContext();
        SharedPrefManager.getInstance(appCtx).saveInquiryId(inquiryId);

        String cached = SharedPrefManager.getInstance(appCtx).getDeviceToken();
        if (!TextUtils.isEmpty(cached)) {
            post(appCtx, inquiryId, cached);
            return;
        }

        FirebaseInstanceId.getInstance().getInstanceId()
                .addOnCompleteListener(new OnCompleteListener<InstanceIdResult>() {
                    @Override
                    public void onComplete(Task<InstanceIdResult> task) {
                        if (!task.isSuccessful() || task.getResult() == null) {
                            Log.w(TAG, "FCM token fetch failed", task.getException());
                            return;
                        }
                        String fresh = task.getResult().getToken();
                        SharedPrefManager.getInstance(appCtx).saveDeviceToken(fresh);
                        post(appCtx, inquiryId, fresh);
                    }
                });
    }

    public static void onTokenRefreshed(Context context, String newToken) {
        if (context == null || TextUtils.isEmpty(newToken)) {
            return;
        }
        Context appCtx = context.getApplicationContext();
        String inquiryId = SharedPrefManager.getInstance(appCtx).getInquiryId();
        if (TextUtils.isEmpty(inquiryId)) {
            Log.d(TAG, "Token refreshed but no inquiry_id yet — will sync at next login");
            return;
        }
        post(appCtx, inquiryId, newToken);
    }

    private static void post(Context appCtx, String inquiryId, String token) {
        final String url = Uri.parse(BACKEND_URL)
                .buildUpon()
                .appendQueryParameter("inquiry_id", inquiryId)
                .appendQueryParameter("fcm_token", token)
                .build()
                .toString();

        Log.d(TAG, "POST " + url);
        StringRequest req = new StringRequest(Request.Method.POST, url,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        Log.d(TAG, "Backend response: " + response);
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.w(TAG, "Backend error: "
                                + (error == null ? "null" : error.toString()));
                    }
                });
        RequestQueue queue = Volley.newRequestQueue(appCtx);
        queue.add(req);
    }
}
