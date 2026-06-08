package com.tejgroups.SudhirClasses.Adapters;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.support.annotation.NonNull;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.support.v7.widget.CardView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.tejgroups.SudhirClasses.Pojo.NotificationItem;
import com.tejgroups.SudhirClasses.R;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class NotificationListAdapter extends RecyclerView.Adapter<NotificationListAdapter.VH> {

    private static final String ASSET_BASE = "https://sudhirclasses.tejitsolutions.com/";

    private final Context context;
    private final List<NotificationItem> items;
    private final SimpleDateFormat inFmt =
            new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);
    private final SimpleDateFormat outFmt =
            new SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.US);

    private String highlightId;

    public NotificationListAdapter(Context context, List<NotificationItem> items) {
        this.context = context;
        this.items = items;
    }

    public void setHighlightId(String id) {
        this.highlightId = id;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_notification, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {
        final NotificationItem item = items.get(position);

        boolean announcement = item.isAnnouncementType();
        h.root.setBackgroundResource(announcement
                ? R.drawable.bg_notification_announcement
                : R.drawable.bg_notification_notice);
        h.chip.setBackgroundResource(announcement
                ? R.drawable.bg_chip_announcement
                : R.drawable.bg_chip_notice);
        h.chip.setText(announcement ? "Announcement" : "Notice");

        h.title.setText(TextUtils.isEmpty(item.title) ? "(no title)" : item.title);

        if (TextUtils.isEmpty(item.message)) {
            h.message.setVisibility(View.GONE);
        } else {
            h.message.setVisibility(View.VISIBLE);
            h.message.setText(item.message.trim());
        }

        h.time.setText(formatTime(item.createdAt));

        String sender = TextUtils.isEmpty(item.senderName) ? "Admin" : item.senderName;
        h.sender.setText("— " + sender);

        if (item.isImage()) {
            final String url = ASSET_BASE + item.attachmentPath.replace("\\/", "/");
            h.image.setVisibility(View.VISIBLE);
            Glide.with(context).load(url).into(h.image);
            h.image.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    openUrl(url);
                }
            });
        } else {
            h.image.setVisibility(View.GONE);
            h.image.setOnClickListener(null);
        }

        if (item.isPdf()) {
            final String url = ASSET_BASE + item.attachmentPath.replace("\\/", "/");
            h.pdfRow.setVisibility(View.VISIBLE);
            h.pdfRow.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    openUrl(url);
                }
            });
        } else {
            h.pdfRow.setVisibility(View.GONE);
            h.pdfRow.setOnClickListener(null);
        }

        boolean highlight = highlightId != null && highlightId.equals(item.id);
        h.card.setCardElevation(highlight ? 10f : 2f);
    }

    private void openUrl(String url) {
        try {
            Intent i = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
            i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            context.startActivity(i);
        } catch (Exception ignored) {}
    }

    private String formatTime(String raw) {
        if (TextUtils.isEmpty(raw)) return "";
        try {
            Date d = inFmt.parse(raw);
            return d == null ? raw : outFmt.format(d);
        } catch (ParseException e) {
            return raw;
        }
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class VH extends RecyclerView.ViewHolder {
        final CardView card;
        final LinearLayout root;
        final TextView chip;
        final TextView title;
        final TextView message;
        final TextView time;
        final TextView sender;
        final ImageView image;
        final LinearLayout pdfRow;

        VH(View itemView) {
            super(itemView);
            card = itemView.findViewById(R.id.notification_card);
            root = itemView.findViewById(R.id.notification_root);
            chip = itemView.findViewById(R.id.notification_type_chip);
            title = itemView.findViewById(R.id.notification_title);
            message = itemView.findViewById(R.id.notification_message);
            time = itemView.findViewById(R.id.notification_time);
            sender = itemView.findViewById(R.id.notification_sender);
            image = itemView.findViewById(R.id.notification_image);
            pdfRow = itemView.findViewById(R.id.notification_pdf_row);
        }
    }
}
