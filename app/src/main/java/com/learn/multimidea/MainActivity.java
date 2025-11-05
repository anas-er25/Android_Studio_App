package com.learn.multimidea;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private ImageView imgChat, imgChien, imgNavigateChiffre, imgNavigateAnimaux;
    private MediaPlayer mediaPlayer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialisation des ImageViews
        imgChat = findViewById(R.id.imgChat);
        imgChien = findViewById(R.id.imgChien);
        imgNavigateChiffre = findViewById(R.id.imgNavigateChiffre);
        imgNavigateAnimaux = findViewById(R.id.imgNavigateAnimaux);



        // Gestion du clic sur l'image du chat
        imgChat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Afficher un Toast personnalisé
                Toast.makeText(getApplicationContext(),
                        "Coucou chat 🐱",
                        Toast.LENGTH_SHORT).show();

                // Arrêter le lecteur précédent s'il existe
                if (mediaPlayer != null) {
                    mediaPlayer.release();
                }

                // Jouer le son du chat
                mediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.chat);
                mediaPlayer.start();
            }
        });

        // Gestion du clic sur l'image du chien
        imgChien.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Afficher un Toast personnalisé
                Toast.makeText(getApplicationContext(),
                        "Coucou chien 🐶",
                        Toast.LENGTH_SHORT).show();

                // Arrêter le lecteur précédent s'il existe
                if (mediaPlayer != null) {
                    mediaPlayer.release();
                }

                // Jouer le son du chien
                mediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.chien);
                mediaPlayer.start();
            }
        });

        // Image pour naviguer vers l'activité Chiffre
//        imgNavigate = findViewById(R.id.imgNavigateChiffre);
        imgNavigateChiffre.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(mediaPlayer != null){
                    mediaPlayer.release();
                }
                Intent intent = new Intent(MainActivity.this, ChiffreActivity.class);
                startActivity(intent);
            }
        });

        imgNavigateAnimaux.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(mediaPlayer != null){
                    mediaPlayer.release();
                }

                Intent intent = new Intent(MainActivity.this, AnimauxListActivity.class);
                startActivity(intent);
            }
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // Libérer les ressources du MediaPlayer
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }
}