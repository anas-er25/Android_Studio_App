package com.learn.multimidea;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;

public class AnimauxListActivity extends AppCompatActivity {

    private ImageView imgLion, imgMouton, imgCheval, imgVache, imgChien, imgChat, btnRetourAnimauxList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_animaux_list);

        // Images des animaux
        imgChat = findViewById(R.id.imgChat);
        imgChien = findViewById(R.id.imgChien);
        imgVache = findViewById(R.id.imgVache);
        imgCheval = findViewById(R.id.imgCheval);
        imgMouton = findViewById(R.id.imgMouton);
        imgLion = findViewById(R.id.imgLion);
        btnRetourAnimauxList = findViewById(R.id.btnRetourAnimauxList);


        // Listener pour le chat
        imgChat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ouvrirDetailAnimal("Chat",
                        "Le chat est un petit félin domestique. Il est connu pour son indépendance, sa grâce et son agilité. Les chats dorment environ 16 heures par jour.",
                        R.drawable.chat,
                        R.raw.chat);
            }
        });

        // Listener pour le chien
        imgChien.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ouvrirDetailAnimal("Chien",
                        "Le chien est le meilleur ami de l'homme. Loyal et affectueux, il existe en de nombreuses races. Les chiens sont très intelligents et peuvent être dressés.",
                        R.drawable.chien,
                        R.raw.chien);
            }
        });

        // Listener pour la vache
        imgVache.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ouvrirDetailAnimal("Vache",
                        "La vache est un mammifère domestique élevé pour son lait et sa viande. Elle est herbivore et peut peser jusqu'à 700 kg. Les vaches vivent en troupeaux.",
                        R.drawable.vache,
                        R.raw.vache);
            }
        });

        // Listener pour le cheval
        imgCheval.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ouvrirDetailAnimal("Cheval",
                        "Le cheval est un grand mammifère utilisé pour le transport et le sport. Élégant et puissant, il peut courir jusqu'à 70 km/h. Les chevaux sont très sociaux.",
                        R.drawable.cheval,
                        R.raw.cheval);
            }
        });

        // Listener pour le mouton
        imgMouton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ouvrirDetailAnimal("Mouton",
                        "Le mouton est un mammifère domestique élevé pour sa laine et sa viande. Il vit en groupe et est très docile. Sa laine pousse continuellement.",
                        R.drawable.mouton,
                        R.raw.mouton);
            }
        });

        // Listener pour le lion
        imgLion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ouvrirDetailAnimal("Lion",
                        "Le lion est le roi des animaux. C'est un grand félin qui vit en groupe appelé troupe. Les mâles ont une magnifique crinière. Ils peuvent rugir très fort.",
                        R.drawable.lion,
                        R.raw.lion);
            }
        });

        btnRetourAnimauxList.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(AnimauxListActivity.this, MainActivity.class);
                startActivity(intent);
            }
        });
    }

    private void ouvrirDetailAnimal(String nom, String description, int imageId, int audioId) {
        Intent intent = new Intent(AnimauxListActivity.this, DetailAnimalActivity.class);
        intent.putExtra("nom", nom);
        intent.putExtra("description", description);
        intent.putExtra("imageId", imageId);
        intent.putExtra("audioId", audioId);
        startActivity(intent);
    }
}