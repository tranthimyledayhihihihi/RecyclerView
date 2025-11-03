package com.example.recyclerview;

import android.content.res.ColorStateList;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class CustomAdapter extends RecyclerView.Adapter<CustomViewHolder> {

    private List<MyModel> modelList;
    private SelectListener listener;

    // Mảng màu sắc cho các icon
    private int[] colors = {
            R.color.primary_blue,
            R.color.primary_purple,
            R.color.primary_green,
            R.color.primary_orange,
            R.color.primary_red,
            R.color.primary_pink
    };

    public CustomAdapter(List<MyModel> modelList, SelectListener listener) {
        this.modelList = modelList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public CustomViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.single_items, parent, false);
        return new CustomViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CustomViewHolder holder, int position) {
        MyModel model = modelList.get(position);

        holder.titleTextView.setText(model.getTitle());
        holder.descriptionTextView.setText(model.getDescription());
        holder.imageView.setImageResource(model.getImage());

        // Đặt màu cho icon container (thay đổi theo position)
        int colorResId = colors[position % colors.length];
        int color = ContextCompat.getColor(holder.itemView.getContext(), colorResId);
        holder.iconContainer.setCardBackgroundColor(color);

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                listener.onItemClicked(model);
            }
        });
    }

    @Override
    public int getItemCount() {
        return modelList.size();
    }
}