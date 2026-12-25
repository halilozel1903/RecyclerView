package com.halil.ozel.recyclerview;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MyAdapter extends RecyclerView.Adapter<MyAdapter.MyViewHolder> {

    /** A row that fills the width of the list. */
    public static final int ROW = 0;
    /** A tile with the image on top. The grid decides its width. */
    public static final int TILE = 1;
    /** A tile for lists that scroll sideways, where nothing else limits the width. */
    public static final int FIXED_WIDTH_TILE = 2;

    private final List<Manzara> data;
    private final LayoutInflater inflater;
    private int itemStyle = ROW;

    public MyAdapter(Context context, List<Manzara> data) {
        this.inflater = LayoutInflater.from(context);
        this.data = data;
    }

    @SuppressLint("NotifyDataSetChanged") // Every item gets another view, so all of them change.
    public void setItemStyle(int itemStyle) {
        this.itemStyle = itemStyle;
        notifyDataSetChanged();
    }

    // Items are only recycled for items with the same view type.
    @Override
    public int getItemViewType(int position) {
        return itemStyle;
    }

    // Creates the view of a row. RecyclerView calls this only until it has enough rows to recycle.
    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = inflater.inflate(viewType == ROW ? R.layout.list_item : R.layout.tile_item, parent, false);
        if (viewType == FIXED_WIDTH_TILE) {
            view.getLayoutParams().width = parent.getResources().getDimensionPixelSize(R.dimen.tile_width);
        }
        return new MyViewHolder(view);
    }

    // Fills a new or recycled row with the data at this position.
    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        holder.bind(data.get(position));
    }

    @Override
    public int getItemCount() {
        return data.size();
    }

    class MyViewHolder extends RecyclerView.ViewHolder {

        private final TextView title;
        private final TextView description;
        private final ImageView image;

        MyViewHolder(@NonNull View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.manzara_baslik);
            description = itemView.findViewById(R.id.manzara_aciklama);
            image = itemView.findViewById(R.id.manzara_resim);

            itemView.findViewById(R.id.manzara_ekle).setOnClickListener(view -> copyItem());
            itemView.findViewById(R.id.manzara_sil).setOnClickListener(view -> deleteItem());
        }

        void bind(Manzara landscape) {
            title.setText(landscape.title());
            description.setText(landscape.description());
            image.setImageResource(landscape.imageId());
        }

        // Ask for the position when the user taps. A position that was saved in onBindViewHolder
        // is wrong as soon as another row is added or removed.
        private void copyItem() {
            int position = getBindingAdapterPosition();
            if (position != RecyclerView.NO_POSITION) {
                data.add(position + 1, data.get(position));
                notifyItemInserted(position + 1);
            }
        }

        // The position is NO_POSITION while the row is being removed, for example on a double tap.
        private void deleteItem() {
            int position = getBindingAdapterPosition();
            if (position != RecyclerView.NO_POSITION) {
                data.remove(position);
                notifyItemRemoved(position);
            }
        }
    }
}
