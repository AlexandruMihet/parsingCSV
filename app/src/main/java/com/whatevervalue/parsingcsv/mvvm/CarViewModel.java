package com.whatevervalue.parsingcsv.mvvm;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.whatevervalue.parsingcsv.Car;

import java.util.List;

public class CarViewModel extends AndroidViewModel {

    private MutableLiveData<List<Car>> cars;
    private CarRepository repository;

    public CarViewModel(@NonNull Application application) {
        super(application);
        repository = new CarRepository();
        cars = new MutableLiveData<>();
        loadCars();
    }

    public LiveData<List<Car>> getCars() {
        return cars;
    }

    private void loadCars() {
        List<Car> data = repository.getCars(getApplication());
        cars.setValue(data);
    }
}
