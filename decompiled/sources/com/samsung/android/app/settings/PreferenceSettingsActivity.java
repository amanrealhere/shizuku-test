package com.samsung.android.app.settings;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.SeslSwitchBar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.C0419a;
import androidx.fragment.app.C0421a1;
import androidx.fragment.app.C0445g1;
import androidx.fragment.app.Fragment;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.oneui.floatingactioncontainer.FloatingToolbarLayout;
import com.samsung.android.app.C2115b;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import java.util.WeakHashMap;
import p083d4.AbstractC3880h0;
import p083d4.AbstractC3898n0;
import p133f.C4451h;
import p312n1.C7441d;

/* JADX INFO: loaded from: classes.dex */
public class PreferenceSettingsActivity extends BaseScreenshotSettingsActivity {

    /* JADX INFO: renamed from: C2 */
    public static final /* synthetic */ int f9967C2 = 0;

    /* JADX INFO: renamed from: A2 */
    public FloatingToolbarLayout f9968A2;

    /* JADX INFO: renamed from: B2 */
    public final C4451h f9969B2 = (C4451h) m2984v(new C0421a1(2), new C7441d(5));

    /* JADX INFO: renamed from: w2 */
    public SeslSwitchBar f9970w2;

    /* JADX INFO: renamed from: x2 */
    public boolean f9971x2;

    /* JADX INFO: renamed from: y2 */
    public View f9972y2;

    /* JADX INFO: renamed from: z2 */
    public View f9973z2;

    /* JADX INFO: renamed from: L */
    public final void m5483L() {
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) findViewById(R.id.rootview);
        NestedScrollView nestedScrollView = (NestedScrollView) findViewById(R.id.nested_contents);
        this.f9972y2 = findViewById(R.id.left_view);
        this.f9973z2 = findViewById(R.id.right_view);
        this.f9968A2 = (FloatingToolbarLayout) findViewById(R.id.sesl_floating_toolbar_layout);
        this.f9972y2.setVisibility(8);
        this.f9973z2.setVisibility(8);
        C2115b c2115b = new C2115b(7, this, nestedScrollView);
        WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
        AbstractC3880h0.m11279i(coordinatorLayout, c2115b);
        nestedScrollView.seslSetFadingEdgeEnabled(true, true);
        nestedScrollView.seslSetFadingEdgeColor(getResources().getColor(R.color.settings_list_faded_edge_color, null));
        this.f9968A2.setNestedScrollView(nestedScrollView);
    }

    @Override // com.samsung.android.app.settings.BaseScreenshotSettingsActivity, p228j.AbstractActivityC5956p, p039c.AbstractActivityC1250l, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (!DeviceUtils.m6309d0(this)) {
            m5475H(getResources().getConfiguration().orientation);
        }
        m5483L();
    }

    @Override // com.samsung.android.app.settings.BaseScreenshotSettingsActivity, androidx.fragment.app.AbstractActivityC0464l0, p039c.AbstractActivityC1250l, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Fragment screenshotToolbarSettings;
        int i11;
        super.onCreate(bundle);
        setContentView(R.layout.settings_sub_layout);
        this.f9970w2 = (SeslSwitchBar) findViewById(R.id.switch_bar);
        getWindow().setFlags(512, 512);
        if (!DeviceUtils.m6309d0(this)) {
            m5475H(getResources().getConfiguration().orientation);
        }
        Intent intent = getIntent();
        String action = intent.getAction();
        this.f9971x2 = intent.getBooleanExtra("launched_from_settings", false);
        String stringExtra = intent.getStringExtra(":settings:fragment_args_key");
        if (TextUtils.isEmpty(action) && TextUtils.isEmpty(stringExtra)) {
            finish();
            return;
        }
        if ("key_screenshot_toolbar".equals(action) || "key_screenshot_toolbar".equals(stringExtra)) {
            screenshotToolbarSettings = new ScreenshotToolbarSettings();
            i11 = R.string.settings_show_toolbar_after_capturing;
        } else if ("key_permissions".equals(action) || "key_permissions".equals(stringExtra)) {
            screenshotToolbarSettings = new PermissionsSettings();
            getWindow().setNavigationBarColor(getColor(R.color.settings_page_background_color));
            i11 = R.string.permissions;
        } else {
            i11 = 0;
            screenshotToolbarSettings = null;
        }
        m5476I(this, getString(i11));
        if (screenshotToolbarSettings != null) {
            C0445g1 c0445g1M1360w = m1360w();
            c0445g1M1360w.getClass();
            C0419a c0419a = new C0419a(c0445g1M1360w);
            c0419a.m1257i(R.id.main_content, screenshotToolbarSettings, null);
            c0419a.m1253e();
        }
        m5483L();
        AppBarLayout appBarLayout = (AppBarLayout) findViewById(R.id.app_bar);
        if (isInMultiWindowMode()) {
            appBarLayout.m3623n(0.0f, true);
        } else {
            appBarLayout.m3623n(1.0f, false);
        }
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) throws Exception {
        if (menuItem.getItemId() != 16908332) {
            return true;
        }
        if (!this.f9971x2) {
            Intent intent = new Intent();
            intent.setClassName("com.samsung.android.app.smartcapture", "com.samsung.android.app.settings.SettingsActivity");
            this.f9969B2.mo1469a(intent);
        }
        finish();
        return true;
    }
}
