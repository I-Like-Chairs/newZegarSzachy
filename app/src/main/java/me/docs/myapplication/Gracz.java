package me.docs.myapplication;

import android.os.CountDownTimer;
import android.widget.Button;

public class Gracz {
    private int ileSekund;
    private CountDownTimer countDownTimer;
    private Button button;
    private boolean czyAktywny;

    public Gracz(boolean czyAktywny, Button button) {
        this.czyAktywny = czyAktywny;
        this.button = button;
        this.ileSekund = 180;
        if(czyAktywny){
            uruchomZegar();
        }
    }
    public void odwrocAktywnosc(){
        czyAktywny = !czyAktywny;
        if(czyAktywny){
            uruchomZegar();
        } else{
            zatrzymajZegar();
        }
    }
    private void uruchomZegar(){
        countDownTimer = new CountDownTimer(ileSekund*1000,1000) {
            @Override
            public void onFinish() {

            }

            @Override
            public void onTick(long l) {
                ileSekund = (int) (l/1000);
                button.setText(String.valueOf(ileSekund));
            }
        };
        countDownTimer.start();
    }
    private void zatrzymajZegar(){
        countDownTimer.cancel();
    }

}