/*
 * Copyright 2020 Google Inc.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package ca.culturecloset.www.twa;

import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
// TODO: Enable when Firebase is properly configured
// import com.google.firebase.analytics.FirebaseAnalytics;
// import com.google.firebase.crashlytics.FirebaseCrashlytics;

public class LauncherActivity
        extends com.google.androidbrowserhelper.trusted.LauncherActivity {
    
    // TODO: Enable when Firebase is properly configured
    // private FirebaseAnalytics mFirebaseAnalytics;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // Initialize Firebase Analytics
        // mFirebaseAnalytics = FirebaseAnalytics.getInstance(this);
        
        // Setting an orientation crashes the app due to the transparent background on Android 8.0
        // Oreo and below. We only set the orientation on Oreo and above. This only affects the
        // splash screen and Chrome will still respect the orientation.
        // See https://github.com/GoogleChromeLabs/bubblewrap/issues/496 for details.
        if (Build.VERSION.SDK_INT > Build.VERSION_CODES.O) {
            setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
        } else {
            setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED);
        }
        
        // Track app launch
        // trackAppLaunch(); // TODO: Enable when Firebase is configured
    }

    @Override
    protected Uri getLaunchingUrl() {
        // Get the original launch Url.
        Uri uri = super.getLaunchingUrl();
        
        // Track the launch URL
        // trackLaunchUrl(uri); // TODO: Enable when Firebase is configured
        
        return uri;
    }
    
    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        
        // Track when app is opened from deep link or shortcut
        if (intent != null && intent.getData() != null) {
            // trackDeepLink(intent.getData()); // TODO: Enable when Firebase is configured
        }
    }
    
    // TODO: Enable when Firebase is properly configured
    /*
    private void trackAppLaunch() {
        try {
            Bundle bundle = new Bundle();
            bundle.putString("launch_type", "twa_launcher");
            bundle.putString("device_type", Build.MODEL);
            bundle.putString("android_version", Build.VERSION.RELEASE);
            
            if (mFirebaseAnalytics != null) {
                mFirebaseAnalytics.logEvent("twa_launch", bundle);
            }
        } catch (Exception e) {
            FirebaseCrashlytics.getInstance().recordException(e);
        }
    }
    
    private void trackLaunchUrl(Uri uri) {
        try {
            if (uri != null && mFirebaseAnalytics != null) {
                Bundle bundle = new Bundle();
                bundle.putString("launch_url", uri.toString());
                bundle.putString("host", uri.getHost());
                bundle.putString("path", uri.getPath());
                
                mFirebaseAnalytics.logEvent("twa_url_launch", bundle);
            }
        } catch (Exception e) {
            FirebaseCrashlytics.getInstance().recordException(e);
        }
    }
    
    private void trackDeepLink(Uri uri) {
        try {
            if (mFirebaseAnalytics != null) {
                Bundle bundle = new Bundle();
                bundle.putString("deep_link_url", uri.toString());
                bundle.putString("source", "deep_link");
                
                mFirebaseAnalytics.logEvent("deep_link_opened", bundle);
            }
        } catch (Exception e) {
            FirebaseCrashlytics.getInstance().recordException(e);
        }
    }
    */
}
