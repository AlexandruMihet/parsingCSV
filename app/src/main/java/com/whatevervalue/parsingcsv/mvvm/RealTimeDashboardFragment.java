package com.whatevervalue.parsingcsv.mvvm;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import com.whatevervalue.parsingcsv.LiveData;
import com.whatevervalue.parsingcsv.R;
import com.whatevervalue.parsingcsv.ui.home.HomeFragment;

public class RealTimeDashboardFragment extends Fragment {

    private DiagnosticViewModel diagnosticViewModel;

    public View onCreateView(@NonNull LayoutInflater inflater,
            ViewGroup container, Bundle savedInstanceState) {
        // Reuse existing layout
        View root = inflater.inflate(R.layout.fragment_car_live_data, container, false);

        diagnosticViewModel = new ViewModelProvider(this).get(DiagnosticViewModel.class);

        // UI References (same IDs as in existing layout)
        final TextView id = (TextView) root.findViewById(R.id.txtID);
        final TextView barometric_pressure = (TextView) root.findViewById(R.id.txtBarometric);
        final TextView engine_coolant = (TextView) root.findViewById(R.id.txtEngineCoolant);
        final TextView fuel_level = (TextView) root.findViewById(R.id.txtFuelLevel);
        final TextView engine_load = (TextView) root.findViewById(R.id.txtEngineLoad);
        final TextView ambient_air_temp = (TextView) root.findViewById(R.id.txtAmbientAirTemp);
        final TextView engine_rpm = (TextView) root.findViewById(R.id.txtEngineRpm);
        final TextView intake_manifold_pressure = (TextView) root.findViewById(R.id.txtIntakeManifold);
        final TextView maf = (TextView) root.findViewById(R.id.txtMaf);
        final TextView air_intake_temp = (TextView) root.findViewById(R.id.txtAirIntakeTemp);
        final TextView fuel_pressure = (TextView) root.findViewById(R.id.txtFuelPressure);
        final TextView speed = (TextView) root.findViewById(R.id.txtSpeed);
        final TextView engine_runtime = (TextView) root.findViewById(R.id.txtEngineRuntime);
        final TextView throttle_pos = (TextView) root.findViewById(R.id.txtThrottle);
        final TextView dtc_number = (TextView) root.findViewById(R.id.txtDtcNumber);
        final TextView trouble_codes = (TextView) root.findViewById(R.id.txtTroubleCodes);
        final TextView timing_advance = (TextView) root.findViewById(R.id.txtTimingAdvance);
        final TextView equiv_ratio = (TextView) root.findViewById(R.id.txtEquivRatio);
        final TextView minute = (TextView) root.findViewById(R.id.txtMinute);
        final TextView hour = (TextView) root.findViewById(R.id.txtHour);
        final TextView day = (TextView) root.findViewById(R.id.txtDay);
        final TextView month = (TextView) root.findViewById(R.id.txtMonth);
        final TextView year = (TextView) root.findViewById(R.id.txtYear);

        if (id != null)
            id.setText("Sim: car1"); // Or pass from somewhere

        // Observe CSV Live Data
        diagnosticViewModel.getCsvLiveData().observe(getViewLifecycleOwner(), new Observer<LiveData>() {
            @Override
            public void onChanged(LiveData l) {
                if (l == null)
                    return;

                if (barometric_pressure != null)
                    barometric_pressure.setText(String.valueOf(l.getBarometric_pressure()));
                if (engine_coolant != null)
                    engine_coolant.setText(String.valueOf(l.getEngine_coolant_temp()));
                if (fuel_level != null)
                    fuel_level.setText(l.getFuel_level());
                if (engine_load != null)
                    engine_load.setText(l.getEngine_load());
                if (ambient_air_temp != null)
                    ambient_air_temp.setText(l.getAmbient_air_temp());
                if (engine_rpm != null)
                    engine_rpm.setText(String.valueOf(l.getEngine_rpm()));
                if (intake_manifold_pressure != null)
                    intake_manifold_pressure.setText(String.valueOf(l.getIntake_manifold_pressure()));
                if (maf != null)
                    maf.setText(l.getMaf());
                if (air_intake_temp != null)
                    air_intake_temp.setText(String.valueOf(l.getAir_intake_temp()));
                if (fuel_pressure != null)
                    fuel_pressure.setText(l.getFuel_pressure());
                if (speed != null)
                    speed.setText(String.valueOf(l.getSpeed()));
                if (engine_runtime != null)
                    engine_runtime.setText(l.getEngine_runtime());
                if (throttle_pos != null)
                    throttle_pos.setText(l.getThrottle_pos());
                if (dtc_number != null)
                    dtc_number.setText(l.getDtc_number());
                if (trouble_codes != null)
                    trouble_codes.setText(l.getTrouble_codes());
                if (timing_advance != null)
                    timing_advance.setText(l.getTiming_advance());
                if (equiv_ratio != null)
                    equiv_ratio.setText(l.getEquiv_ratio());
                if (minute != null)
                    minute.setText(String.valueOf(l.getMinute()));
                if (hour != null)
                    hour.setText(String.valueOf(l.getHour()));
                if (day != null)
                    day.setText(String.valueOf(l.getDay()));
                if (month != null)
                    month.setText(String.valueOf(l.getMonth()));
                if (year != null)
                    year.setText(String.valueOf(l.getYear()));
            }
        });

        // Back Button Logic
        View btnBack = root.findViewById(R.id.btnBack);
        if (btnBack != null) {
            btnBack.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (getActivity() != null) {
                        getActivity().finish();
                    }
                }
            });
        }

        String carId = "car1"; // Default

        if (getArguments() != null && getArguments().getString("CAR_ID") != null) {
            carId = getArguments().getString("CAR_ID");
        } else if (HomeFragment.userInput != null && !HomeFragment.userInput.isEmpty()) {
            carId = HomeFragment.userInput;
        }

        if (id != null)
            id.setText("Sim: " + carId);
        diagnosticViewModel.checkCarHealth(carId);

        return root;
    }
}
