package com.tejgroups.SudhirClasses.Pojo;

import org.json.JSONException;
import org.json.JSONObject;

public class NotificationItem {

    public static final String TYPE_ANNOUNCEMENT = "Announcement";
    public static final String TYPE_NOTICE = "Notice";

    public static final String MSG_TYPE_TEXT = "text";
    public static final String MSG_TYPE_IMAGE = "image";
    public static final String MSG_TYPE_PDF = "pdf";

    public final String id;
    public final String title;
    public final String message;
    public final String type;
    public final String messageType;
    public final String attachmentPath;
    public final String senderName;
    public final String createdAt;
    public final boolean isAnnouncement;
    public final String targetType;

    public NotificationItem(String id, String title, String message, String type,
                            String messageType, String attachmentPath, String senderName,
                            String createdAt, boolean isAnnouncement, String targetType) {
        this.id = id;
        this.title = title;
        this.message = message;
        this.type = type;
        this.messageType = messageType;
        this.attachmentPath = attachmentPath;
        this.senderName = senderName;
        this.createdAt = createdAt;
        this.isAnnouncement = isAnnouncement;
        this.targetType = targetType;
    }

    public boolean isAnnouncementType() {
        return TYPE_ANNOUNCEMENT.equalsIgnoreCase(type) || isAnnouncement;
    }

    public boolean hasAttachment() {
        return attachmentPath != null
                && !attachmentPath.isEmpty()
                && !"null".equalsIgnoreCase(attachmentPath);
    }

    public boolean isImage() {
        return MSG_TYPE_IMAGE.equalsIgnoreCase(messageType) && hasAttachment();
    }

    public boolean isPdf() {
        return MSG_TYPE_PDF.equalsIgnoreCase(messageType) && hasAttachment();
    }

    public static NotificationItem fromJson(JSONObject o) throws JSONException {
        String attach = o.isNull("attachment_path") ? null : o.optString("attachment_path", null);
        return new NotificationItem(
                o.optString("id"),
                o.optString("title"),
                o.optString("message"),
                o.optString("type"),
                o.optString("message_type"),
                attach,
                o.optString("sender_name"),
                o.optString("created_at"),
                o.optBoolean("is_announcement", false),
                o.optString("target_type")
        );
    }
}
