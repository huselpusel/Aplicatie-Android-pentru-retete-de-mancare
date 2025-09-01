package com.example.mancare;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

public class RecipeAdapter extends BaseAdapter {

    private Context context;
    private Integer[] images;
    private String[] names;
    private LayoutInflater inflater;

    public RecipeAdapter(Context context, Integer[] images, String[] names) {
        this.context = context;
        this.images = images;
        this.names = names;
        this.inflater = LayoutInflater.from(context);
    }

    @Override
    public int getCount() {
        return names.length;
    }

    @Override
    public Object getItem(int position) {
        return names[position];
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.item_recipe, parent, false);
        }

        ImageView imageView = convertView.findViewById(R.id.recipeImage);
        TextView textView = convertView.findViewById(R.id.recipeName);

        imageView.setImageResource(images[position]);
        textView.setText(names[position]);

        return convertView;
    }
}
