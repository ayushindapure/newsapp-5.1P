package com.example.mediaandcontent;

import java.io.Serializable;

public class NewsItem implements Serializable {

    private int id;
    private String title;
    private String description;
    private String category;   // e.g. "Football", "Basketball", "Cricket"
    private String source;     // e.g. "9News", "7News"
    private int imageRes;      // drawable resource id
    private boolean isFeatured; // true → horizontal top carousel

    public NewsItem(int id, String title, String description,
                    String category, String source, int imageRes, boolean isFeatured) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.category = category;
        this.source = source;
        this.imageRes = imageRes;
        this.isFeatured = isFeatured;
    }

    public int getId()           { return id; }
    public String getTitle()     { return title; }
    public String getDescription(){ return description; }
    public String getCategory()  { return category; }
    public String getSource()    { return source; }
    public int getImageRes()     { return imageRes; }
    public boolean isFeatured()  { return isFeatured; }
}