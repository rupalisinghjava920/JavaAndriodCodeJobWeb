package com.example.myapp.network;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.DefaultRetryPolicy;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.example.myapp.MainActivity;
import com.example.myapp.activities.HomeActivity;
import com.example.myapp.activities.LoginActivity;
import com.example.myapp.model.ApiStatus;
import com.example.myapp.model.JobForm;
import com.example.myapp.model.User;
import com.example.myapp.utils.ApiCallback;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

public class ApiClient {

    ApiStatus status = ApiStatus.LOADING;

    public static void register(Context context, User user, ApiCallback callback){

        RequestQueue queue = Volley.newRequestQueue(context);

        //Emulator	10.0.2.2
//        String url = "http://10.22.49.35:8080/api/register";
        String url = "https://synthesis-giggly-favoring.ngrok-free.dev/api/register";

        StringRequest request = new StringRequest(Request.Method.POST, url,
                response -> {
                    if(response.equals("User Registered Successfully")) {
                        callback.onResult(ApiStatus.SUCCESS, response);
                            Intent intent = new Intent(context, LoginActivity.class);
                            context.startActivity(intent);
                    } else {
                        callback.onResult(ApiStatus.ERROR, response);
                    }
                },
                error -> {
                    callback.onResult(ApiStatus.ERROR, error.toString());
                }) {

            @Override
            public byte[] getBody() {
                try {
                    JSONObject json = new JSONObject();
                    json.put("name", user.getName());
                    json.put("email", user.getEmail());
                    json.put("password", user.getPassword());
                    json.put("role", user.getRole());

                    return json.toString().getBytes("utf-8");
                } catch (Exception e) {
                    return null;
                }
            }

            @Override
            public String getBodyContentType() {
                return "application/json";
            }


            @Override
            public Map<String, String> getHeaders() {
                Map<String, String> headers = new HashMap<>();
                headers.put("Content-Type", "application/json");
                headers.put("ngrok-skip-browser-warning", "true");
                return headers;
            }
        };

        queue.add(request);
    }


    //login api
    public static void login(Context context, User user, ApiCallback callback){

        RequestQueue queue = Volley.newRequestQueue(context);

        String url = "https://synthesis-giggly-favoring.ngrok-free.dev/api/login";

        StringRequest request = new StringRequest(Request.Method.POST, url,
                response -> {
//                    if(response.toLowerCase().contains("success")) {
                    if(response != null && !response.isEmpty()) {
                        callback.onResult(ApiStatus.SUCCESS, response);

                            Intent intent = new Intent(context, HomeActivity.class);
                            context.startActivity(intent);
                    }else {
                        callback.onResult(ApiStatus.ERROR, response);
                    }
                },
                error -> {

                    if (error.networkResponse != null) {
                        String errorMsg = new String(error.networkResponse.data);
                        callback.onResult(ApiStatus.ERROR, errorMsg);
                    } else {
                        callback.onResult(ApiStatus.ERROR, error.toString());
                    }
                }) {

            @Override
            public byte[] getBody() {
                try {
                    JSONObject json = new JSONObject();
                    json.put("email", user.getEmail());
                    json.put("password", user.getPassword());
                    json.put("role", user.getRole());

                    return json.toString().getBytes("utf-8");
                } catch (Exception e) {
                    return null;
                }
            }
            @Override
            public String getBodyContentType() {
                return "application/json";
            }

            @Override
            public Map<String, String> getHeaders() {
                Map<String, String> headers = new HashMap<>();
                headers.put("Content-Type", "application/json");
                headers.put("ngrok-skip-browser-warning", "true");
                return headers;
            }
        };

//        /// 👇 YAHI ADD KARNA HAI
//        request.setRetryPolicy(new DefaultRetryPolicy(
//                10000,
//                DefaultRetryPolicy.DEFAULT_MAX_RETRIES,
//                DefaultRetryPolicy.DEFAULT_BACKOFF_MULT
//        ));
        queue.add(request);
    }


    // from code
//    public static void submitForm(Context context, JobForm form, ApiCallback callback){
//
//        RequestQueue queue = Volley.newRequestQueue(context);
//
//        String url = "https://synthesis-giggly-favoring.ngrok-free.dev/api/apply";
//
//        StringRequest request = new StringRequest(Request.Method.POST, url,
//                response -> {
//                    callback.onResult(ApiStatus.SUCCESS, response);
//                },
//                error -> {
//                    if (error.networkResponse != null) {
//                        String errorMsg = new String(error.networkResponse.data);
//                        callback.onResult(ApiStatus.ERROR, errorMsg);
//                    } else {
//                        callback.onResult(ApiStatus.ERROR, error.toString());
//                    }
//                }) {
//
//            @Override
//            public byte[] getBody() {
//                try {
//                    JSONObject json = new JSONObject();
//                    json.put("name", form.getName());
//                    json.put("phone", form.getPhone());
//                    json.put("email", form.getEmail());
//                    json.put("qualification", form.getQualification());
//                    json.put("position", form.getPosition());
//                    json.put("address", form.getAddress());
//                    return json.toString().getBytes("utf-8");
//                } catch (Exception e) {
//                    return null;
//                }
//            }
//
//            @Override
//            public String getBodyContentType() {
//                return "application/json";
//            }
//
//            @Override
//            public Map<String, String> getHeaders() {
//                Map<String, String> headers = new HashMap<>();
//                headers.put("Content-Type", "application/json");
//                headers.put("ngrok-skip-browser-warning", "true");
//                return headers;
//            }
//        };
//
//        queue.add(request);
//    }
//


    public static void submitForm(Context context, JobForm form, Uri fileUri, ApiCallback callback){

        RequestQueue queue = Volley.newRequestQueue(context);

        String url = "https://synthesis-giggly-favoring.ngrok-free.dev/api/apply";

        VolleyMultipartRequest request = new VolleyMultipartRequest(
                Request.Method.POST,
                url,

                response -> {
                    callback.onResult(ApiStatus.SUCCESS, new String(response.data));
                },

                error -> {
                    callback.onResult(ApiStatus.ERROR, error.toString());
                }) {

            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();

                params.put("name", form.getName());
                params.put("phone", form.getPhone());
                params.put("email", form.getEmail());
                params.put("qualification", form.getQualification());
                params.put("position", form.getPosition());
                params.put("address", form.getAddress());

                return params;
            }

            @Override
            protected Map<String, DataPart> getByteData() {

                Map<String, DataPart> params = new HashMap<>();

                try {
                    InputStream inputStream = context.getContentResolver().openInputStream(fileUri);
                    ByteArrayOutputStream buffer = new ByteArrayOutputStream();
                    int nRead;
                    byte[] data = new byte[4096];

                    while ((nRead = inputStream.read(data, 0, data.length)) != -1) {
                        buffer.write(data, 0, nRead);
                    }

                    buffer.flush();

                    byte[] fileData = buffer.toByteArray();

                    params.put("file", new DataPart("resume.pdf", fileData));

                } catch (Exception e) {
                    e.printStackTrace();
                }

                return params;
            }

        };

        queue.add(request);
    }

}