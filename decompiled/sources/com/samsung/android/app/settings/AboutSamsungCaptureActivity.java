package com.samsung.android.app.settings;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.oneui.floatingactioncontainer.FloatingToolbarLayout;
import com.samsung.android.app.settings.updatechecker.CheckForUpdatesTask;
import com.samsung.android.app.settings.updatechecker.UpdatePackageInfo;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.p061vi.util.DimensionUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.reflections.MultiWindowManagerReflection;
import com.samsung.android.app.smartcapture.toolbar.view.SystemBarsPaddingLayout;
import com.samsung.android.lvmmanager.p065ai.direct.GcloudHttp;
import com.samsung.android.sdk.scs.p071ai.translation.C3058g;
import java.util.WeakHashMap;
import p083d4.AbstractC3880h0;
import p083d4.AbstractC3898n0;
import p104dv.AbstractC4040a;
import pg.ViewOnClickListenerC8224a;

/* JADX INFO: loaded from: classes.dex */
public class AboutSamsungCaptureActivity extends BaseScreenshotSettingsActivity {

    /* JADX INFO: renamed from: G2 */
    public static final /* synthetic */ int f9944G2 = 0;

    /* JADX INFO: renamed from: B2 */
    public CheckForUpdatesTask f9946B2;

    /* JADX INFO: renamed from: y2 */
    public AboutSamsungCaptureActivity f9953y2;

    /* JADX INFO: renamed from: w2 */
    public UpdatePackageInfo f9951w2 = null;

    /* JADX INFO: renamed from: x2 */
    public boolean f9952x2 = false;

    /* JADX INFO: renamed from: z2 */
    public TextView f9954z2 = null;

    /* JADX INFO: renamed from: A2 */
    public ProgressBar f9945A2 = null;

    /* JADX INFO: renamed from: C2 */
    public int f9947C2 = 0;

    /* JADX INFO: renamed from: D2 */
    public Toast f9948D2 = null;

    /* JADX INFO: renamed from: E2 */
    public String f9949E2 = "NONE";

