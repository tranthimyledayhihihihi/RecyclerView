package com.example.recyclerview;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

public class CustomViewHolder extends RecyclerView.ViewHolder {

    public CardView iconContainer;
    public ImageView imageView;
    public TextView titleTextView;
    public TextView descriptionTextView;

    public CustomViewHolder(@NonNull View itemView) {
        super(itemView);

        iconContainer = itemView.findViewById(R.id.iconContainer);
        imageView = itemView.findViewById(R.id.imageView);
        titleTextView = itemView.findViewById(R.id.titleTextView);
        descriptionTextView = itemView.findViewById(R.id.descriptionTextView);
    }
}