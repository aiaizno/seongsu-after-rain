package io.github.aiaizno.gangnamdrive;

import android.os.Bundle;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.activity.EdgeToEdge;
import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        try {
            WebView wv = this.bridge.getWebView();
            wv.clearCache(true);
            wv.getSettings().setCacheMode(WebSettings.LOAD_NO_CACHE);
            wv.reload();
        } catch (Exception e) { }
    }

    @Override
    public void onResume() {
        super.onResume();
        try { this.bridge.getWebView().getSettings().setCacheMode(WebSettings.LOAD_NO_CACHE); } catch (Exception e) { }
    }
}
