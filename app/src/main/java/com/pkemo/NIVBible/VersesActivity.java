package com.pkemo.NIVBible;


import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.util.SparseBooleanArray;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.ContextMenu.ContextMenuInfo;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.View.OnCreateContextMenuListener;
import android.widget.AdapterView.AdapterContextMenuInfo;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout.LayoutParams;
import android.widget.TextView;
import android.widget.Toast;

import com.flask.colorpicker.ColorPickerView;
import com.flask.colorpicker.OnColorSelectedListener;
import com.flask.colorpicker.builder.ColorPickerClickListener;
import com.flask.colorpicker.builder.ColorPickerDialogBuilder;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.InterstitialAd;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.navigation.NavigationView;
import com.pkemo.NIVBible.VersesAdapter.OnItemClickListener;

import java.util.ArrayList;

import static com.pkemo.NIVBible.NIVBookListActivity.arrayAdapter;
import static com.pkemo.NIVBible.NIVBookListActivity.booksList;
import static com.pkemo.NIVBible.SplashScreen.verses;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class VersesActivity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener {

    public static String bookname;
    static int chapter_index;
    static int chaptersize;
    static int colorcode;
    public static boolean oldornew;
    private static String appVersion;
    static {
        booksList = null;
        oldornew = false;
        appVersion = null;
    }

    public static String f15j;
    static ArrayList<Verse> listvers;
    static SparseBooleanArray sba;
    static int selectedcolor;
    static float textsize;
    private NIVBookMarkerClass NIVBookMarkerClass;
    private AdapterContextMenuInfo currentMenuInfo;
    private Toolbar mTopToolbar;
    private InterstitialAd interstitialAd;
    //FloatingActionButton fab;
    //FloatingActionButton fab2;
    Bundle getBund;
    LinearLayout ll;
    RecyclerView recyclerView;
    TextView textView;
    VersesAdapter VersesAdapter;
    TextView vew;
    View view;
    private AdView mAdView;
    private InterstitialAd mInterstitialAd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_verses);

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

        interstitialAd = new InterstitialAd(this);
        interstitialAd.setAdUnitId(getString(R.string.interstitial_full_screen));
        interstitialAd.loadAd(new AdRequest.Builder()
                // .addTestDevice("04ADEAE5AF3B8702EEF9BFA6F9AE5E4E")
                .build());

        this.getBund = getIntent().getExtras();
        if (this.getBund != null) {
            chapter_index = this.getBund.getInt("position");
        }
        this.textView = (TextView) findViewById(R.id.chapters);
        this.NIVBookMarkerClass = new NIVBookMarkerClass(this);
        this.NIVBookMarkerClass.open();
        bookname = NIVChapterActivity.title;
        f15j = (chapter_index + 1) + "DEBUG";
        this.VersesAdapter = new VersesAdapter(this, listvers, new C07141());
        chaptersize = ((NIVBibleBooks) verses.get(NIVChapterActivity.index)).getCc().size();
        loadVerses(chapter_index);
        this.textView.setText(bookname + ":" + f15j + "/"+ chaptersize);
        this.recyclerView = (RecyclerView) findViewById(R.id.recyclerview);
        this.recyclerView.setLayoutManager(new LinearLayoutManager(this));
        this.recyclerView.setAdapter(this.VersesAdapter);
        this.recyclerView.setOnCreateContextMenuListener(new C00902());
        ((FloatingActionButton) findViewById(R.id.nextChapter)).setOnClickListener(new C03952());
        ((FloatingActionButton) findViewById(R.id.previousChapter)).setOnClickListener(new C03963());

        this.ll = (LinearLayout) findViewById(R.id.ll);
        this.ll.setLayoutParams((LayoutParams) this.ll.getLayoutParams());
        this.ll.setVisibility(View.GONE);



        mAdView = (AdView) findViewById(R.id.adView);
        AdRequest adRequest = new AdRequest.Builder()
                // .addTestDevice("04ADEAE5AF3B8702EEF9BFA6F9AE5E4E")
                .build();
        mAdView.loadAd(adRequest);
        DrawerLayout drawer = findViewById(R.id.drawer_layout);
        NavigationView navigationView = findViewById(R.id.nav_view);
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawer, mTopToolbar, R.string.navigation_drawer_open, R.string.navigation_drawer_close);
        drawer.addDrawerListener(toggle);
        toggle.syncState();
        navigationView.setNavigationItemSelectedListener(this);
        navigationView.setCheckedItem(R.id.nav_new);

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

