package com.example.myapp.utils;

import com.example.myapp.model.ApiStatus;

public interface ApiCallback {
    void onResult(ApiStatus status, String message);
}
