package com.example.myapplication;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.w3c.dom.Text;

public class MainActivity extends AppCompatActivity {

    void bubbleSort(int[] numberTable){
        int temp;

        for (int i = 0; i < 10; i++){
            for(int j = 0; j < 10; i++){
                if (numberTable[j] > numberTable[j + 1]){
                    temp = numberTable[j];
                    numberTable[j] = numberTable[j+1];
                    numberTable[j+1] = temp;
                    System.out.println(numberTable[i]);
                }
            }
        }

    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button sort = findViewById(R.id.sortButton);
        TextView error = findViewById(R.id.blond);
        EditText input = findViewById(R.id.input);
        TextView output = findViewById(R.id.wynikSortowania);


        sort.setOnClickListener(new View.OnClickListener(){
            @SuppressLint("NewApi")
            @Override
            public void onClick(View v) {

                if (input.getText().isEmpty()){
                    error.setText("luka jest pusta");
                }else {
                    String currentString = input.getText().toString() ;
                    String[] separated = currentString.split(",");
                    int[] tablicaNumerkuf = new int[separated.length];
                    if (separated.length == 10){
                        for (int i = 0; i < 10; i++) {
                            if (Integer.parseInt(separated[i].trim()) > 0 && Integer.parseInt(separated[i].trim()) % 1 == 0){
                                System.out.println(i);
                                try {
                                    tablicaNumerkuf[i] = Integer.parseInt(separated[i].trim());
                                } catch (NumberFormatException e) {
                                    e.printStackTrace();
                                }


                            }else{
                                System.out.println("die");
                                error.setText("podaj wyłącznie liczby całkowite");
                                break;
                            }
                        }
                        bubbleSort(tablicaNumerkuf);
                        for(int i = 0; i < 10; i++) {
                            // StupidVariableThatOnlyExistsBecauseIcantPutAtoStringFunctionInTheDamnAppendFunctionLikeWhatTheHellisWrongWithMeWantingToPutAfunctionThatReturnsAvariableAsAFunctionParameter = tablicaNumerkuf[i].toString();
                            output.append(tablicaNumerkuf[i] + ", "); // nie mam już na to siły, idę spać
                        }


                        for (String s : separated) {
                            System.out.println(s + " bazinga ");
                        }


                    }else {
                        error.setText("za ilość liczb, podaj 10");
                    }

                }



            }
        });


    }




}
