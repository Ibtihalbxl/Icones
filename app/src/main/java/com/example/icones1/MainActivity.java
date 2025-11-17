package com.example.icones1;

import android.content.Intent;
import android.os.Bundle;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.SimpleAdapter;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.HashMap;

public class MainActivity extends AppCompatActivity {
    ListView listviewperso;
    ArrayList<HashMap<String, String>> listItem;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listviewperso = findViewById(R.id.listviewperso);
        listItem = new ArrayList<>();
        HashMap<String, String> map;

        map = new HashMap<>();
        map.put("titre", "Word");
        map.put("description", "Éditeur de texte");
        map.put("img", String.valueOf(R.drawable.word));
        listItem.add(map);

        map = new HashMap<>();
        map.put("titre", "Excel");
        map.put("description", "Tableaur et calcul");
        map.put("img", String.valueOf(R.drawable.excel));
        listItem.add(map);

        map = new HashMap<>();
        map.put("titre", "PowerPoint");
        map.put("description", "un logiciel de présentation");
        map.put("img", String.valueOf(R.drawable.powerpoint));
        listItem.add(map);

        map = new HashMap<>();
        map.put("titre", "Outlook");
        map.put("description", "courrier");
        map.put("img", String.valueOf(R.drawable.outlook));
        listItem.add(map);

        SimpleAdapter mSchedule = new SimpleAdapter(
                this.getBaseContext(), listItem, R.layout.affichageitem,
                new String[]{"img","titre","description"},
                new int[]{R.id.img,R.id.titre,R.id.description});

        listviewperso.setAdapter(mSchedule);

        listviewperso.setOnItemClickListener((parent, view, position, id) -> {
            HashMap<String, String> mapItem = (HashMap<String, String>) listviewperso.getItemAtPosition(position);
            String appName = mapItem.get("titre");
            String description = mapItem.get("description");

            Intent intent = new Intent(MainActivity.this, AffichageQuestionActivity.class);
            intent.putExtra("appName", appName);
            intent.putExtra("description", description);
            startActivity(intent);
        });
    }
}
