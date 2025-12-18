package com.ibaks.goodnewsbible.verseoftheday;

import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.ibaks.goodnewsbible.R;
import com.ibaks.goodnewsbible.app.Config;


/**
 * A simple {@link Fragment} subclass.
 * Activities that contain this fragment must implement the
  * to handle interaction events.
 * Use the factory method to
 * create an instance of this fragment.
 */
public class VerseFragment extends Fragment {

    final String LOG_TAG = "votd";
    Context c;

    public VerseFragment() {
        // Required empty public constructor
    }

    @Override
    public void onAttach(Activity activity) {
        super.onAttach(activity);

        c = activity.getApplicationContext();
    }


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setHasOptionsMenu(true);

        Log.d(LOG_TAG, "Executing QuoteFragment.onCreate()");
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        Log.d(LOG_TAG, "Executing QuoteFragment.onCreateView()");

        Helpers helpersClass = new Helpers(c);

        // Inflate the layout for this fragment
        View v = inflater.inflate(R.layout.fragment_verse, null);

        TextView tvTitle = v.findViewById(R.id.tvTitle);
        TextView dateTextView = v.findViewById(R.id.dateTextView);
        TextView quoteTextView = v.findViewById(R.id.quoteTextView);

        dateTextView.setText(helpersClass.getDateTime());
        quoteTextView.setText(helpersClass.getRandomQuote());

        if(Config.isDarkMode(getActivity())){
            tvTitle.setTextColor(getActivity().getResources().getColor(R.color.white));
            dateTextView.setTextColor(getActivity().getResources().getColor(R.color.white));
            quoteTextView.setTextColor(getActivity().getResources().getColor(R.color.white));
        }

        return v;
    }



}
