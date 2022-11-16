package com.pkemo.NIVBible;

import android.annotation.SuppressLint;
import android.app.ActionBar;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.ProgressDialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.DialogInterface.OnClickListener;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;

import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.ListView;


import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.breuhteam.apprate.AppRate;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.InterstitialAd;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.navigation.NavigationView;
import com.pkemo.NIVBible.Notes.ui.activity.NotesListActivity;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import jahirfiquitiva.libs.fabsmenu.TitleFAB;

public class NIVBookListActivity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener{
    public static NIVBooksAdapter arrayAdapter;
    public static List<NIVBibleBooks> booksList;
    public static ListView listView;
    public static boolean oldornew;
    private static String appVersion;
    static {
        booksList = null;
        oldornew = false;
        appVersion = null;
    }

    boolean isFABOpen=false;
    FloatingActionButton fab1,fab2,fab3;
    private InterstitialAd interstitialAd;
    private Toolbar mTopToolbar;
    ProgressDialog csprogress=null;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_book_list);

//        setTitle(null);
//        ActionBar actionBar = getActionBar();
//         actionBar.setDisplayHomeAsUpEnabled(true);
        setTitle(null);

        booksList = new ArrayList<>();
        int i;
        if (oldornew) {
            for (i = 39; i < SplashScreen.verses.size(); i++) {
                booksList.add(SplashScreen.verses.get(i));
            }
            setTitle("New Testament");
        } else {
            for (i = 0; i < 39; i++) {
               booksList.add(SplashScreen.verses.get(i));
            }
            setTitle("Old Testament");
        }

        arrayAdapter = new NIVBooksAdapter(this, R.layout.books_item, booksList);
        View header = (View) getLayoutInflater().inflate(R.layout.listview_header_row, null);
        listView = (ListView) findViewById(R.id.listViewBooks);
        listView.setAdapter(arrayAdapter);
        listView.smoothScrollToPosition(0);
        listView.setOnItemClickListener(new myonclickItemListener());


        TitleFAB newt = findViewById(R.id.newt);
        newt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (interstitialAd.isLoaded()) {

                    interstitialAd.show();
                }
                booksList.clear();
                int i;
                Intent intent = null;
                for (i = 39; i < SplashScreen.verses.size(); i++) {
                    booksList.add(SplashScreen.verses.get(i));
                }
                setTitle("New Testament");
                oldornew = true;
                arrayAdapter.notifyDataSetChanged();
            }
        });

        TitleFAB oldt = findViewById(R.id.oldt);
        oldt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (interstitialAd.isLoaded()) {

                    interstitialAd.show();
                }
                booksList.clear();
                int i;
                Intent intent = null;
                for (i = 0; i <= 38; i++) {
                    booksList.add(SplashScreen.verses.get(i));
                }
                setTitle("Old Testament");
                oldornew = false;
                arrayAdapter.notifyDataSetChanged();
            }
        });

        TitleFAB rate = findViewById(R.id.rate);
        rate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Uri uri = Uri.parse("market://details?id=" + getPackageName());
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
                            Uri.parse("http://play.google.com/store/apps/details?id=" + getPackageName())));
                }
            }
        });

        TitleFAB share = findViewById(R.id.share);
        share.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent sendIntent = new Intent();
                sendIntent.setAction(Intent.ACTION_SEND);
                sendIntent.putExtra(Intent.EXTRA_TEXT,
                        "Hey check out my app at: https://play.google.com/store/apps/details?id=" +getPackageName());
                sendIntent.setType("text/plain");
                startActivity(sendIntent);
            }
        });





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
        AppRate.app_launched(this,getPackageName(),0,2);
        startAlarmBroadcastReceiver(getApplicationContext());
            interstitialAd = new InterstitialAd(this);
            interstitialAd.setAdUnitId(getString(R.string.interstitial_full_screen));
            interstitialAd.loadAd(new AdRequest.Builder()
//                    .addTestDevice("04ADEAE5AF3B8702EEF9BFA6F9AE5E4E")
                    .build());


