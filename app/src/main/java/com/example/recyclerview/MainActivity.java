package com.example.recyclerview;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity implements SelectListener {

    private RecyclerView recyclerView;
    private CustomAdapter adapter;
    private List<MyModel> modelList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        modelList = new ArrayList<>();
        loadData();

        adapter = new CustomAdapter(modelList, this);
        recyclerView.setAdapter(adapter);
    }

    private void loadData() {
        modelList.add(new MyModel(1, "Smartphone", "Điện thoại thông minh cao cấp", android.R.drawable.ic_menu_camera));
        modelList.add(new MyModel(2, "Laptop", "Máy tính xách tay hiệu suất cao", android.R.drawable.ic_menu_gallery));
        modelList.add(new MyModel(3, "Tablet", "Máy tính bảng đa năng", android.R.drawable.ic_menu_compass));
        modelList.add(new MyModel(4, "Smartwatch", "Đồng hồ thông minh", android.R.drawable.ic_menu_today));
        modelList.add(new MyModel(5, "Headphones", "Tai nghe chống ồn", android.R.drawable.ic_menu_preferences));
        modelList.add(new MyModel(6, "Camera", "Máy ảnh chuyên nghiệp", android.R.drawable.ic_menu_camera));
        modelList.add(new MyModel(7, "Speaker", "Loa bluetooth cao cấp", android.R.drawable.ic_menu_info_details));
        modelList.add(new MyModel(8, "Monitor", "Màn hình gaming", android.R.drawable.ic_menu_view));
    }

    @Override
    public void onItemClicked(MyModel model) {
        Toast.makeText(this, "Clicked: " + model.getTitle(), Toast.LENGTH_SHORT).show();
    }
}