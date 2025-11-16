package com.example.onlinemedicineadvisor.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.onlinemedicineadvisor.R;
import com.example.onlinemedicineadvisor.model.ChatMessage;

import java.util.List;

public class ChatAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    private Context context;
    private List<ChatMessage> messageList;

    // Message types
    private static final int USER = 1;
    private static final int BOT = 2;

    public ChatAdapter(Context context, List<ChatMessage> messageList) {
        this.context = context;
        this.messageList = messageList;
    }

    @Override
    public int getItemViewType(int position) {
        return messageList.get(position).isUser() ? USER : BOT;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent, int viewType) {

        if (viewType == USER) {
            View view = LayoutInflater.from(context)
                    .inflate(R.layout.item_user_message, parent, false);
            return new UserViewHolder(view);

        } else {
            View view = LayoutInflater.from(context)
                    .inflate(R.layout.item_bot_message, parent, false);
            return new BotViewHolder(view);
        }
    }

    @Override
    public void onBindViewHolder(
            @NonNull RecyclerView.ViewHolder holder, int position) {

        ChatMessage msg = messageList.get(position);

        if (holder instanceof UserViewHolder) {
            UserViewHolder h = (UserViewHolder) holder;
            h.txtUser.setText(msg.getMessage());
            h.txtTime.setText(msg.getTime());
            h.imgProfile.setImageResource(R.drawable.ic_user);

        } else {
            BotViewHolder h = (BotViewHolder) holder;
            h.txtBot.setText(msg.getMessage());
            h.txtTime.setText(msg.getTime());
            h.imgProfile.setImageResource(R.drawable.ic_support);
        }
    }

    @Override
    public int getItemCount() {
        return messageList.size();
    }

    // USER message layout holder
    static class UserViewHolder extends RecyclerView.ViewHolder {
        TextView txtUser, txtTime;
        ImageView imgProfile;

        public UserViewHolder(@NonNull View itemView) {
            super(itemView);
            txtUser = itemView.findViewById(R.id.txtUserMessage);
            txtTime = itemView.findViewById(R.id.txtUserTime);      // NEW
            imgProfile = itemView.findViewById(R.id.imgUserProfile); // NEW
        }
    }

    // BOT message layout holder
    static class BotViewHolder extends RecyclerView.ViewHolder {
        TextView txtBot, txtTime;
        ImageView imgProfile;

        public BotViewHolder(@NonNull View itemView) {
            super(itemView);
            txtBot = itemView.findViewById(R.id.txtBotMessage);
            txtTime = itemView.findViewById(R.id.txtBotTime);        // NEW
            imgProfile = itemView.findViewById(R.id.imgBotProfile);  // NEW
        }
    }
}
