package com.pkemo.NIVBible;

import android.app.ProgressDialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.ListView;

import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.InterstitialAd;
import com.google.android.material.navigation.NavigationView;

import java.util.ArrayList;
import java.util.List;

import static com.pkemo.NIVBible.NIVBookListActivity.arrayAdapter;
import static com.pkemo.NIVBible.NIVBookListActivity.booksList;
import static com.pkemo.NIVBible.NIVBookListActivity.oldornew;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;


public class NIVChapterActivity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener {
    public static int index;
    public static String title;
    public static List<String> listOfChapters;
    private InterstitialAd interstitialAd;
    ProgressDialog csprogress=null;
    private Toolbar mTopToolbar;
    public static boolean oldornew;
    private static String appVersion;
    static {
        booksList = null;
        oldornew = false;
        appVersion = null;
    }

    public NIVChapterActivity() {
        this.listOfChapters = null;
    }

    static {
        index = 0;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chapter);
        setContentView((int) R.layout.activity_chapter);

        mTopToolbar = (Toolbar) findViewById(R.id.toolbar);
        setSupportActionBar(mTopToolbar);

        mTopToolbar.setNavigationIcon(getResources().getDrawable(R.drawable.ic_arrow_back_black_24dp));
        mTopToolbar.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //What to do on back clicked
                finish();
            }
        });
        this.listOfChapters = new ArrayList<>();


        interstitialAd = new InterstitialAd(this);
        interstitialAd.setAdUnitId(getString(R.string.interstitial_full_screen));
        interstitialAd.loadAd(new AdRequest.Builder()
//                .addTestDevice("04ADEAE5AF3B8702EEF9BFA6F9AE5E4E")
                .build());

//        interstitialAd = new InterstitialAd(this);
//        interstitialAd.setAdUnitId(getString(R.string.interstitial_full_screen));
//        interstitialAd.loadAd(new AdRequest.Builder()
//               // .addTestDevice("04ADEAE5AF3B8702EEF9BFA6F9AE5E4E")
//                .build());
        booksList = new ArrayList<>();
        int i;
        if (oldornew) {
            booksList.clear();
            for (i = 39; i < SplashScreen.verses.size(); i++) {
                booksList.add(SplashScreen.verses.get(i));
            }
            setTitle("New Testament");
        } else {
            booksList.clear();
            for (i = 0; i < 39; i++) {
                booksList.add(SplashScreen.verses.get(i));
            }
            setTitle("Old Testament");
        }
        DrawerLayout drawer = findViewById(R.id.drawer_layout);
        NavigationView navigationView = findViewById(R.id.nav_view);
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawer, mTopToolbar, R.string.navigation_drawer_open, R.string.navigation_drawer_close);
        drawer.addDrawerListener(toggle);
        toggle.syncState();
        navigationView.setNavigationItemSelectedListener(this);
        navigationView.setCheckedItem(R.id.nav_new);


        Bundle bundle = getIntent().getExtras();
        if (bundle != null) {
            if (NIVBookListActivity.oldornew) {
                index = bundle.getInt("position") + 39;
            } else {
                index = bundle.getInt("position");
            }
        }

        title = ((NIVBibleBooks) SplashScreen.verses.get(index)).getBname();
        setTitle(title);
        for (int y = 1; y <= ((NIVBibleBooks) SplashScreen.verses.get(index)).getCc().size(); y++) {
            this.listOfChapters.add(y + "DEBUG");
        }

        GridView gridView = (GridView) findViewById(R.id.grid_viewer);
        gridView.setAdapter(new NIVChapterAdapter(this, R.layout.chapter_item, this.listOfChapters));
        gridView.smoothScrollToPosition(0);
        gridView.setOnItemClickListener(new myonclickItemListener());

    }
    public static String getAppFullName(Context context, boolean lat) {
        return new StringBuilder(String.valueOf(context.getResources().getString(lat ? R.string.app_name_lat : R.string.app_name))).append(getAppVersion(context) == null ? "" : "  " + getAppVersion(context)).toString();
    }

    public static String getAppVersion(Context context) {
        if (appVersion == null) {
            try {
                appVersion = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            } catch (Exception e) {
            }
        }
        return appVersion;
    }

    private String getMarketUrl(boolean isWeb) {
        return getString(isWeb ? R.string.market_url_web : R.string.market_url) + getResources().getString(R.string.market_details);
    }

    private String getPreporuka() {
        return getResources().getString(R.string.str_recommendation);
    }

    private String getFacebookUrl() {
        return "http://www.facebook.com/sharer.php?u=" + getMarketUrl(true) + "&t=" + getPreporuka();
    }

    private String getTwetterUrl() {
        return "https://twitter.com/intent/tweet?text=" + getPreporuka() + "&url=" + getMarketUrl(true) + "&via=Kiprotech";
    }

    private String getGooglePlusUrl() {
        return "https://plus.google.com/share?url=" + getMarketUrl(true);
    }
    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        String market_detailes_link = getString(R.string.market_details);
        int id = item.getItemId();
        DrawerLayout drawer = findViewById(R.id.drawer_layout);
        drawer.closeDrawer(GravityCompat.START);
        int i;
        Intent intent = null;

        if (id == R.id.nav_new) {
            if (interstitialAd.isLoaded()) {

                interstitialAd.show();
            }
            Intent inten = new Intent(this, NIVBookListActivity.class);
            startActivity(inten);


           booksList.clear();

            for (i = 39; i < SplashScreen.verses.size(); i++) {
                booksList.add(SplashScreen.verses.get(i));
            }
            setTitle("New Testament");
            oldornew = true;
            arrayAdapter.notifyDataSetChanged();



        } else if (id == R.id.nav_old) {
            if (interstitialAd.isLoaded()) {

                interstitialAd.show();
            }
            Intent inten = new Intent(this, NIVBookListActivity.class);
            startActivity(inten);

           booksList.clear();
            for (i = 0; i <= 38; i++) {
                booksList.add(SplashScreen.verses.get(i));
            }
            setTitle("Old Testament");
            oldornew = false;
            arrayAdapter.notifyDataSetChanged();



        }
        //else if (item.getItemId() == R.id.mnm_light) {
            /*Settings.changeContrast();
            updateContrast();
            showBibleBooks();
            if (this.currentBook == null) {
                return true;
            }
            showBookChapters(this.currentBook, true);
            return true;*/
        //}
        else if (item.getItemId() == R.id.nav_boomark) {
            intent = new Intent(this, NIVBookMarksActivity.class);
            startActivity(intent);
            return true;
        }
