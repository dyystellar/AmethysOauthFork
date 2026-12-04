package net.kdt.pojavlaunch.fragments;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import net.kdt.pojavlaunch.R;

public class MicrosoftLoginFragment extends Fragment {
    public static final String TAG = "MICROSOFT_LOGIN_FRAGMENT";
    private static final String AUTH_URL =
            "https://login.live.com/oauth20_authorize.srf" +
            "?client_id=00000000402b5328" +
            "&response_type=code" +
            "&scope=service%3A%3Auser.auth.xboxlive.com%3A%3AMBI_SSL" +
            "&redirect_uri=ms-xal-00000000402b5328%3A%2F%2Fauth";

    private boolean mLaunchedBrowser = false;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // Keep inflating the existing layout so fragment transitions stay intact
        View view = inflater.inflate(R.layout.fragment_microsoft_login, container, false);
        if (savedInstanceState != null) {
            mLaunchedBrowser = savedInstanceState.getBoolean("launched_browser", false);
        }
        if (!mLaunchedBrowser) {
            mLaunchedBrowser = true;
            openInEdge();
        }
        return view;
    }

    private void openInEdge() {
        Uri authUri = Uri.parse(AUTH_URL);
        Intent edgeIntent = new Intent(Intent.ACTION_VIEW, authUri);
        edgeIntent.setPackage("com.microsoft.emmx");
        try {
            startActivity(edgeIntent);
        } catch (ActivityNotFoundException e) {
            // Fallback to default browser if Edge is not installed
            try {
                startActivity(new Intent(Intent.ACTION_VIEW, authUri));
            } catch (ActivityNotFoundException ex) {
                Toast.makeText(requireContext(), "No browser found to open Microsoft login", Toast.LENGTH_LONG).show();
            }
        }
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putBoolean("launched_browser", mLaunchedBrowser);
    }

    /* Keep public methods so LauncherActivity back-button handling compiles without errors */
    public boolean canGoBack() {
        return false;
    }

    public void goBack() {
    }
}
