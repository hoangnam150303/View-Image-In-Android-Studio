package com.example.viewimages;

import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // use images from drawable
    int[] images = {
            R.drawable.view1,
            R.drawable.view2,
            R.drawable.view3,
            R.drawable.view4,
            R.drawable.view5
    };

    ImageView mainImage;
    LinearLayout thumbContainer;
    int currentIndex = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        mainImage = findViewById(R.id.mainImage);
        thumbContainer = findViewById(R.id.thumbContainer);
        ImageButton btnPrev = findViewById(R.id.btnPrev);
        ImageButton btnNext = findViewById(R.id.btnNext);

        // first image
        mainImage.setImageResource(images[currentIndex]);

        // create thumbnail for each image
        for (int i = 0; i < images.length; i++) {
            ImageView thumb = new ImageView(this);
            thumb.setImageResource(images[i]);
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(120, 80);
            params.setMargins(8, 0, 8, 0);
            thumb.setLayoutParams(params);
            thumb.setScaleType(ImageView.ScaleType.CENTER_CROP);
            thumb.setBackgroundResource(R.drawable.bg_border_white);

            final int index = i;
            thumb.setOnClickListener(v -> {
                currentIndex = index;
                mainImage.setImageResource(images[currentIndex]);
            });
            thumbContainer.addView(thumb);
        }

        // change image button
        btnPrev.setOnClickListener(v -> {
            currentIndex = (currentIndex - 1 + images.length) % images.length;
            mainImage.setImageResource(images[currentIndex]);
        });

        btnNext.setOnClickListener(v -> {
            currentIndex = (currentIndex + 1) % images.length;
            mainImage.setImageResource(images[currentIndex]);
        });
    }
}
