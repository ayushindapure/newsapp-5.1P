package com.example.mediaandcontent;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class BookmarksFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_bookmarks, container, false);

        RecyclerView rvBookmarks = view.findViewById(R.id.rv_bookmarks);
        TextView tvEmpty = view.findViewById(R.id.tv_empty);

        List<NewsItem> bookmarks = BookmarkManager
                .getInstance(requireContext())
                .getBookmarkedItems();

        if (bookmarks.isEmpty()) {
            tvEmpty.setVisibility(View.VISIBLE);
            rvBookmarks.setVisibility(View.GONE);
        } else {
            tvEmpty.setVisibility(View.GONE);
            rvBookmarks.setVisibility(View.VISIBLE);
            rvBookmarks.setLayoutManager(new LinearLayoutManager(getContext()));
            rvBookmarks.setAdapter(new NewsAdapter(bookmarks, item ->
                    ((MainActivity) requireActivity()).loadFragment(
                            DetailFragment.newInstance(item))));
        }

        return view;
    }
}