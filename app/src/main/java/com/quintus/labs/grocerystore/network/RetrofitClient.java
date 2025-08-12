package com.quintus.labs.grocerystore.network;

import android.content.Context;

import com.quintus.labs.grocerystore.BuildConfig;
import com.quintus.labs.grocerystore.util.localstorage.LocalStorage;

import java.io.IOException;
import java.util.Properties;

import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class RetrofitClient {
    private static Retrofit retrofit = null;
    private static final String BASE_URL = "https://api.openweathermap.org/data/2.5/";

    public static Retrofit getClient(Context context) {
        if (retrofit == null) {
            OkHttpClient.Builder httpClient = new OkHttpClient.Builder();
            httpClient.addInterceptor(new Interceptor() {
                @Override
                public Response intercept(Chain chain) throws IOException {
                    Properties properties = new Properties();
                    properties.load(context.getAssets().open("local.properties"));
                    String apiKey = properties.getProperty("OPEN_WEATHER_API_KEY");

                    Request original = chain.request();
                    Request request = original.newBuilder()
                            .url(original.url().toString())
                            .build();
                    return chain.proceed(request);
                }
            });

            retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .client(httpClient.build())
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }
        return retrofit;
    }

    public static WeatherApiService getWeatherApiService(Context context) {
        return getClient(context).create(WeatherApiService.class);
    }
}