    /* JADX INFO: renamed from: F2 */
    public final CheckForUpdatesTask.TaskListener f9950F2 = new CheckForUpdatesTask.TaskListener() { // from class: com.samsung.android.app.settings.AboutSamsungCaptureActivity.1
        @Override // com.samsung.android.app.settings.updatechecker.CheckForUpdatesTask.TaskListener
        /* JADX INFO: renamed from: c */
        public final void mo5466c() {
            AboutSamsungCaptureActivity aboutSamsungCaptureActivity = AboutSamsungCaptureActivity.this;
            aboutSamsungCaptureActivity.f9945A2.setVisibility(8);
            aboutSamsungCaptureActivity.f9954z2.setVisibility(0);
            aboutSamsungCaptureActivity.f9946B2.f10104e = null;
        }

        @Override // com.samsung.android.app.settings.updatechecker.CheckForUpdatesTask.TaskListener
        /* JADX INFO: renamed from: d */
        public final void mo5467d() {
            AboutSamsungCaptureActivity aboutSamsungCaptureActivity = AboutSamsungCaptureActivity.this;
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) aboutSamsungCaptureActivity.f9953y2.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                return;
            }
            aboutSamsungCaptureActivity.f9954z2.setVisibility(8);
            aboutSamsungCaptureActivity.f9945A2.setVisibility(0);
        }
    };

    /* JADX INFO: renamed from: L */
    public final void m5462L() {
        PackageInfo packageInfoM6308d = DeviceUtils.m6308d(this);
        if (packageInfoM6308d != null) {
            String str = packageInfoM6308d.versionName;
            if (!str.equals(this.f9951w2.f10114a)) {
                this.f9951w2.f10114a = str;
            }
        }
        ((TextView) findViewById(R.id.about_page_app_version)).setText(getResources().getString(R.string.about_page_version, this.f9951w2.f10114a));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0044  */
    /* JADX INFO: renamed from: M */
    public final void m5463M() {
        String string;
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        CollapsingToolbarLayout collapsingToolbarLayout = (CollapsingToolbarLayout) findViewById(R.id.collapsing_toolbar);
        toolbar.f1190R2 = 0;
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) findViewById(R.id.coordinator_layout);
        if (DeviceUtils.m6317h0(this)) {
            this.f9960u2.getClass();
            if (MultiWindowManagerReflection.m6580s()) {
                coordinatorLayout.setBackgroundColor(getResources().getColor(R.color.about_page_background_color));
                collapsingToolbarLayout.setBackgroundColor(getResources().getColor(R.color.about_page_background_color));
                toolbar.setBackgroundColor(getResources().getColor(R.color.about_page_background_color));
            } else {
                coordinatorLayout.setBackground(getDrawable(R.drawable.aboutpage_app_coordinator_layout));
                toolbar.setBackground(getDrawable(R.drawable.aboutpage_app_toolbar));
            }
        } else {
            coordinatorLayout.setBackgroundColor(getResources().getColor(R.color.about_page_background_color));
            collapsingToolbarLayout.setBackgroundColor(getResources().getColor(R.color.about_page_background_color));
            toolbar.setBackgroundColor(getResources().getColor(R.color.about_page_background_color));
        }
        m5473F();
        Intent intent = getIntent();
        int i11 = 1;
        int intExtra = intent != null ? intent.getIntExtra("result", 1) : 1;
        UpdatePackageInfo updatePackageInfo = new UpdatePackageInfo();
        this.f9951w2 = updatePackageInfo;
        PackageInfo packageInfoM6308d = DeviceUtils.m6308d(this);
        if (packageInfoM6308d != null) {
            string = packageInfoM6308d.versionName;
            if (string == null) {
                string = Integer.toString(packageInfoM6308d.versionCode);
            }
        } else {
            string = "N/A";
        }
        updatePackageInfo.f10114a = string;
        TextView textView = (TextView) findViewById(R.id.about_page_app_name);
        if (this.f9952x2) {
            textView.setText(R.string.ai_drawing_app_name_sketch_to_image);
        } else {
            textView.setText(R.string.samsung_capture);
        }
        Button button = (Button) findViewById(R.id.about_page_update_button);
        button.setBackground(getResources().getDrawable(R.drawable.aboutpage_round_button_background, null));
        this.f9954z2 = (TextView) findViewById(R.id.about_page_app_version_state);
        int i12 = 2;
        if (intExtra == 0) {
            button.setVisibility(0);
            this.f9954z2.setText(getString(R.string.about_page_dialog_message_new_version_available));
        } else if (intExtra == 1 || intExtra == 2) {
            button.setVisibility(8);
            this.f9954z2.setText(getString(R.string.about_page_dialog_message_latest_version));
        }
        button.setOnClickListener(new ViewOnClickListenerC8224a(this, i11));
        Point pointM6350y = DeviceUtils.m6350y(this);
        int i13 = 200;
        if (!DeviceUtils.m6307c0(this)) {
            int i14 = pointM6350y.x;
            int i15 = DimensionUtils.f12663a;
            int iM11465b = (int) (((double) (AbstractC4040a.m11465b(i14 / Resources.getSystem().getDisplayMetrics().density) - 10)) * 0.6d);
            if (iM11465b > 200) {
                i13 = iM11465b;
            }
        }
        Button button2 = (Button) findViewById(R.id.about_page_link_open_source_license);
        if (button2 != null) {
            ViewGroup.LayoutParams layoutParams = button2.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = (int) (i13 * Resources.getSystem().getDisplayMetrics().density);
                button2.setLayoutParams(layoutParams);
            }
            button2.setText(getResources().getString(R.string.about_page_link_open_source_license));
            button2.setOnClickListener(new ViewOnClickListenerC8224a(this, i12));
        }
        if (this.f9952x2) {
            return;
        }
        Button button3 = (Button) findViewById(R.id.about_page_disclaimer);
        ViewGroup.LayoutParams layoutParams2 = button3.getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.width = (int) (i13 * Resources.getSystem().getDisplayMetrics().density);
            button3.setLayoutParams(layoutParams2);
        }
        button3.setText(getResources().getString(R.string.about_page_disclaimer));
        button3.setVisibility(0);
        button3.setOnClickListener(new ViewOnClickListenerC8224a(this, 3));
    }

    /* JADX INFO: renamed from: N */
    public final void m5464N() {
        CheckForUpdatesTask checkForUpdatesTask = new CheckForUpdatesTask(this);
        this.f9946B2 = checkForUpdatesTask;
        checkForUpdatesTask.f10103d = this.f9949E2;
        checkForUpdatesTask.f10104e = this.f9950F2;
        checkForUpdatesTask.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0034  */
    /* JADX INFO: renamed from: O */
    public final void m5465O() {
        int color;
        SystemBarsPaddingLayout systemBarsPaddingLayout = (SystemBarsPaddingLayout) findViewById(R.id.system_bars_padding);
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) findViewById(R.id.coordinator_layout);
        FloatingToolbarLayout floatingToolbarLayout = (FloatingToolbarLayout) findViewById(R.id.sesl_floating_toolbar_layout);
        if (DeviceUtils.m6317h0(this)) {
            this.f9960u2.getClass();
            if (MultiWindowManagerReflection.m6580s()) {
                color = getColor(R.color.about_page_background_color);
            } else {
                color = getColor(R.color.settings_default_bg_color);
            }
        } else {
            color = getColor(R.color.about_page_background_color);
        }
        systemBarsPaddingLayout.setSystemBarColor(color);
        C3058g c3058g = new C3058g(this, coordinatorLayout, floatingToolbarLayout, 5);
        WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
        AbstractC3880h0.m11279i(systemBarsPaddingLayout, c3058g);
    }

    @Override // androidx.fragment.app.AbstractActivityC0464l0, p039c.AbstractActivityC1250l, android.app.Activity
    public final void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 != 2001) {
            return;
        }
        if (i12 != -1) {
            this.f9949E2 = GcloudHttp.FAIL_DESC;
            Log.m6504d("AboutSamsungCapture", "onActivityResult cc: " + this.f9949E2 + " (resultCode=" + i12 + ")");
            m5464N();
            return;
        }
        String stringExtra = intent != null ? intent.getStringExtra("cc") : null;
        if (TextUtils.isEmpty(stringExtra)) {
            this.f9949E2 = GcloudHttp.FAIL_DESC;
        } else {
            this.f9949E2 = stringExtra;
        }
        Log.m6504d("AboutSamsungCapture", "onActivityResult cc: " + this.f9949E2);
        m5464N();
    }

    @Override // com.samsung.android.app.settings.BaseScreenshotSettingsActivity, p228j.AbstractActivityC5956p, p039c.AbstractActivityC1250l, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        setContentView(R.layout.about_samsung_capture_layout);
        m5476I(this, "");
        m5463M();
        m5462L();
        if (!DeviceUtils.m6309d0(this)) {
            m5475H(configuration.orientation);
        }
        m5478K();
        m5465O();
        super.onConfigurationChanged(configuration);
    }

    @Override // com.samsung.android.app.settings.BaseScreenshotSettingsActivity, androidx.fragment.app.AbstractActivityC0464l0, p039c.AbstractActivityC1250l, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Account[] accountsByType;
        if (DeviceUtils.m6317h0(this)) {
            setTheme(R.style.AboutPageThemeTablet);
        } else {
            setTheme(R.style.AboutPageTheme);
        }
        super.onCreate(bundle);
        if (!DeviceUtils.m6309d0(this)) {
            m5475H(getResources().getConfiguration().orientation);
        }
        getWindow().setFlags(512, 512);
        this.f9960u2 = new MultiWindowManagerReflection();
        this.f9953y2 = this;
        setContentView(R.layout.about_samsung_capture_layout);
        this.f9952x2 = getIntent().getBooleanExtra("APP_NAME_CHANGE_REQUEST", false);
        m5476I(this, "");
        this.f9951w2 = new UpdatePackageInfo();
        this.f9945A2 = (ProgressBar) findViewById(R.id.check_for_updates_progress_bar);
        this.f9954z2 = (TextView) findViewById(R.id.about_page_app_version_state);
        findViewById(R.id.about_page_app_version).setOnClickListener(new ViewOnClickListenerC8224a(this, 0));
        m5463M();
        if (!"samsung".equalsIgnoreCase(Build.MANUFACTURER) || (accountsByType = AccountManager.get(this).getAccountsByType("com.osp.app.signin")) == null || accountsByType.length <= 0) {
            this.f9949E2 = "NONE";
            m5464N();
        } else {
            Intent intent = new Intent("com.msc.action.samsungaccount.REQUEST_ACCESSTOKEN");
            intent.putExtra("client_id", "rztysiq7d3");
            intent.putExtra("additional", new String[]{"cc"});
            try {
                startActivityForResult(intent, 2001);
            } catch (ActivityNotFoundException e2) {
                Log.m6502b("AboutSamsungCapture", "Failed to request SA access token: " + e2);
                this.f9949E2 = GcloudHttp.FAIL_DESC;
                m5464N();
            }
        }
        m5478K();
        m5465O();
    }

    @Override // p039c.AbstractActivityC1250l, android.app.Activity, android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i11, Menu menu) {
        getMenuInflater().inflate(R.menu.aboutpage_menu, menu);
        return true;
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == 16908332) {
            onBackPressed();
        } else if (itemId == R.id.menu_info) {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.fromParts("package", getPackageName(), null));
            intent.setFlags(8388608);
            try {
                startActivity(intent);
            } catch (ActivityNotFoundException e2) {
                Log.m6502b("AboutSamsungCapture", " Start samsung capture app info : e=" + e2);
            }
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // androidx.fragment.app.AbstractActivityC0464l0, android.app.Activity
    public final void onResume() {
        m5462L();
        super.onResume();
    }
}
