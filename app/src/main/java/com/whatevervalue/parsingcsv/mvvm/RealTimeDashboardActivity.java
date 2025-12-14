package com.whatevervalue.parsingcsv.mvvm;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.whatevervalue.parsingcsv.R;

public class RealTimeDashboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // Use activity_main as container

        // Replace container with our Fragment
        // Note: activity_main doesn't seem to have a clear FrameLayout container id
        // that is empty,
        // usually it's nav_host_fragment for Navigation.
        // Since we are not using the nav graph for this separate test activity, we can
        // try to add the fragment dynamically
        // OR simply set content view to a new FrameLayout.
        // Let's create a FrameLayout programmatically to host the fragment to be safe

        android.widget.FrameLayout container = new android.widget.FrameLayout(this);
        container.setId(android.view.View.generateViewId());
        setContentView(container);

        if (savedInstanceState == null) {
            String carId = getIntent().getStringExtra("CAR_ID");
            RealTimeDashboardFragment fragment = new RealTimeDashboardFragment();
            Bundle args = new Bundle();
            args.putString("CAR_ID", carId);
            fragment.setArguments(args);

            getSupportFragmentManager().beginTransaction()
                    .replace(container.getId(), fragment)
                    .commitNow();
        }
    }
}
