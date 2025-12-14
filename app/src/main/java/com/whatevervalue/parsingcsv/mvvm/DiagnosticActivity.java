package com.whatevervalue.parsingcsv.mvvm;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import com.whatevervalue.parsingcsv.R;

import java.util.ArrayList;
import java.util.List;

public class DiagnosticActivity extends AppCompatActivity {

    private DiagnosticViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Using activity_main layout temporarily to avoid creating new xml resource
        // (constraint)
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Diagnostic Tool");
        }

        // We will repurpose the view programmatically to show a simple list or just
        // text for now as we didn't create a specific layout xml
        // Ideally we would inflate a new layout, but to respect "no new resources/file
        // bloat" if strict,
        // I'll create a simple UI or assume a basic layout exists.
        // However, standard practice is to have a layout. I will assume activity_main
        // is fine or create a programmatic view if needed.
        // Let's use a programmatic UI for safety to guarantee it works without new XMLs
        // if not required,
        // OR simply re-use activity_main and repurpose the TextViews.

        // Let's create a linear layout programmatically to be safe and clean.
        android.widget.LinearLayout layout = new android.widget.LinearLayout(this);
        layout.setOrientation(android.widget.LinearLayout.VERTICAL);
        layout.setPadding(32, 32, 32, 32);

        TextView header = new TextView(this);
        header.setText("Car Health Report");
        header.setTextSize(24f);
        layout.addView(header);

        final TextView statusView = new TextView(this);
        statusView.setTextSize(18f);
        statusView.setPadding(0, 16, 0, 16);
        layout.addView(statusView);

        TextView liveHeader = new TextView(this);
        liveHeader.setText("Live Data Stream (Updates 1s):");
        liveHeader.setTextSize(16f);
        liveHeader.setPadding(0, 16, 0, 8);
        layout.addView(liveHeader);

        final TextView liveDataView = new TextView(this);
        liveDataView.setTextSize(14f);
        liveDataView.setText("Waiting for data...");
        layout.addView(liveDataView);

        TextView codesHeader = new TextView(this);
        codesHeader.setText("Active DTC Codes:");
        codesHeader.setTextSize(16f);
        codesHeader.setPadding(0, 16, 0, 8);
        layout.addView(codesHeader);

        final ListView codesList = new ListView(this);
        layout.addView(codesList);

        setContentView(layout);

        viewModel = new ViewModelProvider(this).get(DiagnosticViewModel.class);

        // Observer for codes
        viewModel.getActiveCodes().observe(this, new Observer<List<DiagnosticCode>>() {
            @Override
            public void onChanged(List<DiagnosticCode> diagnosticCodes) {
                ArrayList<String> displayList = new ArrayList<>();
                for (DiagnosticCode code : diagnosticCodes) {
                    displayList.add(code.toString());
                }
                ArrayAdapter<String> adapter = new ArrayAdapter<>(DiagnosticActivity.this,
                        android.R.layout.simple_list_item_1, displayList);
                codesList.setAdapter(adapter);

                if (diagnosticCodes.isEmpty()) {
                    Toast.makeText(DiagnosticActivity.this, "No Error Codes Found", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Observer for status
        viewModel.getMaintenanceStatus().observe(this, new Observer<String>() {
            @Override
            public void onChanged(String s) {
                statusView.setText("Status: " + s);
            }
        });

        // Observer for live data
        viewModel.getCsvLiveData().observe(this, new Observer<com.whatevervalue.parsingcsv.LiveData>() {
            @Override
            public void onChanged(com.whatevervalue.parsingcsv.LiveData data) {
                if (data == null)
                    return;
                String info = String.format("RPM: %d\nSpeed: %d km/h\nTemp: %d C\nMAF: %s",
                        data.getEngine_rpm(), data.getSpeed(), data.getEngine_coolant_temp(), data.getMaf());
                liveDataView.setText(info);
            }
        });

        // Run diagnostic for selected car (or default to car1)
        String carId = getIntent().getStringExtra("CAR_ID");
        if (carId == null || carId.isEmpty()) {
            carId = "car1";
        }
        viewModel.checkCarHealth(carId);
    }
}
