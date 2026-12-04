package net.kdt.pojavlaunch.fragments;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

public class MicrosoftLoginFragment extends Fragment {
    public static final String TAG = "MICROSOFT_LOGIN_FRAGMENT";
    private static final String EDGE_PACKAGE = "com.microsoft.emmx";
    private static final String AUTH_URL = "https://login.live.com/oauth20_authorize.srf" +
            "?client_id=00000000402b5328" +
            "&response_type=code" +
            "&scope=service%3A%3Auser.auth.xboxlive.com%3A%3AMBI_SSL" +
            "&redirect_url=https%3A%2F%2Flogin.live.com%2Foauth20_desktop.srf";

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        FrameLayout root = new FrameLayout(requireContext());
        TextView text = new TextView(requireContext());
        text.setText("Waiting for Microsoft login in the browser...");
        text.setGravity(Gravity.CENTER);
        root.addView(text, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));

        // Only open the browser on a fresh start, not when the fragment is recreated
        if (savedInstanceState == null) openBrowser();
        return root;
    }

    private void openBrowser() {
        Uri uri = Uri.parse(AUTH_URL);
        Intent intent = new Intent(Intent.ACTION_VIEW, uri);
        intent.addCategory(Intent.CATEGORY_BROWSABLE);
        intent.setPackage(EDGE_PACKAGE);
        try {
            startActivity(intent);
        } catch (ActivityNotFoundException e) {
            Log.w("MSAuthFragment", "Edge not available, using default browser", e);
            try {
                startActivity(new Intent(Intent.ACTION_VIEW, uri));
            } catch (ActivityNotFoundException e2) {
                Toast.makeText(requireContext(), "No browser found", Toast.LENGTH_LONG).show();
                requireActivity().onBackPressed();
            }
        }
    }

    /* Kept so LauncherActivity.onBackPressed() still compiles; there is no WebView history anymore */
    public boolean canGoBack() { return false; }
    public void goBack() { }
            }
