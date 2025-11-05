package com.learn.multimidea;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class DetailAnimalActivity extends AppCompatActivity {

    private MediaPlayer mediaPlayer;
    private ImageView btnRetourDetail, imgAnimal, btnSon;
    private TextView txtNom, txtDescription;
    private String nom, description;
    private int audioId, imageId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_animal);

        // Récupérer les données de l'intent
        nom = getIntent().getStringExtra("nom");
        description = getIntent().getStringExtra("description");
        imageId = getIntent().getIntExtra("imageId", 0);
        audioId = getIntent().getIntExtra("audioId", 0);
        btnRetourDetail = findViewById(R.id.btnRetourDetail);
        // Mettre à jour les vues
        txtNom = findViewById(R.id.txtNomAnimal);
        txtDescription = findViewById(R.id.txtDescriptionAnimal);
        imgAnimal = findViewById(R.id.imgAnimalDetail);
        btnSon = findViewById(R.id.btnEcouterCri);

        txtNom.setText(nom);
        txtDescription.setText(description);
        imgAnimal.setImageResource(imageId);


        // Jouer le son au clic sur le bouton
        btnSon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                jouerSon();
            }
        });

        btnRetourDetail.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (mediaPlayer != null) {
                    mediaPlayer.release();
                }
                Intent intent = new Intent(DetailAnimalActivity.this, AnimauxListActivity.class);
                startActivity(intent);
            }
        });
    }



    private void jouerSon() {
        if (mediaPlayer != null) {
            mediaPlayer.release();
        }
        mediaPlayer = MediaPlayer.create(this, audioId);
        mediaPlayer.start();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }
}
