package com.halil.ozel.recyclerview;

import android.graphics.Color;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

import androidx.activity.EdgeToEdge;
import androidx.activity.SystemBarStyle;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private MyAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // Light icons on the dark app bar, dark icons on the light content at the bottom.
        EdgeToEdge.enable(this,
                SystemBarStyle.dark(Color.TRANSPARENT),
                SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT));
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);

        // The adapter supplies the rows, the layout manager places them on the screen.
        adapter = new MyAdapter(this, Manzara.getData());
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.layout_menu, menu);
        return true;
    }

    // Each menu item switches the list to another layout manager.
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();

        RecyclerView.LayoutManager layoutManager;
        int itemStyle = MyAdapter.TILE;
        if (id == R.id.linearViewHorizontal) {
            layoutManager = new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false);
            itemStyle = MyAdapter.FIXED_WIDTH_TILE;
        } else if (id == R.id.linearViewVertical) {
            layoutManager = new LinearLayoutManager(this);
            itemStyle = MyAdapter.ROW;
        } else if (id == R.id.gridView) {
            layoutManager = new GridLayoutManager(this, 2);
        } else if (id == R.id.staggeredViewHorizontal) {
            layoutManager = new StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.HORIZONTAL);
            itemStyle = MyAdapter.FIXED_WIDTH_TILE;
        } else if (id == R.id.staggeredViewVertical) {
            layoutManager = new StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL);
        } else {
            return super.onOptionsItemSelected(item);
        }

        adapter.setItemStyle(itemStyle);
        recyclerView.setLayoutManager(layoutManager);
        return true;
    }
}
