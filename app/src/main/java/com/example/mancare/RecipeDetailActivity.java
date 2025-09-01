package com.example.mancare;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class RecipeDetailActivity extends AppCompatActivity {
    private ImageView imageView;
    private TextView recipeNameTextView;
    private TextView recipeDescriptionTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Wonderful Flavours"); // Setăm titlul aplicației
        setContentView(R.layout.activity_recipe_detail);

        imageView = findViewById(R.id.detailRecipeImage);
        recipeNameTextView = findViewById(R.id.detailRecipeName);
        recipeDescriptionTextView = findViewById(R.id.detailRecipeDescription);

        // Preia datele din intent
        String recipeName = getIntent().getStringExtra("recipe_name");
        int recipeImage = getIntent().getIntExtra("recipe_image", -1);
        String recipeDetails = getIntent().getStringExtra("recipe_details");

        recipeNameTextView.setText(recipeName);
        imageView.setImageResource(recipeImage);
        recipeDescriptionTextView.setText(recipeDetails);
    }
}