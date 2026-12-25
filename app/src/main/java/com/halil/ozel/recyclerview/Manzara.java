package com.halil.ozel.recyclerview;

import java.util.ArrayList;
import java.util.List;

/** One landscape ("manzara" in Turkish) in the list. */
public record Manzara(int imageId, String title, String description) {

    /** Builds the sample list from the images in the drawable folder. */
    public static List<Manzara> getData() {
        int[] images = {
                R.drawable.manzara1, R.drawable.manzara2, R.drawable.manzara3, R.drawable.manzara4,
                R.drawable.manzara5, R.drawable.manzara6, R.drawable.manzara7, R.drawable.manzara8,
                R.drawable.manzara9, R.drawable.manzara10,
        };

        List<Manzara> data = new ArrayList<>();
        for (int i = 0; i < images.length; i++) {
            data.add(new Manzara(images[i], "Landscape " + (i + 1), "Description " + (i + 1)));
        }
        return data;
    }
}
