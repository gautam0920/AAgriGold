package com.quintus.labs.grocerystore.util;

import android.content.Context;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.quintus.labs.grocerystore.model.Crop;
import com.quintus.labs.grocerystore.model.Pesticide;
import com.quintus.labs.grocerystore.model.Scheme;

import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Type;
import java.util.List;

public class JsonUtils {
    public static List<Crop> loadCrops(Context context) {
        return loadJsonFromAsset(context, "crops.json", new TypeToken<List<Crop>>(){}.getType());
    }

    public static List<Pesticide> loadPesticides(Context context) {
        return loadJsonFromAsset(context, "pesticides.json", new TypeToken<List<Pesticide>>(){}.getType());
    }

    public static List<Scheme> loadSchemes(Context context) {
        return loadJsonFromAsset(context, "schemes.json", new TypeToken<List<Scheme>>(){}.getType());
    }

    private static <T> List<T> loadJsonFromAsset(Context context, String fileName, Type type) {
        try {
            InputStream is = context.getAssets().open(fileName);
            int size = is.available();
            byte[] buffer = new byte[size];
            is.read(buffer);
            is.close();
            String json = new String(buffer, "UTF-8");
            Gson gson = new Gson();
            return gson.fromJson(json, type);
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}