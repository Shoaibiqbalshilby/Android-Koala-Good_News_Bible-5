package com.ibaks.goodnewsbible.verseoftheday;

import android.os.Bundle;
import android.util.Log;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.widget.Toolbar;

import com.ftinc.scoop.Scoop;
import com.ibaks.goodnewsbible.R;
import com.ibaks.goodnewsbible.app.Config;


public class MainDailyActivity extends AppCompatActivity implements FragmentStart.fragmentEventListener {

    final String LOG_TAG = "votd";
    Toolbar mTopToolbar;
    private int mLastDayNightMode;
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Config.setActivityTheme(this);
        Scoop.getInstance().apply(this);
        setContentView(R.layout.activity_main);

        Log.d(LOG_TAG, "Executing MainActivity onCreate");
        mTopToolbar = (Toolbar) findViewById(R.id.toolbar);
        mTopToolbar.setTitle("Verse Of The Day");
        setSupportActionBar(mTopToolbar);
        mTopToolbar.setNavigationIcon(getResources().getDrawable(R.drawable.ic_arrow_back_black_24dp));
        mTopToolbar.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //What to do on back clicked
                finish();
            }
        });

        VerseFragment frag2 = new VerseFragment();
        getFragmentManager().beginTransaction()
                .replace(R.id.main_container, frag2)
                .addToBackStack(null)
                .commit();
    }
    @Override
    protected void onRestart() {
        super.onRestart();
        if (AppCompatDelegate.getDefaultNightMode() != mLastDayNightMode) {
            recreate();
        }
    }

    protected void onStart() {
        super.onStart();
        Log.d(LOG_TAG, "Executing MainActivity onStart");
    }

    protected void onResume() {
        super.onResume();
        Log.d(LOG_TAG, "Executing MainActivity onResume");
    }

    protected void onPause() {
        super.onPause();
        Log.d(LOG_TAG, "Executing MainActivity onPause");
    }

    protected void onStop() {
        super.onStop();
        Log.d(LOG_TAG, "Executing MainActivity onStop");
    }

    protected void onDestroy() {
        super.onDestroy();
        Log.d(LOG_TAG, "Executing MainActivity onDestroy");
    }

    @Override
    public void quoteButtonEvent()  {

        VerseFragment frag2 = new VerseFragment();
        getFragmentManager().beginTransaction()
                            .replace(R.id.main_container, frag2)
                .addToBackStack(null)
                .commit();
    }
}
