package com.example.mediaandcontent;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class NewsAdapter extends RecyclerView.Adapter<NewsAdapter.VH> {

    public interface OnItemClickListener {
        void onItemClick(NewsItem item);
    }

    private List<NewsItem>       items;
    private final OnItemClickListener listener;

    public NewsAdapter(List<NewsItem> items, OnItemClickListener listener) {
        this.items    = items;
        this.listener = listener;
    }

    /** Swap the data and refresh — used when search/filter changes. */
    public void updateData(List<NewsItem> newItems) {
        this.items = newItems;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_news, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH holder, int position) {
        NewsItem item = items.get(position);
        holder.ivImage.setImageResource(item.getImageRes());
        holder.tvSource.setText(item.getSource().toUpperCase());
        holder.tvTitle.setText(item.getTitle());
        holder.tvCategory.setText(item.getCategory());
        holder.itemView.setOnClickListener(v -> listener.onItemClick(item));
    }

    @Override
    public int getItemCount() { return items.size(); }

    static class VH extends RecyclerView.ViewHolder {
        ImageView ivImage;
        TextView  tvSource, tvTitle, tvCategory;

        VH(View itemView) {
            super(itemView);
            ivImage    = itemView.findViewById(R.id.iv_news);
            tvSource   = itemView.findViewById(R.id.tv_news_source);
            tvTitle    = itemView.findViewById(R.id.tv_news_title);
            tvCategory = itemView.findViewById(R.id.tv_news_category);
        }
    }
}