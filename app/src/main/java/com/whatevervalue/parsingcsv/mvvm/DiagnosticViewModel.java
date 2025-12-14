package com.whatevervalue.parsingcsv.mvvm;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import java.util.Collections;
import java.util.List;

public class DiagnosticViewModel extends AndroidViewModel {

    private DiagnosticRepository repository;
    private MutableLiveData<List<DiagnosticCode>> activeCodes;
    private MutableLiveData<String> maintenanceStatus;

    private MutableLiveData<com.whatevervalue.parsingcsv.LiveData> csvLiveData;
    private android.os.Handler handler;
    private Runnable runnable;
    private boolean isSimulating = false;
    private List<com.whatevervalue.parsingcsv.LiveData> dataList;
    private int currentIndex = 0;

    public DiagnosticViewModel(@NonNull Application application) {
        super(application);
        repository = new DiagnosticRepository();
        activeCodes = new MutableLiveData<>();
        maintenanceStatus = new MutableLiveData<>();
        csvLiveData = new MutableLiveData<>();
        handler = new android.os.Handler(android.os.Looper.getMainLooper());
    }

    public LiveData<List<DiagnosticCode>> getActiveCodes() {
        return activeCodes;
    }

    public LiveData<String> getMaintenanceStatus() {
        return maintenanceStatus;
    }

    public LiveData<com.whatevervalue.parsingcsv.LiveData> getCsvLiveData() {
        return csvLiveData;
    }

    public void checkCarHealth(String carId) {
        List<DiagnosticCode> codes = repository.getDiagnosticCodes(carId);
        String status = repository.getMaintenanceStatus(carId);

        activeCodes.setValue(codes);
        maintenanceStatus.setValue(status);

        startSimulation(carId);
    }

    private void startSimulation(String carId) {
        if (isSimulating)
            return;

        // Load data from CSV
        int resourceId = com.whatevervalue.parsingcsv.R.raw.car1_data; // Default

        try {
            // Helper to find resource by name e.g. "car1_data", "car6_data"
            if (carId != null) {
                // Explicit mapping based on user request
                String simplifiedId = carId.replace(" ", "").toLowerCase();
                String resourceName;

                if (simplifiedId.equals("carid1")) {
                    resourceName = "update_data_car1";
                } else if (simplifiedId.equals("carid2")) {
                    resourceName = "car6_data";
                } else {
                    resourceName = simplifiedId + "_data";
                }

                int resId = getApplication().getResources().getIdentifier(resourceName, "raw",
                        getApplication().getPackageName());
                if (resId != 0) {
                    resourceId = resId;
                }
            }
        } catch (Exception e) {
            // Keep default
        }

        try {
            java.io.InputStream is = getApplication().getResources().openRawResource(resourceId);
            com.whatevervalue.parsingcsv.ReadLiveData rld = new com.whatevervalue.parsingcsv.ReadLiveData(is);
            dataList = rld.readCarLiveData();
        } catch (Exception e) {
            // Data loading failed, ensure list is empty to avoid crash
            dataList = java.util.Collections.emptyList();
            e.printStackTrace();
        }

        if (dataList == null || dataList.isEmpty())
            return;

        isSimulating = true;

        runnable = new Runnable() {
            @Override
            public void run() {
                if (dataList != null && !dataList.isEmpty()) {
                    // Get current item
                    com.whatevervalue.parsingcsv.LiveData current = dataList.get(currentIndex);
                    csvLiveData.setValue(current);

                    // Advance index, loop back if end
                    currentIndex++;
                    if (currentIndex >= dataList.size()) {
                        currentIndex = 0;
                    }
                }

                // Repeat every 1 second
                handler.postDelayed(this, 1000);
            }
        };
        handler.post(runnable);
    }

    @Override
    protected void onCleared() {
        super.onCleared();
        if (handler != null && runnable != null) {
            handler.removeCallbacks(runnable);
        }
    }
}
