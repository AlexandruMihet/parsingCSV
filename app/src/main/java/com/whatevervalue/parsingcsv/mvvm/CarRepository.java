package com.whatevervalue.parsingcsv.mvvm;

import android.content.Context;
import com.whatevervalue.parsingcsv.Car;
import com.whatevervalue.parsingcsv.R;
import com.whatevervalue.parsingcsv.ReadCars;

import java.io.InputStream;
import java.util.List;

public class CarRepository {

    public List<Car> getCars(Context context) {
        InputStream is = context.getResources().openRawResource(R.raw.cars_info);
        ReadCars rc = new ReadCars(is);
        return rc.readCarInfo();
    }
}
