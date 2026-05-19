package com.example.mediaandcontent;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class DetailFragment extends Fragment {

    private static final String ARG_ITEM = "news_item";

    public static DetailFragment newInstance(NewsItem item) {
        DetailFragment f = new DetailFragment();
        Bundle args = new Bundle();
        args.putSerializable(ARG_ITEM, item);
        f.setArguments(args);
        return f;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_detail, container, false);

        // Retrieve item from arguments
        NewsItem item = (NewsItem) requireArguments().getSerializable(ARG_ITEM);
        if (item == null) return view;

        // ── Bind views ───────────────────────────────────────────────────
        ImageView ivImage = view.findViewById(R.id.iv_detail_image);
        TextView tvCategory = view.findViewById(R.id.tv_detail_category);
        TextView tvTitle = view.findViewById(R.id.tv_detail_title);
        TextView tvSource = view.findViewById(R.id.tv_detail_source);
        TextView tvDesc = view.findViewById(R.id.tv_detail_description);
        Button btnBookmark = view.findViewById(R.id.btn_bookmark);
        Button btnBack = view.findViewById(R.id.btn_back);
        RecyclerView rvRelated = view.findViewById(R.id.rv_related);

        ivImage.setImageResource(item.getImageRes());
        tvCategory.setText(item.getCategory());
        tvTitle.setText(item.getTitle());
        tvSource.setText("Source: " + item.getSource());
        tvDesc.setText(item.getDescription());

        // ── Bookmark button ──────────────────────────────────────────────
        BookmarkManager bm = BookmarkManager.getInstance(requireContext());
        updateBookmarkButton(btnBookmark, bm.isBookmarked(item.getId()));

        btnBookmark.setOnClickListener(v -> {
            bm.toggle(item.getId());
            updateBookmarkButton(btnBookmark, bm.isBookmarked(item.getId()));
        });

        // ── Back button ──────────────────────────────────────────────────
        btnBack.setOnClickListener(v ->
                requireActivity().getSupportFragmentManager().popBackStack());

        // ── Related Stories RecyclerView ─────────────────────────────────
        List<NewsItem> related = NewsDataSource.getRelated(item);
        rvRelated.setLayoutManager(new LinearLayoutManager(getContext()));
        rvRelated.setAdapter(new RelatedAdapter(related, relatedItem ->
                ((MainActivity) requireActivity()).loadFragment(
                        DetailFragment.newInstance(relatedItem))));

        return view;
    }

    private void updateBookmarkButton(Button btn, boolean isBookmarked) {
        btn.setText(isBookmarked ? "★ Bookmarked" : "☆ Bookmark");
    }
}