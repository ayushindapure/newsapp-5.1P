package com.example.mediaandcontent;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class HomeFragment extends Fragment {

    private NewsAdapter   newsAdapter;
    private List<NewsItem> allLatestNews; // full unfiltered list

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        List<NewsItem> all = NewsDataSource.getAllNews();

        // Split into featured and latest
        List<NewsItem> featured = new ArrayList<>();
        allLatestNews = new ArrayList<>();
        for (NewsItem item : all) {
            if (item.isFeatured()) featured.add(item);
            else                   allLatestNews.add(item);
        }

        // ── Featured horizontal RecyclerView ─────────────────────────────
        RecyclerView rvFeatured = view.findViewById(R.id.rv_featured);
        rvFeatured.setLayoutManager(
                new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        rvFeatured.setAdapter(new FeaturedAdapter(featured, this::openDetail));

        // ── Latest News vertical RecyclerView (2-column grid) ────────────
        RecyclerView rvNews = view.findViewById(R.id.rv_news);
        rvNews.setLayoutManager(new GridLayoutManager(getContext(), 2));
        newsAdapter = new NewsAdapter(new ArrayList<>(allLatestNews), this::openDetail);
        rvNews.setAdapter(newsAdapter);

        // ── Category Spinner ─────────────────────────────────────────────
        Spinner spinner = view.findViewById(R.id.spinner_category);
        List<String> categories = new ArrayList<>();
        categories.add("All");
        categories.add("Football");
        categories.add("Basketball");
        categories.add("Cricket");
        categories.add("Tennis");
        categories.add("Rugby");
        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(
                requireContext(), android.R.layout.simple_spinner_item, categories);
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(spinnerAdapter);

        // ── Search bar ───────────────────────────────────────────────────
        EditText etSearch = view.findViewById(R.id.et_search);
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {
                applyFilters(etSearch, spinner);
            }
            @Override public void afterTextChanged(Editable s) {}
        });

        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view1, int pos, long id) {
                applyFilters(etSearch, spinner);
            }
            @Override public void onNothingSelected(AdapterView<?> parent) {}
        });

        return view;
    }

    /** Filter allLatestNews by search text AND selected category then refresh adapter. */
    private void applyFilters(EditText etSearch, Spinner spinner) {
        String query    = etSearch.getText().toString().trim().toLowerCase();
        String category = spinner.getSelectedItem().toString();

        List<NewsItem> filtered = new ArrayList<>();
        for (NewsItem item : allLatestNews) {
            boolean matchesQuery    = query.isEmpty()
                    || item.getTitle().toLowerCase().contains(query)
                    || item.getDescription().toLowerCase().contains(query);
            boolean matchesCategory = category.equals("All")
                    || item.getCategory().equals(category);
            if (matchesQuery && matchesCategory) filtered.add(item);
        }
        newsAdapter.updateData(filtered);
    }

    private void openDetail(NewsItem item) {
        DetailFragment detail = DetailFragment.newInstance(item);
        ((MainActivity) requireActivity()).loadFragment(detail);
    }
}