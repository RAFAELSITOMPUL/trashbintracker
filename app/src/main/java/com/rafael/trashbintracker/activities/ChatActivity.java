package com.rafael.trashbintracker.activities;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.rafael.trashbintracker.adapter.ChatAdapter;
import com.rafael.trashbintracker.database.AppDatabase;
import com.rafael.trashbintracker.databinding.ActivityChatBinding;
import com.rafael.trashbintracker.model.ChatMessage;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class ChatActivity extends AppCompatActivity {

    private ActivityChatBinding binding;
    private ChatAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityChatBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        adapter = new ChatAdapter();
        binding.rvChat.setLayoutManager(new LinearLayoutManager(this));
        binding.rvChat.setAdapter(adapter);

        AppDatabase db = AppDatabase.getDatabase(getApplication());
        db.chatDao().getAllMessages().observe(this, messages -> {
            adapter.setMessages(messages);
            binding.rvChat.scrollToPosition(messages.size() - 1);
        });

        binding.btnSendChat.setOnClickListener(v -> {
            String msgText = binding.etChatMessage.getText().toString();
            if (!msgText.isEmpty()) {
                String timestamp = new SimpleDateFormat("HH:mm", Locale.getDefault()).format(new Date());
                ChatMessage message = new ChatMessage("User", msgText, timestamp, false);
                
                AppDatabase.databaseWriteExecutor.execute(() -> {
                    db.chatDao().insert(message);
                });
                
                binding.etChatMessage.setText("");
            }
        });
    }
}
