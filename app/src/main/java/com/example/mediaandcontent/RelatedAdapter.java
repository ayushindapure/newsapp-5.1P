package com.example.mediaandcontent;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class RelatedAdapter extends RecyclerView.Adapter<RelatedAdapter.VH> {

    public interface OnItemClickListener {
        void onItemClick(NewsItem item);
    }

    private final List<NewsItem>      items;
    private final OnItemClickListener listener;

    public RelatedAdapter(List<NewsItem> items, OnItemClickListener listener) {
        this.items    = items;
        this.listener = listener;
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_related, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH holder, int position) {
        NewsItem item = items.get(position);
        holder.ivImage.setImageResource(item.getImageRes());
        holder.tvSource.setText(item.getSource().toUpperCase());
        holder.tvTitle.setText(item.getTitle());
        holder.itemView.setOnClickListener(v -> listener.onItemClick(item));
    }

    @Override
    public int getItemCount() { return items.size(); }

    static class VH extends RecyclerView.ViewHolder {
        ImageView ivImage;
        TextView  tvSource, tvTitle;

        VH(View itemView) {
            super(itemView);
            ivImage  = itemView.findViewById(R.id.iv_related);
            tvSource = itemView.findViewById(R.id.tv_related_source);
            tvTitle  = itemView.findViewById(R.id.tv_related_title);
        }
    }
}