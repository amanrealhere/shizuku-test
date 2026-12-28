package com.samsung.android.app.settings;

import android.app.ActivityOptions;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import androidx.fragment.app.C0419a;
import androidx.fragment.app.C0445g1;
import com.google.android.material.appbar.AppBarLayout;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.analytics.SamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.settings.search.provider.SearchIndexablesContract;
import java.util.HashMap;
import java.util.WeakHashMap;
import p083d4.AbstractC3880h0;
import p083d4.AbstractC3898n0;
import p234j5.C6099a;

/* JADX INFO: loaded from: classes.dex */
public class SettingsActivity extends BaseScreenshotSettingsActivity {

    /* JADX INFO: renamed from: z2 */
    public static final /* synthetic */ int f10003z2 = 0;

    /* JADX INFO: renamed from: w2 */
    public View f10004w2;

    /* JADX INFO: renamed from: x2 */
    public View f10005x2;

    /* JADX INFO: renamed from: y2 */
    public SettingsFragment f10006y2;

    /* JADX INFO: renamed from: L */
    public final void m5491L() {
        View viewFindViewById = findViewById(R.id.contents);
        this.f10004w2 = findViewById(R.id.left_view);
        this.f10005x2 = findViewById(R.id.right_view);
        C6099a c6099a = new C6099a(9, this);
        WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
        AbstractC3880h0.m11279i(viewFindViewById, c6099a);
        m5478K();
    }

    @Override // com.samsung.android.app.settings.BaseScreenshotSettingsActivity, p228j.AbstractActivityC5956p, p039c.AbstractActivityC1250l, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m5491L();
        if (DeviceUtils.m6309d0(this)) {
            return;
        }
        m5475H(configuration.orientation);
    }

    @Override // com.samsung.android.app.settings.BaseScreenshotSettingsActivity, androidx.fragment.app.AbstractActivityC0464l0, p039c.AbstractActivityC1250l, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setFlags(512, 512);
        setContentView(R.layout.settings_main_layout);
        m5476I(this, getTitle().toString());
        this.f10006y2 = new SettingsFragment();
        m5491L();
        AppBarLayout appBarLayout = (AppBarLayout) findViewById(R.id.app_bar);
        if (isInMultiWindowMode()) {
            appBarLayout.m3623n(0.0f, true);
        } else {
            appBarLayout.m3623n(1.0f, false);
        }
        C0445g1 c0445g1M1360w = m1360w();
        c0445g1M1360w.getClass();
        C0419a c0419a = new C0419a(c0445g1M1360w);
        c0419a.m1257i(R.id.contents, this.f10006y2, "screenshot_fragment");
        c0419a.m1253e();
        HashMap map = SamsungAnalyticsUtils.f12841a;
        SmartCaptureSamsungAnalyticsUtils.m6200f("400");
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        if ("from_quick_panel".equals(getIntent().getStringExtra("key_from")) || SearchIndexablesContract.PROVIDER_INTERFACE.equals(getIntent().getAction())) {
            Intent intent = new Intent();
            intent.setClassName("com.android.settings", "com.android.settings.Settings$UsefulFeatureMainActivity");
            Bundle bundle = ActivityOptions.makeCustomAnimation(this, R.anim.sesl_hierarchy_up_enter, R.anim.sesl_hierarchy_up_exit).toBundle();
            bundle.putBoolean("android.activity.disableSplashScreen", true);
            startActivity(intent, bundle);
        }
        finish();
        return true;
    }

    @Override // p228j.AbstractActivityC5956p, androidx.fragment.app.AbstractActivityC0464l0, android.app.Activity
    public final void onStart() {
        super.onStart();
        if (DeviceUtils.m6309d0(this)) {
            return;
        }
        m5475H(getResources().getConfiguration().orientation);
    }
}