//               booksList.clear();
//                for (i = 39; i < verses.size(); i++) {
//                    booksList.add(verses.get(i));
//                }
//                setTitle("New Testament");
//                oldornew = true;
//                arrayAdapter.notifyDataSetChanged();


        } else if (id == R.id.nav_old) {
            if (interstitialAd.isLoaded()) {

                interstitialAd.show();
            }
            Intent inten = new Intent(this, NIVBookListActivity.class);
            startActivity(inten);

  //              booksList.clear();
//                for (i = 0; i <= 38; i++) {
//                    booksList.add(verses.get(i));
//                }
//                setTitle("Old Testament");
//                oldornew = false;
//                arrayAdapter.notifyDataSetChanged();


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
        return true;
    }


    class C07141 implements OnItemClickListener {
        C07141() {
        }

        public void onItemClick(Verse item, int c, View v) {
            VersesActivity.this.seletedItemsMethod(item, c, v);
        }
    }

    class C03952 implements OnClickListener {
        C03952() {
        }

        public void onClick(View v) {

            VersesActivity.this.nextChapter();
        }
    }

    class C03963 implements OnClickListener {
        C03963() {
        }

        public void onClick(View v) {

            VersesActivity.this.previousChapter();
        }
    }

    class C07157 implements ColorPickerClickListener {
        C07157() {
        }

        public void onClick(DialogInterface dialog, int selectedColor, Integer[] allColors) {
            VersesActivity.selectedcolor = selectedColor;
            VersesActivity.colorcode = VersesActivity.selectedcolor;
            VersesActivity.this.VersesAdapter.notifyDataSetChanged();
            if (VersesActivity.sba.size() != 0) {
                for (int x = 0; x < VersesActivity.sba.size(); x++) {
                    int index = VersesActivity.sba.keyAt(x);
                    String chapter = VersesActivity.f15j + "DEBUG";
                    if (VersesActivity.sba.valueAt(x)) {
                        NIVBookMarkerClass.setBookMarks(VersesActivity.bookname, chapter, ((Verse) VersesActivity.listvers.get(index)).getVnumber(), ((Verse) VersesActivity.listvers.get(index)).getVerse(), VersesActivity.selectedcolor);
                    } else {
                        Toast.makeText(VersesActivity.this, "New selections ONLY will be added to bookmark list", Toast.LENGTH_SHORT).show();
                    }
                    VersesActivity.sba.put(index, false);
                }
            }
        }
    }

    private void chooser() {
        ColorPickerDialogBuilder.with(this).setTitle("Choose color").initialColor(-16740675).wheelType(ColorPickerView.WHEEL_TYPE.FLOWER).density(12).setOnColorSelectedListener(new C07168()).setPositiveButton((CharSequence) "Set Color", new C07157()).setNegativeButton((CharSequence) "cancel", new C03996()).build().show();
    }

    class C07168 implements OnColorSelectedListener {
        C07168() {
        }

        public void onColorSelected(int selectedColor) {
        }
    }

    class C03996 implements DialogInterface.OnClickListener {
        C03996() {
        }

        public void onClick(DialogInterface dialog, int which) {
        }
    }

    static {
        textsize = 18.0f;
        listvers = new ArrayList();
        sba = new SparseBooleanArray();
        selectedcolor = -16775424;
    }



    public boolean onOptionsItemSelected(MenuItem item) {

        int id = item.getItemId();
        int i;
        Intent intent = null;

//        if (id == R.id.action_back) {
//            intent = new Intent(this, NIVChapterActivity.class);
//            startActivity(intent);
//        }
        return true;
        }
    private void seletedItemsMethod(Verse item, int position, View v) {
        this.view = v;
        if (sba.get(position)) {
            ((TextView) v.findViewById(R.id.Verse)).setTextColor(ViewCompat.MEASURED_STATE_MASK);
            sba.delete(position);
        } else {
            this.vew = (TextView) v.findViewById(R.id.Verse);
            sba.append(position, true);
            this.vew.setTextColor(Color.parseColor("#ce0555"));
        }
        if (sba.size() > 0) {
            this.ll.setVisibility(View.VISIBLE);
        } else {
            this.ll.setVisibility(View.GONE);
        }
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
    private void loadVerses(int cindex) {
        listvers.clear();
        for (int x = 0; x < ((Chapter) ((NIVBibleBooks) verses.get(NIVChapterActivity.index)).getCc().get(cindex)).versses.size(); x++) {
            listvers.add(((Chapter) ((NIVBibleBooks) verses.get(NIVChapterActivity.index)).getCc().get(cindex)).versses.get(x));
        }
        f15j = (cindex + 1) + "DEBUG";
        this.VersesAdapter.notifyDataSetChanged();
       this.textView.setText(bookname + ":" + f15j + "/"+ chaptersize);
    }

    private void previousChapter() {
        if (sba.size() > 0) {
            sba.clear();
        }
        if (chapter_index >= 1) {
            chapter_index--;
            loadVerses(chapter_index);
            this.recyclerView.smoothScrollToPosition(0);
            return;
        }
        Toast.makeText(this, "Scroll forward. You have reached the FIRST chapter of this book", Toast.LENGTH_LONG).show();
    }

    private void nextChapter() {
        if (sba.size() > 0) {
            sba.clear();
        }
        if (chapter_index < chaptersize - 1) {
            chapter_index++;
            loadVerses(chapter_index);
            this.recyclerView.smoothScrollToPosition(0);
            return;
        }
        Toast.makeText(this, "Scroll back. You have reached the LAST chapter of this book", Toast.LENGTH_LONG).show();
    }

    public boolean onContextItemSelected(MenuItem item) {
        Intent i = null;
        AdapterView.AdapterContextMenuInfo menuInfo = (AdapterContextMenuInfo) item.getMenuInfo();
        if (menuInfo != null) {
            this.currentMenuInfo = menuInfo;
        }
        if (item.getItemId() == R.id.mnm_bookmark) {
            bookMark();
        } else if (item.getItemId() == R.id.mnm_favorite) {
            //updateFav();
        }
//        else if (item.getItemId() == R.id.mnm_share_more) {
//            shareVerse();
//        }
        if (i == null) {
            return super.onOptionsItemSelected(item);
        }
        startActivity(i);
        return true;
    }

    class C00902 implements OnCreateContextMenuListener {
        C00902() {
        }

        public void onCreateContextMenu(ContextMenu menu, View v, ContextMenuInfo menuInfo) {
            VersesActivity.this.getMenuInflater().inflate(R.menu.verse_list_menu, menu);
            if (menuInfo != null) {
               // if (((Verse) VersesActivity.this.chapter.getList().get(((AdapterContextMenuInfo) menuInfo).position)).getFav()) {
                //    menu.findItem(R.id.mnm_favorite).setTitle(VersesActivity.this.getString(R.string.str_favorite_rm));
                //}
            }
        }
    }

    protected void bookMark() {
        if (sba.size() != 0) {
            for (int x = 0; x < sba.size(); x++) {
                int index = sba.keyAt(x);
                String chapter = (chapter_index + 1) + "DEBUG";
                if (sba.valueAt(x)) {
                    NIVBookMarkerClass.setBookMarks(VersesActivity.bookname, chapter, ((Verse) SplashScreen.listvers.get(index)).getVnumber(), ((Verse) SplashScreen.listvers.get(index)).getVerse(), selectedcolor);
                    Toast.makeText(VersesActivity.this, "Items added to bookmark list", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(VersesActivity.this, "New selections ONLY will be added to bookmark list", Toast.LENGTH_SHORT).show();
                }
                sba.put(index, false);
            }
            return;
        }
        Toast.makeText(VersesActivity.this, "Please select vers to bookmark", Toast.LENGTH_SHORT).show();
    }

    private void shareVerse() {
        String versetoshare = "DEBUG";
        if (sba.size() != 0) {
            for (int x = 0; x < sba.size(); x++) {
                int index = sba.keyAt(x);
                versetoshare = versetoshare + VersesActivity.bookname + ":" + (chapter_index + 1) + "." + (index + 1) + "\n" + ((Verse) SplashScreen.listvers.get(index)).getVerse() + "\n";
            }
            Intent sendIntent = new Intent();
            sendIntent.setAction("android.intent.action.SEND");
            sendIntent.putExtra("android.intent.extra.TEXT", versetoshare);
            sendIntent.setType("text/plain");
            startActivity(Intent.createChooser(sendIntent, "Share verse..."));
            return;
        }
        Toast.makeText(VersesActivity.this, "Please select vers to share", Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onPause() {
        if (mAdView != null) {
            mAdView.pause();
        }
        super.onPause();
    }

    @Override
    public void onResume() {
        super.onResume();
        if (mAdView != null) {
            mAdView.resume();
        }
    }

    @Override
    public void onDestroy() {
        if (mAdView != null) {
            mAdView.destroy();
        }
        super.onDestroy();
    }


}

