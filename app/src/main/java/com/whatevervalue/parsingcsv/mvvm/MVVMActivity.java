package com.whatevervalue.parsingcsv.mvvm;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;
import android.widget.Toast;

import com.whatevervalue.parsingcsv.Car;
import com.whatevervalue.parsingcsv.R;

import java.util.ArrayList;
import java.util.List;

public class MVVMActivity extends AppCompatActivity {

    private List<Car> listaMasini = new ArrayList<>();
    private CarViewModel carViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toast.makeText(MVVMActivity.this, "MVVM Architecture Active", Toast.LENGTH_LONG).show();

        carViewModel = new ViewModelProvider(this).get(CarViewModel.class);

        carViewModel.getCars().observe(this, new Observer<List<Car>>() {
            @Override
            public void onChanged(List<Car> cars) {
                listaMasini = cars;

                // Debug log
                for (Car c : listaMasini) {
                    Log.d("MVVMActivity", "Loaded car:" + c);
                }

                // Update UI with the first car's info as in the original example
                carInfo("car1");
            }
        });
    }

    // Method to display car info by ID
    private void carInfo(String car) {
        for (Car c : listaMasini) {
            if (c.getCarID().equals(car)) {
                TextView marca = (TextView) findViewById(R.id.txtMarca);
                TextView model = (TextView) findViewById(R.id.txtModel);
                TextView an = (TextView) findViewById(R.id.txtAn);
                TextView motorizare = (TextView) findViewById(R.id.txtMotorizare);

                if (marca != null)
                    marca.setText(c.getMarca());
                if (model != null)
                    model.setText(c.getModel());
                if (an != null) {
                    String a = String.valueOf(c.getAn());
                    an.setText(a);
                }
                if (motorizare != null)
                    motorizare.setText(c.getMotorizare());
            }
        }
    }
}
