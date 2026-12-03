package com.example.thirdapp;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.List;


public class MainActivity extends AppCompatActivity {


    private ViewPager2 viewPager;
    private Button previousButton;
    private Button nextButton;
    private ImageView[] iconViews;


    private List<Instrument> instrumentCatalogue;
    private CatalogueAdapter catalogueAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        loadCatalogueData();

        viewPager = findViewById(R.id.viewPagerCatalogue);
        previousButton = findViewById(R.id.previousButton);
        nextButton = findViewById(R.id.nextButton);


        iconViews = new ImageView[4];
        iconViews[0] = findViewById(R.id.iconFlute);
        iconViews[1] = findViewById(R.id.iconGuitar);
        iconViews[2] = findViewById(R.id.iconPiano);
        iconViews[3] = findViewById(R.id.iconViolin);


        catalogueAdapter = new CatalogueAdapter(instrumentCatalogue);
        viewPager.setAdapter(catalogueAdapter);


        highlightIcon(viewPager.getCurrentItem());


        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                highlightIcon(position);
            }
        });


        previousButton.setOnClickListener(v -> {
            int current = viewPager.getCurrentItem();

            int newPosition = (current == 0) ? instrumentCatalogue.size() - 1 : current - 1;
            viewPager.setCurrentItem(newPosition, true);
        });

        nextButton.setOnClickListener(v -> {
            int current = viewPager.getCurrentItem();

            int newPosition = (current == instrumentCatalogue.size() - 1) ? 0 : current + 1;
            viewPager.setCurrentItem(newPosition, true);
        });


        for (int i = 0; i < iconViews.length; i++) {
            final int index = i;
            iconViews[i].setOnClickListener(v -> {
                viewPager.setCurrentItem(index, true);

            });
        }
    }


    private void loadCatalogueData() {
        instrumentCatalogue = new ArrayList<>();


        instrumentCatalogue.add(new Instrument(
                "Iconic Instruments: The Golden Flute",
                "This flute, often considered the most historically significant instrument, was found in a royal tomb, demonstrating advanced ancient metalwork and musical importance in early cultures.",
                R.drawable.flute
        ));


        instrumentCatalogue.add(new Instrument(
                "Iconic Instruments: Blackie Stratocaster",
                "A famous assembly of three different guitars, this instrument defined the sound of rock and blues for decades. Its look is instantly recognizable and highly influential.",
                R.drawable.guitar
        ));


        instrumentCatalogue.add(new Instrument(
                "Iconic Instruments: Steinway Concert Grand",
                "The benchmark for concert pianos worldwide. Known for its rich, complex tone and powerful projection, it is the preferred instrument of classical and jazz virtuosos.",
                R.drawable.piano
        ));


        instrumentCatalogue.add(new Instrument(
                "Iconic Instruments: The Stradivarius",
                "Crafted by the master luthier Antonio Stradivari, these violins are prized for their unparalleled acoustic quality and are considered masterpieces of instrument making.",
                R.drawable.violin
        ));
    }


    private void highlightIcon(int selectedIndex) {
        for (int i = 0; i < iconViews.length; i++) {
            iconViews[i].setAlpha(0.6f);
            if (i == selectedIndex) {
                iconViews[i].setAlpha(1.0f);
            }
        }
    }
}