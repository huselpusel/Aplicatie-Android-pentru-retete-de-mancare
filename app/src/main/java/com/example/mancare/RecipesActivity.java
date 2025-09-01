package com.example.mancare;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class RecipesActivity extends AppCompatActivity {
    private GridView gridView;
    private Integer[] recipeImages = {
            R.drawable.recipe1,
            R.drawable.recipe2,
            R.drawable.recipe3,
            R.drawable.recipe4
    };
    private String[] recipeNames = {
            "Paste cu carne tocată",
            "Steak de vită",
            "Ramen",
            "Salată cu crutoane"
    };

    private String[] recipeDetails = {
            "Ingrediente:\n" +
                    "\n" +
                    "1 punga paste fusilli\n" +
                    "250 g carne tocată\n" +
                    "1 lingură ulei\n" +
                    "250 ml suc de roșii\n" +
                    "1 lingură cașcaval\n" +
                    "Sare\n" +
                    "Mod de preparare:\n" +
                    "\n" +
                    "Într-o tigaie cu ulei, călește carnea tocată până se rumenește, aproximativ 15 minute.\n" +
                    "Fierbe pastele în apă cu sare 10 minute, scurge-le bine.\n" +
                    "Amestecă pastele cu carnea, adaugă sucul de roșii și amestecă.\n" +
                    "Pune cașcavalul și lasă la cuptor 30 de minute.",

            "Ingrediente:\n" +
                    "\n" +
                    "2 fripturi de vită (200 g fiecare)\n" +
                    "1 lingură ulei\n" +
                    "Sare și piper\n" +
                    "1 cățel usturoi\n" +
                    "1 ramură rozmarin\n" +
                    "100 g unt\n" +
                    "200 g legume (ex: morcovi, cartofi)\n" +
                    "Mod de preparare:\n" +
                    "\n" +
                    "Încinge uleiul și prăjește fripturile 3-4 minute pe fiecare parte.\n" +
                    "Adaugă usturoiul și rozmarinul, apoi pune untul și toarnă-l peste fripturi.\n" +
                    "Fierbe legumele pentru garnitură.\n" +
                    "Servește friptura cu legumele pregătite.",

            "Ingrediente:\n" +
                    "\n" +
                    "1 pachet tăiței ramen\n" +
                    "500 ml supă de pui sau legume\n" +
                    "100 g piept de pui sau porc (feliat)\n" +
                    "1 ou\n" +
                    "1 lingură sos de soia\n" +
                    "Ceapă verde (opțional)\n" +
                    "Mod de preparare:\n" +
                    "\n" +
                    "Fierbe tăițeii conform instrucțiunilor de pe pachet.\n" +
                    "Fierbe supa, adaugă carnea și gătește 10-15 minute.\n" +
                    "Fierbe oul 7-8 minute, apoi taie-l pe jumătate.\n" +
                    "Adaugă tăițeii în supă, amestecă și lasă câteva minute pe foc.\n" +
                    "Servește cu oul fiert și ceapa verde deasupra.",

            "Ingrediente:\n" +
                    "\n" +
                    "Frunze de salată verde (rucola sau mix de salată)\n" +
                    "Crutoane\n" +
                    "Legume (ex: roșii, castraveți, ardei)\n" +
                    "Ulei de măsline\n" +
                    "Sare și piper\n" +
                    "Mod de preparare:\n" +
                    "\n" +
                    "Spală și taie legumele.\n" +
                    "Pune frunzele de salată într-un bol, adaugă legumele și crutoanele.\n" +
                    "Stropește cu ulei de măsline, sare și piper.\n" +
                    "Amestecă bine și servește."
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Wonderful Flavours"); // Setăm titlul aplicației
        setContentView(R.layout.activity_recipes);

        gridView = findViewById(R.id.gridViewRecipes);
        RecipeAdapter adapter = new RecipeAdapter(this, recipeImages, recipeNames);
        gridView.setAdapter(adapter);

        gridView.setOnItemClickListener((parent, view, position, id) -> {
            Intent intent = new Intent(RecipesActivity.this, RecipeDetailActivity.class);
            intent.putExtra("recipe_name", recipeNames[position]);
            intent.putExtra("recipe_image", recipeImages[position]);
            intent.putExtra("recipe_details", recipeDetails[position]);
            startActivity(intent);
        });

        Button quizButton = findViewById(R.id.buttonQuiz);
        quizButton.setOnClickListener(v -> {
            Intent intent = new Intent(RecipesActivity.this, QuizActivity.class);
            startActivity(intent);
        });

        ImageView youtubeImageView = findViewById(R.id.youtubeImageView);
        youtubeImageView.setClipToOutline(true);
        youtubeImageView.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.youtube.com/@wonderfulflavours9370/featured"));
            startActivity(intent);
        });

        TextView youtubeTextView = findViewById(R.id.youtubeTextView);
        youtubeTextView.setText("Mai multe rețete delicioase pe YouTube!");
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.action_logout) {
            Intent intent = new Intent(RecipesActivity.this, MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}