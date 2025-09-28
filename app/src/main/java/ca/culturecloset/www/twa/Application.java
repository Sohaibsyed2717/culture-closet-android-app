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

import android.os.Bundle;
import androidx.multidex.MultiDexApplication;
// TODO: Enable when Firebase is properly configured
// import com.google.firebase.FirebaseApp;
// import com.google.firebase.crashlytics.FirebaseCrashlytics;
// import com.google.firebase.analytics.FirebaseAnalytics;

public class Application extends MultiDexApplication {

    // TODO: Enable when Firebase is properly configured
    // private FirebaseAnalytics mFirebaseAnalytics;

    @Override
    public void onCreate() {
        super.onCreate();
        
        // TODO: Enable when Firebase is properly configured
        // Initialize Firebase
        // FirebaseApp.initializeApp(this);
        
        // Initialize Firebase Analytics
        // mFirebaseAnalytics = FirebaseAnalytics.getInstance(this);
        
        // Enable Crashlytics collection
        // FirebaseCrashlytics.getInstance().setCrashlyticsCollectionEnabled(true);
        
        // Log app launch
        // logAppLaunch();
    }
    
    // TODO: Enable when Firebase is properly configured
    /*
    private void logAppLaunch() {
        if (mFirebaseAnalytics != null) {
            Bundle bundle = new Bundle();
            bundle.putString("app_type", "twa");
            bundle.putString("marketplace", "culture_closet");
            mFirebaseAnalytics.logEvent("app_launch", bundle);
        }
    }
    */
}
