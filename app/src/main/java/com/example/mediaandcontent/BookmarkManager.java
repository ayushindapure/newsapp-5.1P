package com.example.mediaandcontent;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Persists bookmarked news item IDs in SharedPreferences.
 * Access via BookmarkManager.getInstance(context).
 */
public class BookmarkManager {

    private static final String PREF_NAME = "bookmarks";
    private static final String KEY_IDS   = "bookmark_ids";

    private static BookmarkManager instance;
    private final SharedPreferences prefs;

    private BookmarkManager(Context context) {
        prefs = context.getApplicationContext()
                .getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public static BookmarkManager getInstance(Context context) {
        if (instance == null) instance = new BookmarkManager(context);
        return instance;
    }

    // ── Read ────────────────────────────────────────────────────────────────

    public boolean isBookmarked(int newsId) {
        return getIds().contains(String.valueOf(newsId));
    }

    public List<NewsItem> getBookmarkedItems() {
        Set<String> ids = getIds();
        List<NewsItem> result = new ArrayList<>();
        for (NewsItem item : NewsDataSource.getAllNews()) {
            if (ids.contains(String.valueOf(item.getId()))) {
                result.add(item);
            }
        }
        return result;
    }

    // ── Write ───────────────────────────────────────────────────────────────

    public void addBookmark(int newsId) {
        Set<String> ids = new HashSet<>(getIds());
        ids.add(String.valueOf(newsId));
        prefs.edit().putStringSet(KEY_IDS, ids).apply();
    }

    public void removeBookmark(int newsId) {
        Set<String> ids = new HashSet<>(getIds());
        ids.remove(String.valueOf(newsId));
        prefs.edit().putStringSet(KEY_IDS, ids).apply();
    }

    public void toggle(int newsId) {
        if (isBookmarked(newsId)) removeBookmark(newsId);
        else addBookmark(newsId);
    }

    // ── Private ─────────────────────────────────────────────────────────────

    private Set<String> getIds() {
        return prefs.getStringSet(KEY_IDS, new HashSet<>());
    }
}