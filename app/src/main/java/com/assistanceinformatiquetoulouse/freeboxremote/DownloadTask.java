package com.assistanceinformatiquetoulouse.freeboxremote;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.widget.Toast;

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

// Class DownloadTask
public class DownloadTask {
    // Attributs privés
    private static final ExecutorService EXECUTOR = Executors.newSingleThreadExecutor();
    private final Context pContext;

    // Constructor
    public DownloadTask(Context a_context) {
        pContext = a_context;
    }

    public void execute(final String a_url) {
        EXECUTOR.execute(new Runnable() {
            @Override
            public void run() {
                if (!lireDonneesDepuisURL(a_url)) {
                    new Handler(Looper.getMainLooper()).post(new Runnable() {
                        @Override
                        public void run() {
                            Toast.makeText(pContext, "Impossible de se connecter à la freebox", Toast.LENGTH_LONG).show();
                        }
                    });
                }
            }
        });
    }

    // Méthode lireDonneesDepuisURL
    private boolean lireDonneesDepuisURL(String a_url) {
        InputStream lInputStream = null;
        HttpURLConnection lHttpURLConnection = null;
        try {
            lHttpURLConnection = (HttpURLConnection) new URL(a_url).openConnection();
            lHttpURLConnection.setConnectTimeout(5000);
            lHttpURLConnection.setReadTimeout(5000);
            lHttpURLConnection.connect();
            lInputStream = lHttpURLConnection.getInputStream();
            return(true);
        }
        catch(Exception e) {
            Log.d("Error downloading url", e.toString());
            return(false);
        }
        finally {
            if (lInputStream != null) {
                try {
                    lInputStream.close();
                }
                catch (IOException lException) {
                }
            }
            if (lHttpURLConnection != null) {
                lHttpURLConnection.disconnect();
            }
        }
    }
}