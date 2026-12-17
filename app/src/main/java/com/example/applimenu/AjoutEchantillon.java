package com.example.applimenu;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class AjoutEchantillon extends Activity {
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        //vas chercher la vue ajout_echantillon.xml
        setContentView(R.layout.ajout_echantillon);

        //vas chercher le button quitter dans la vue en référence avec le button et l'attribu a l'id listeButtonQuitter
        Button buttonQuitter = (Button)findViewById(R.id.listeButtonQuitter);

        //sur le onclick il fait l'action
        buttonQuitter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // TODO Auto-generated method stub
                finish();  //fermeture de la fenêtre
            }
        });
    }
}
