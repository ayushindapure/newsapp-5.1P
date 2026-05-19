package com.example.mediaandcontent;

import java.util.ArrayList;
import java.util.List;

/**
 * Single source of truth for all dummy news data.
 * Images use built-in Android drawables so no assets are needed.
 */
public class NewsDataSource {

    public static List<NewsItem> getAllNews() {
        List<NewsItem> list = new ArrayList<>();

        // ── Featured / Top Stories (isFeatured = true) ──────────────────────
        list.add(new NewsItem(1,
                "World Cup Final: Australia Wins!",
                "Australia defeated England in a thrilling World Cup final at the MCG last night. " +
                        "The match went to a super over after both sides tied on 280 runs. " +
                        "Captain Pat Cummins led from the front with a magnificent century.",
                "Cricket",
                "9News",
                android.R.drawable.ic_menu_gallery,
                true));

        list.add(new NewsItem(2,
                "NBA Finals: Lakers vs Celtics Game 7",
                "The Lakers and Celtics square off in one of the most anticipated Game 7s in NBA history. " +
                        "LeBron James recorded a triple-double in Game 6, setting up an explosive decider. " +
                        "Tip-off is scheduled for 11 AM AEST on Sunday.",
                "Basketball",
                "ESPN",
                android.R.drawable.ic_menu_gallery,
                true));

        list.add(new NewsItem(3,
                "Champions League: Real Madrid Edge Past Man City",
                "Real Madrid's late comeback stuns Manchester City at the Bernabéu. " +
                        "Vinicius Jr scored a brace in the final ten minutes to seal a 3-2 victory. " +
                        "Madrid will face Bayern Munich in the semi-finals.",
                "Football",
                "7News",
                android.R.drawable.ic_menu_gallery,
                true));

        // ── Latest News (isFeatured = false) ────────────────────────────────
        list.add(new NewsItem(4,
                "A-League: Melbourne City Clinch Premiership",
                "Melbourne City clinched the A-League premiership with a dominant 3-0 win over Sydney FC. " +
                        "Midfielder Marco Tilio was the star of the show with two goals and an assist. " +
                        "City now prepare for the Finals Series starting next weekend.",
                "Football",
                "ABC News",
                android.R.drawable.ic_menu_gallery,
                false));

        list.add(new NewsItem(5,
                "Tennis: Djokovic Eyes Australian Open Record",
                "Novak Djokovic is aiming for an unprecedented 11th Australian Open title this summer. " +
                        "The Serbian star has been in imperious form on the practice courts at Melbourne Park. " +
                        "He faces qualifier Alex Bolt in the first round.",
                "Tennis",
                "The Age",
                android.R.drawable.ic_menu_gallery,
                false));

        list.add(new NewsItem(6,
                "Rugby: Wallabies Name Squad for Bledisloe Cup",
                "Coach Joe Schmidt has named a 33-man squad for the Bledisloe Cup series against New Zealand. " +
                        "Young gun Max Jorgensen earns his first call-up after an outstanding Super Rugby season. " +
                        "The first Test is scheduled for Eden Park on August 17.",
                "Rugby",
                "9News",
                android.R.drawable.ic_menu_gallery,
                false));

        list.add(new NewsItem(7,
                "Basketball: Boomers Defeat USA in Olympic Warm-Up",
                "The Australian Boomers recorded a historic back-to-back win over the USA in Paris. " +
                        "Josh Giddey top-scored with 28 points and 10 rebounds in the 94-88 victory. " +
                        "The result boosts Australia's confidence heading into the Olympic tournament.",
                "Basketball",
                "ABC News",
                android.R.drawable.ic_menu_gallery,
                false));

        list.add(new NewsItem(8,
                "Cricket: BBL Draft Sees Big Moves",
                "The Big Bash League draft delivered several surprise selections this year. " +
                        "The Melbourne Stars secured New Zealand speedster Trent Boult as their marquee signing. " +
                        "The league commences on December 17 at the MCG.",
                "Cricket",
                "7News",
                android.R.drawable.ic_menu_gallery,
                false));

        list.add(new NewsItem(9,
                "Football: Socceroos Advance to Asian Cup Final",
                "Australia's Socceroos defeated South Korea 2-1 in a dramatic Asian Cup semi-final. " +
                        "Mitchell Duke's header in extra time sent the green-and-gold into the final. " +
                        "They will face Japan for the title in Doha on Saturday.",
                "Football",
                "The Age",
                android.R.drawable.ic_menu_gallery,
                false));

        list.add(new NewsItem(10,
                "Tennis: Australian Open Wildcard Announced",
                "Tennis Australia has awarded a wildcard to 18-year-old local hope Emerson Jones. " +
                        "Jones, ranked 210 in the world, impressed selectors at the December tune-up event. " +
                        "She will make her Grand Slam debut on Rod Laver Arena.",
                "Tennis",
                "ESPN",
                android.R.drawable.ic_menu_gallery,
                false));

        return list;
    }

    /** Returns items related to the given item (same category, excluding itself). */
    public static List<NewsItem> getRelated(NewsItem item) {
        List<NewsItem> related = new ArrayList<>();
        for (NewsItem n : getAllNews()) {
            if (n.getCategory().equals(item.getCategory()) && n.getId() != item.getId()) {
                related.add(n);
            }
        }
        return related;
    }
}