//        interstitialAd = new InterstitialAd(this);
//        interstitialAd.setAdUnitId(getString(R.string.interstitial_full_screen));
//        interstitialAd.loadAd(new AdRequest.Builder()
//               // .addTestDevice("04ADEAE5AF3B8702EEF9BFA6F9AE5E4E")
//                .build());
        DrawerLayout drawer = findViewById(R.id.drawer_layout);
        NavigationView navigationView = findViewById(R.id.nav_view);
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawer, mTopToolbar, R.string.navigation_drawer_open, R.string.navigation_drawer_close);
        drawer.addDrawerListener(toggle);
        toggle.syncState();
        navigationView.setNavigationItemSelectedListener(this);
        navigationView.setCheckedItem(R.id.nav_new);
    }

    public static void startAlarmBroadcastReceiver(Context context) {
        Intent _intent = new Intent(context, AlarmBroadcastReceiver.class);
        PendingIntent pendingIntent = PendingIntent.getBroadcast(context, 0, _intent, 0);
        AlarmManager alarmManager = (AlarmManager)context.getSystemService(Context.ALARM_SERVICE);
        alarmManager.cancel(pendingIntent);
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        calendar.set(Calendar.HOUR_OF_DAY, 19);
        calendar.set(Calendar.MINUTE, 10);
        calendar.set(Calendar.SECOND, 0);
        alarmManager.set(AlarmManager.RTC_WAKEUP, calendar.getTimeInMillis(), pendingIntent);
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
    public void onBackPressed() {

        DrawerLayout drawer = findViewById(R.id.drawer_layout);
        if (drawer.isDrawerOpen(GravityCompat.START)) {
            drawer.closeDrawer(GravityCompat.START);

        } else {
            AlertDialog.Builder alert = new AlertDialog.Builder(NIVBookListActivity.this);
            alert.setTitle("Rate Us:");
            alert.setPositiveButton("Yes", new OnClickListener() {

                @Override
                public void onClick(DialogInterface dialog, int which) {

                    Uri uri = Uri.parse("market://details?id=" + getPackageName());
                    Intent goToMarket = new Intent(Intent.ACTION_VIEW, uri);
                    try {
                        startActivity(goToMarket);
                    } catch (ActivityNotFoundException e) {
                        startActivity(new Intent(
                                Intent.ACTION_VIEW,
                                Uri.parse("http://play.google.com/store/apps/details?id="
                                        + getPackageName())));
                    }

                    dialog.dismiss();
                    finish();
                }
            });

            alert.setNegativeButton("Exit", new OnClickListener() {

                @Override
                public void onClick(DialogInterface dialog, int which) {
                    dialog.dismiss();
                    finish();
                }
            });
            alert.create();
            alert.show();

        }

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
            booksList = new ArrayList<>();
            //booksList.clear();
                for (i = 39; i < SplashScreen.verses.size(); i++) {
                    booksList.add(SplashScreen.verses.get(i));
                }
                setTitle("New Testament");
                oldornew = true;
                arrayAdapter.notifyDataSetChanged();
            arrayAdapter = new NIVBooksAdapter(this, R.layout.books_item, booksList);
            View header = (View) getLayoutInflater().inflate(R.layout.listview_header_row, null);
            listView = (ListView) findViewById(R.id.listViewBooks);
            listView.setAdapter(arrayAdapter);
            listView.smoothScrollToPosition(0);
            listView.setOnItemClickListener(new myonclickItemListener());

        } else if (id == R.id.nav_old) {
            if (interstitialAd.isLoaded()) {

                interstitialAd.show();
            }
            booksList = new ArrayList<>();
                booksList.clear();
                for (i = 0; i <= 38; i++) {
                    booksList.add(SplashScreen.verses.get(i));
                }
                setTitle("Old Testament");
                oldornew = false;
                arrayAdapter.notifyDataSetChanged();
            arrayAdapter = new NIVBooksAdapter(this, R.layout.books_item, booksList);
            View header = (View) getLayoutInflater().inflate(R.layout.listview_header_row, null);
            listView = (ListView) findViewById(R.id.listViewBooks);
            listView.setAdapter(arrayAdapter);
            listView.smoothScrollToPosition(0);
            listView.setOnItemClickListener(new myonclickItemListener());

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
        else if (item.getItemId() == R.id.nav_notes) {
            intent = new Intent(this, NotesListActivity.class);
            startActivity(intent);
            return true;
        }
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
                Uri uri = Uri.parse("https://gb-messenger-statu.flycricket.io/privacy.html");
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
                            Uri.parse("https://gb-messenger-statu.flycricket.io/privacy.html")));
                }
            } else if (item.getItemId() == R.id.nav_more) {
//                intent = new Intent("android.intent.action.VIEW");
//                intent.setData(Uri.parse(getString(R.string.market_url) + getString(R.string.market_developer)));
                try {
                    startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("market://search?q=pub:chebungut")));
                } catch (android.content.ActivityNotFoundException anfe) {
                    startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://play.google.com/store/apps/developer?id=chebungut")));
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
        return true;
    }

    class NoexitListener implements OnClickListener {
        NoexitListener() {
        }

        public void onClick(DialogInterface dialog, int which) {
            Uri uri = Uri.parse("https://play.google.com/store/apps/developer?id=" +getPackageName());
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
                        Uri.parse("https://play.google.com/store/apps/developer?id=" +getPackageName())));
            }
        }
    }


    class ExitListener implements OnClickListener {
        ExitListener() {
        }

        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            NIVBookListActivity.this.finish();
        }
    }

    public class myonclickItemListener implements OnItemClickListener {
        myonclickItemListener() {
        }

        @Override
        public void onItemClick(AdapterView<?> parent, View view, final int position, long id) {
            final ProgressDialog csprogress =new ProgressDialog(NIVBookListActivity.this);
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
                                                      Intent intent = new Intent(NIVBookListActivity.this, NIVChapterActivity.class);
                                                      intent.putExtra("position", position);
                                                      NIVBookListActivity.this.startActivity(intent);
                                                      csprogress.dismiss();
                                                  }
                                              }
                                              else {

                                                  Intent intent = new Intent(NIVBookListActivity.this, NIVChapterActivity.class);
                                                  intent.putExtra("position", position);
                                                  NIVBookListActivity.this.startActivity(intent);
                                                  csprogress.dismiss();

                                              }
                                              interstitialAd.setAdListener(new AdListener(){

                                                  @Override
                                                  public void onAdClosed() {
                                                      interstitialAd.loadAd(new AdRequest.Builder().build());
                                                      Intent intent = new Intent(NIVBookListActivity.this, NIVChapterActivity.class);
                                                      intent.putExtra("position", position);
                                                      NIVBookListActivity.this.startActivity(intent);
                                                      csprogress.dismiss();


                                                  }

                                              });

                                          }
                                          }, 2000);//just mention the time when you want to launch your action


            }
    }

    /*private void showSearch() {
        Intent i = new Intent(this, SearchActivity.class);
        if (this.currentBook != null) {
            i.putExtra("bookNo", this.currentBook.getId());
        }
        startActivity(i);
    }*/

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


    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

