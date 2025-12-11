package com.unimus.apitodoavril;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    EditText inputTodo;
    Button btnAdd;
    RecyclerView rvTodo;
    com.unimus.apitodoavril.TodoAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputTodo = findViewById(R.id.inputTodo);
        btnAdd = findViewById(R.id.btnAdd);
        rvTodo = findViewById(R.id.rvTodo);
        rvTodo.setLayoutManager(new LinearLayoutManager(this));

        loadTodo();
        btnAdd.setOnClickListener(v->addTodo());

    }

    private void addTodo() {
        String title = inputTodo.getText().toString();
        com.unimus.apitodoavril.ApiClient.getService().addTodo(title).enqueue(new Callback<com.unimus.apitodoavril.BasicResponse>() {
            @Override
            public void onResponse(Call<com.unimus.apitodoavril.BasicResponse> call, Response<com.unimus.apitodoavril.BasicResponse> response) {
                inputTodo.setText("");
                loadTodo();
            }

            @Override
            public void onFailure(Call<com.unimus.apitodoavril.BasicResponse> call, Throwable t) {

            }
        });
    }

    private void loadTodo() {
        com.unimus.apitodoavril.ApiClient.getService().getTodo().enqueue(new Callback<com.unimus.apitodoavril.TodoResponse>() {
            @Override
            public void onResponse(Call<com.unimus.apitodoavril.TodoResponse> call, Response<com.unimus.apitodoavril.TodoResponse> r) {
                if (r.body().status){
                    adapter = new com.unimus.apitodoavril.TodoAdapter(r.body().getData());
                    rvTodo.setAdapter(adapter);

                }
            }

            @Override
            public void onFailure(Call<com.unimus.apitodoavril.TodoResponse> call, Throwable t) {

            }
        });
    }


}