//        else if (item.getItemId() == R.id.mnm_search) {
//            //showSearch();
//            return true;
//        }
        else {
            if (item.getItemId() == R.id.nav_facebook) {
                intent = new Intent("android.intent.action.VIEW");
                intent.setData(Uri.parse(getFacebookUrl()));
            } else if (item.getItemId() == R.id.nav_twitter) {
                intent = new Intent("android.intent.action.VIEW");
                intent.setData(Uri.parse(getTwetterUrl()));
            } else if (item.getItemId() == R.id.nav_whatsapp) {
                intent = new Intent("android.intent.action.VIEW");
                intent.setData(Uri.parse(getGooglePlusUrl()));
            } else if (item.getItemId() == R.id.nav_rate) {
//                intent = new Intent("android.intent.action.VIEW");
//                intent.setData(Uri.parse(getString(R.string.market_url) + market_detailes_link));
                Uri uri = Uri.parse("market://details?id=com.joskip.goodnewsbible.lite");
                Intent goToMarket = new Intent(Intent.ACTION_VIEW, uri);
                // To count with Play market backstack, After pressing back button,
                // to taken back to our application, we need to add following flags to intent.
                goToMarket.addFlags(Intent.FLAG_ACTIVITY_NO_HISTORY |
                        Intent.FLAG_ACTIVITY_NEW_DOCUMENT |
                        Intent.FLAG_ACTIVITY_MULTIPLE_TASK);
                try {
                    startActivity(goToMarket);
                } catch (ActivityNotFoundException e) {
                    startActivity(new Intent(Intent.ACTION_VIEW,
                            Uri.parse("http://play.google.com/store/apps/details?id=com.sheil.holybible.goodnews.bible")));
                }
            } else if (item.getItemId() == R.id.nav_more) {
//                intent = new Intent("android.intent.action.VIEW");
//                intent.setData(Uri.parse(getString(R.string.market_url) + getString(R.string.market_developer)));
                try {
                    startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("market://search?q=pub:Appsoup")));
                } catch (android.content.ActivityNotFoundException anfe) {
                    startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://play.google.com/store/apps/developer?id=Appsoup")));
                }
            } else if (item.getItemId() == R.id.nav_share) {
                intent = new Intent("android.intent.action.SEND");
                intent.setType("text/plain");
                intent.putExtra("android.intent.extra.SUBJECT", getAppFullName(this, true));
                intent.putExtra("android.intent.extra.TEXT", getPreporuka() + "\n\n" + getMarketUrl(true));
                try {
                    startActivity(Intent.createChooser(intent, getText(R.string.str_share)));
                    return true;
                } catch (ActivityNotFoundException e) {
                    return true;
                }
            }
            if (intent == null) {
                return super.onOptionsItemSelected(item);
            }
            try {
                startActivity(intent);
                return true;
            } catch (Exception e2) {
                return false;
            }
        }
            return false;
    }

    public class myonclickItemListener implements AdapterView.OnItemClickListener {
        myonclickItemListener(){
        }
        @Override
        public void onItemClick(AdapterView<?> parent, View view, final int position, long id) {
            final ProgressDialog csprogress =new ProgressDialog(NIVChapterActivity.this);
            csprogress.setMessage("Loading...");
            csprogress.show();
            new Handler().postDelayed(new Runnable() {

                @Override

                public void run() {
                    //csprogress.dismiss();
                    if (interstitialAd.isLoaded()) {

                        if((position+1) %3 ==0){
                            interstitialAd.show();
                        } else {
                            Intent intent = new Intent(NIVChapterActivity.this, VersesActivity.class);
                            intent.putExtra("position", position);
                            NIVChapterActivity.this.startActivity(intent);
                            csprogress.dismiss();
                        }
                    }
                    else {
                        Intent intent = new Intent(NIVChapterActivity.this, VersesActivity.class);
                        intent.putExtra("position", position);
                        NIVChapterActivity.this.startActivity(intent);
                        csprogress.dismiss();

                    }
                    interstitialAd.setAdListener(new AdListener(){

                        @Override
                        public void onAdClosed() {
                            interstitialAd.loadAd(new AdRequest.Builder().build());
                            Intent intent = new Intent(NIVChapterActivity.this, VersesActivity.class);
                            intent.putExtra("position", position);
                            NIVChapterActivity.this.startActivity(intent);
                            csprogress.dismiss();


                        }
                        @Override
                        public void onAdFailedToLoad(int errorCode) {
                            boolean sharjeel= false;
                        }

                    });


                }
            }, 2000);//just mention the time when you want to launch your action


        }
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        dismissProgressDialog();
    }

    private void dismissProgressDialog() {
        if (csprogress != null && csprogress.isShowing()) {
            csprogress.dismiss();
        }
    }

    @Override
    protected void onDestroy() {
        dismissProgressDialog();
        super.onDestroy();
    }
}
