package com.whatevervalue.parsingcsv.ui.home;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;

import com.whatevervalue.parsingcsv.R;

public class HomeFragment extends Fragment implements
        AdapterView.OnItemSelectedListener {

    public static String userInput;

    private HomeViewModel homeViewModel;

    public View onCreateView(@NonNull LayoutInflater inflater,
            ViewGroup container, Bundle savedInstanceState) {
        homeViewModel = ViewModelProviders.of(this).get(HomeViewModel.class);
        View root = inflater.inflate(R.layout.fragment_home, container, false);
        /*
         * final TextView textView = root.findViewById(R.id.text_home);
         * homeViewModel.getText().observe(getViewLifecycleOwner(), new
         * Observer<String>() {
         * 
         * @Override
         * public void onChanged(@Nullable String s) {
         * textView.setText(s);
         * }
         * });
         */

        Spinner spinner = (Spinner) root.findViewById(R.id.spinnerID);
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(getActivity(), R.array.carsID,
                android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);
        spinner.setOnItemSelectedListener(this);

        android.widget.Button btnScanning = root.findViewById(R.id.btnScanning);
        btnScanning.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (userInput != null && !userInput.isEmpty()) {
                    android.content.Intent intent = new android.content.Intent(getActivity(),
                            com.whatevervalue.parsingcsv.mvvm.RealTimeDashboardActivity.class);
                    intent.putExtra("CAR_ID", userInput);
                    startActivity(intent);
                } else {
                    Toast.makeText(getActivity(), "Please select a car", Toast.LENGTH_SHORT).show();
                }
            }
        });

        android.widget.ImageView imgEngine = root.findViewById(R.id.imageView16);
        imgEngine.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String carId = userInput != null && !userInput.isEmpty() ? userInput : "carID1";
                android.content.Intent intent = new android.content.Intent(getActivity(),
                        com.whatevervalue.parsingcsv.mvvm.DiagnosticActivity.class);
                intent.putExtra("CAR_ID", carId);
                startActivity(intent);
            }
        });

        return root;
    }

    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
        String text = parent.getItemAtPosition(position).toString();
        Toast.makeText(parent.getContext(), text, Toast.LENGTH_SHORT).show();

        // Log.d("MyActivity", "FUNCTIONEAZA" + text);
        userInput = text;

    }

    @Override
    public void onNothingSelected(AdapterView<?> parent) {

    }
}
