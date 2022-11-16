package com.pkemo.NIVBible;

import android.app.ProgressDialog;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.InterstitialAd;


/**
 * Created by Ibrahim on 15/03/2018.
 */

public class Started extends AppCompatActivity {
Button start,pdf,bet;
    private final int SPLASH_DISPLAY_LENGTH = 3000;
    private InterstitialAd interstitialAd;
    private AdView mAdView;
 ProgressDialog csprogress=null;
    Toolbar mTopToolbar;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.boishet_nam);

        mAdView = findViewById(R.id.adView);
        AdRequest adR = new AdRequest.Builder()
                //.addTestDevice("04ADEAE5AF3B8702EEF9BFA6F9AE5E4E")
                .build();
        mAdView.loadAd(adR);
        mTopToolbar = (Toolbar) findViewById(R.id.toolbar);
        setSupportActionBar(mTopToolbar);

        interstitialAd = new InterstitialAd(this);
        interstitialAd.setAdUnitId(getString(R.string.interstitial_full_screen));
        interstitialAd.loadAd(new AdRequest.Builder()
               // .addTestDevice("04ADEAE5AF3B8702EEF9BFA6F9AE5E4E")
                .build());
        getstarted();




    }
    public void getstarted(){
        //Load Rewarded Ad
        //mRewardedVideoAd.loadAd(getString(R.string.ad_unit_id), new AdRequest.Builder().build());
        final ProgressDialog csprogress =new ProgressDialog(Started.this);
        start=(Button)findViewById(R.id.button2);
        start.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

//                Intent mainIntent = new Intent(Started.this,BoishetKechut.class);
//                Started.this.startActivity(mainIntent);
//                Started.this.finish();
                csprogress.setMessage("Loading...");
                csprogress.show();
                new Handler().postDelayed(new Runnable() {

                    @Override

                    public void run() {
                        //csprogress.dismiss();
//whatever you want just you have to launch overhere.
                        if (interstitialAd.isLoaded()) {

                            interstitialAd.show();
                        }
                        else {
                            Intent mainIntent = new Intent(Started.this, SplashScreen.class);
                            Started.this.startActivity(mainIntent);
                            Started.this.finish();
                            csprogress.dismiss();

                        }

                            interstitialAd.setAdListener(new AdListener(){

                                @Override
                                public void onAdClosed() {
                                    interstitialAd.loadAd(new AdRequest.Builder().build());
                                    Intent mainIntent = new Intent(Started.this, SplashScreen.class);
                                    Started.this.startActivity(mainIntent);
                                    Started.this.finish();
                                    csprogress.dismiss();

                                }

                            });
                        }


                }, 1000);//just mention the time when you want to launch your action


            }
        });

    }
    public boolean onOptionsItemSelected(MenuItem item) {

        int id = item.getItemId();
        int i;
        Intent intent = null;

//        if (id == R.id.action_back) {
//            finish();
//
//        }

        return super.onOptionsItemSelected(item);
    }
    private void dismissProgressDialog() {
        if (csprogress != null && csprogress.isShowing()) {
            csprogress.dismiss();
        }
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        finish();
    }

    @Override
    protected void onDestroy() {
        dismissProgressDialog();
        super.onDestroy();
    }

}