//    @SuppressLint("WrongConstant")
//    public boolean onOptionsItemSelected(MenuItem item) {
//        String market_detailes_link = getString(R.string.market_details);
//        int id = item.getItemId();
//        int i;
//        Intent intent = null;
//
//        if (id == R.id.mnm_new_testament) {
//            if (interstitialAd.isLoaded()) {
//
//                interstitialAd.show();
//            }
//            booksList.clear();
//            for (i = 39; i < SplashScreen.verses.size(); i++) {
//                booksList.add(SplashScreen.verses.get(i));
//            }
//            setTitle("New Testament");
//            oldornew = true;
//            arrayAdapter.notifyDataSetChanged();
//        } else if (id == R.id.mnm_old_testament) {
//            if (interstitialAd.isLoaded()) {
//
//                interstitialAd.show();
//            }
//            booksList.clear();
//            for (i = 0; i <= 38; i++) {
//                booksList.add(SplashScreen.verses.get(i));
//            }
//            setTitle("Old Testament");
//            oldornew = false;
//            arrayAdapter.notifyDataSetChanged();
//        }
//        //else if (item.getItemId() == R.id.mnm_light) {
//            /*Settings.changeContrast();
//            updateContrast();
//            showBibleBooks();
//            if (this.currentBook == null) {
//                return true;
//            }
//            showBookChapters(this.currentBook, true);
//            return true;*/
//        //}
//
//        else if (item.getItemId() == R.id.mnm_bookmark) {
//            intent = new Intent(this, NIVBookMarksActivity.class);
//            intent.addFlags(67108864);
//            startActivity(intent);
//            return true;
//        }
////        else if (item.getItemId() == R.id.mnm_search) {
////            //showSearch();
////            return true;
////        }
//        else {
//            if (item.getItemId() == R.id.mnm_share_facebook) {
//                intent = new Intent("android.intent.action.VIEW");
//                intent.setData(Uri.parse(getFacebookUrl()));
//            } else if (item.getItemId() == R.id.mnm_share_tweteer) {
//                intent = new Intent("android.intent.action.VIEW");
//                intent.setData(Uri.parse(getTwetterUrl()));
//            } else if (item.getItemId() == R.id.mnm_share_googlep) {
//                intent = new Intent("android.intent.action.VIEW");
//                intent.setData(Uri.parse(getGooglePlusUrl()));
//            } else if (item.getItemId() == R.id.mnm_rate) {
////                intent = new Intent("android.intent.action.VIEW");
////                intent.setData(Uri.parse(getString(R.string.market_url) + market_detailes_link));
//                Uri uri = Uri.parse("https://gb-messenger-statu.flycricket.io/privacy.html");
//                Intent goToMarket = new Intent(Intent.ACTION_VIEW, uri);
//                // To count with Play market backstack, After pressing back button,
//                // to taken back to our application, we need to add following flags to intent.
//                goToMarket.addFlags(Intent.FLAG_ACTIVITY_NO_HISTORY |
//                        Intent.FLAG_ACTIVITY_NEW_DOCUMENT |
//                        Intent.FLAG_ACTIVITY_MULTIPLE_TASK);
//                try {
//                    startActivity(goToMarket);
//                } catch (ActivityNotFoundException e) {
//                    startActivity(new Intent(Intent.ACTION_VIEW,
//                            Uri.parse("https://gb-messenger-statu.flycricket.io/privacy.html")));
//                }
//            } else if (item.getItemId() == R.id.mnm_more_app) {
////                intent = new Intent("android.intent.action.VIEW");
////                intent.setData(Uri.parse(getString(R.string.market_url) + getString(R.string.market_developer)));
//                try {
//                    startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("market://search?q=pub:Appsoup")));
//                } catch (android.content.ActivityNotFoundException anfe) {
//                    startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://play.google.com/store/apps/developer?id=Appsoup")));
//                }
//            } else if (item.getItemId() == R.id.mnm_share_more) {
//                intent = new Intent("android.intent.action.SEND");
//                intent.setType("text/plain");
//                intent.putExtra("android.intent.extra.SUBJECT", getAppFullName(this, true));
//                intent.putExtra("android.intent.extra.TEXT", getPreporuka() + "\n\n" + getMarketUrl(true));
//                try {
//                    startActivity(Intent.createChooser(intent, getText(R.string.str_share)));
//                    return true;
//                } catch (ActivityNotFoundException e) {
//                    return true;
//                }
//            }
//            if (intent == null) {
//                return super.onOptionsItemSelected(item);
//            }
//            try {
//                startActivity(intent);
//                return true;
//            } catch (Exception e2) {
//                return false;
//            }
//
//        }
//        return true;
//    }
}

