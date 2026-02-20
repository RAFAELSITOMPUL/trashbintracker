package com.rafael.trashbintracker.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.rafael.trashbintracker.databinding.ItemChatLeftBinding;
import com.rafael.trashbintracker.databinding.ItemChatRightBinding;
import com.rafael.trashbintracker.model.ChatMessage;
import java.util.ArrayList;
import java.util.List;

public class ChatAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    private static final int VIEW_TYPE_SENT = 1;
    private static final int VIEW_TYPE_RECEIVED = 2;
    private List<ChatMessage> messageList = new ArrayList<>();

    public void setMessages(List<ChatMessage> messages) {
        this.messageList = messages;
        notifyDataSetChanged();
    }

    @Override
    public int getItemViewType(int position) {
        if (messageList.get(position).isAdmin()) {
            return VIEW_TYPE_RECEIVED;
        } else {
            return VIEW_TYPE_SENT;
        }
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if (viewType == VIEW_TYPE_SENT) {
            ItemChatRightBinding binding = ItemChatRightBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            return new SentViewHolder(binding);
        } else {
            ItemChatLeftBinding binding = ItemChatLeftBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            return new ReceivedViewHolder(binding);
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        ChatMessage message = messageList.get(position);
        if (getItemViewType(position) == VIEW_TYPE_SENT) {
            ((SentViewHolder) holder).bind(message);
        } else {
            ((ReceivedViewHolder) holder).bind(message);
        }
    }

    @Override
    public int getItemCount() {
        return messageList.size();
    }

    static class SentViewHolder extends RecyclerView.ViewHolder {
        ItemChatRightBinding binding;
        SentViewHolder(ItemChatRightBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
        void bind(ChatMessage message) {
            binding.tvChatSender.setText(message.getSender());
            binding.tvChatMessage.setText(message.getMessage());
            binding.tvChatTimestamp.setText(message.getTimestamp());
        }
    }

    static class ReceivedViewHolder extends RecyclerView.ViewHolder {
        ItemChatLeftBinding binding;
        ReceivedViewHolder(ItemChatLeftBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
        void bind(ChatMessage message) {
            binding.tvChatSender.setText(message.getSender());
            binding.tvChatMessage.setText(message.getMessage());
            binding.tvChatTimestamp.setText(message.getTimestamp());
        }
    }
}
