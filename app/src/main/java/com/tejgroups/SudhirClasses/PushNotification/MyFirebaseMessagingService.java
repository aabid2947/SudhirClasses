package com.tejgroups.SudhirClasses.PushNotification;

import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;

import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;

import java.util.Map;

import com.tejgroups.SudhirClasses.MainActivity;
import com.tejgroups.SudhirClasses.Views.NotificationListActivity;

public class MyFirebaseMessagingService extends FirebaseMessagingService {
    private static final String TAG = "MyFirebaseMsgService";

    public static final String EXTRA_SCREEN = "screen";
    public static final String EXTRA_BROADCAST_ID = "broadcast_id";
    public static final String EXTRA_TYPE = "type";

    private static final String SCREEN_BROADCAST_DETAILS = "BroadcastDetails";

    @Override
    public void onNewToken(String token) {
        Log.d(TAG, "FCM token refreshed: " + token);
        SharedPrefManager.getInstance(getApplicationContext()).saveDeviceToken(token);
        FcmTokenSync.onTokenRefreshed(getApplicationContext(), token);
    }

    @Override
    public void onMessageReceived(RemoteMessage remoteMessage) {
        Map<String, String> data = remoteMessage.getData();
        Log.d(TAG, "Data payload: " + data);

        String title = null;
        String body = null;
        String imageUrl = null;

        if (remoteMessage.getNotification() != null) {
            title = remoteMessage.getNotification().getTitle();
            body = remoteMessage.getNotification().getBody();
        }

        if (TextUtils.isEmpty(title) && data.containsKey("title")) {
            title = data.get("title");
        }
        if (TextUtils.isEmpty(body) && data.containsKey("message")) {
            body = data.get("message");
        }
        if (data.containsKey("image")) {
            imageUrl = data.get("image");
        }

        if (TextUtils.isEmpty(title) && TextUtils.isEmpty(body)) {
            Log.d(TAG, "No title/body — nothing to show");
            return;
        }

        Intent tapIntent = buildTapIntent(data);

        MyNotificationManager mgr = new MyNotificationManager(getApplicationContext());
        if (!TextUtils.isEmpty(imageUrl) && !"null".equalsIgnoreCase(imageUrl)) {
            mgr.showBigNotification(
                    title == null ? "" : title,
                    body == null ? "" : body,
                    imageUrl,
                    tapIntent);
        } else {
            mgr.showSmallNotification(
                    title == null ? "" : title,
                    body == null ? "" : body,
                    tapIntent);
        }
    }

    private Intent buildTapIntent(Map<String, String> data) {
        String screen = data.get(EXTRA_SCREEN);
        String broadcastId = data.get(EXTRA_BROADCAST_ID);
        if (TextUtils.isEmpty(broadcastId)) {
            broadcastId = data.get("id");
        }

        Intent intent;
        if (SCREEN_BROADCAST_DETAILS.equalsIgnoreCase(screen)
                || !TextUtils.isEmpty(broadcastId)) {
            intent = new Intent(getApplicationContext(), NotificationListActivity.class);
            if (!TextUtils.isEmpty(broadcastId)) {
                intent.putExtra(NotificationListActivity.EXTRA_HIGHLIGHT_BROADCAST_ID, broadcastId);
            }
        } else {
            intent = new Intent(getApplicationContext(), MainActivity.class);
        }
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);
        return intent;
    }
}
