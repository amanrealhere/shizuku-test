package com.samsung.android.app.smartcapture.screenshot.fragment;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.samsung.android.app.smartcapture.baseutil.log.Assert;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.screenshot.ScreenshotUiService;
import com.samsung.android.app.smartcapture.screenshot.ScrollCaptureBaseServiceFragment;

/* JADX INFO: loaded from: classes.dex */
public class ServiceFragmentGatewayActivity extends Activity {

    /* JADX INFO: renamed from: s */
    public static int f14902s;

    /* JADX INFO: renamed from: a */
    public int f14903a;

    /* JADX INFO: renamed from: e */
    public Intent f14907e;

    /* JADX INFO: renamed from: b */
    public int f14904b = -1;

    /* JADX INFO: renamed from: c */
    public int f14905c = 0;

    /* JADX INFO: renamed from: d */
    public boolean f14906d = false;

    /* JADX INFO: renamed from: f */
    public int f14908f = 0;

    /* JADX INFO: renamed from: a */
    public final ServiceFragment m7371a() {
        int i11 = this.f14904b;
        if (i11 < 0) {
            Log.m6502b("ServiceFragmentGatewayActivity", "getFragment : Fragment id is not present! : " + m7372b());
            return null;
        }
        ScreenshotUiService screenshotUiService = ScreenshotUiService.f14762X;
        if (screenshotUiService == null) {
            Log.m6502b("ServiceFragmentGatewayActivity", "getFragment : No UI service. " + m7372b());
            return null;
        }
        for (ServiceFragmentManager.FragmentItem fragmentItem : screenshotUiService.f14768c.f14909a) {
            Log.m6501a("ServiceFragmentManager", "fragmentItem : id=" + fragmentItem.f14911a.f14896d);
            ScrollCaptureBaseServiceFragment scrollCaptureBaseServiceFragment = fragmentItem.f14911a;
            if (scrollCaptureBaseServiceFragment.f14896d == i11) {
                return scrollCaptureBaseServiceFragment;
            }
        }
        Log.m6502b("ServiceFragmentManager", "getFragmentById : Could not find the fragment : id=" + i11);
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final String m7372b() {
        return "act=" + this.f14903a + ", frag=" + this.f14904b;
    }

    @Override // android.app.Activity
    public final void finish() {
        Log.m6501a("ServiceFragmentGatewayActivity", "finish : " + m7372b());
        overridePendingTransition(0, 0);
        super.finish();
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i11, int i12, Intent intent) {
        Log.m6501a("ServiceFragmentGatewayActivity", "onActivityResult : " + m7372b() + " code = " + i12);
        super.onActivityResult(i11, i12, intent);
        m7371a();
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        Log.m6501a("ServiceFragmentGatewayActivity", "onBackPressed : " + m7372b());
        super.onBackPressed();
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int i11 = f14902s;
        this.f14903a = i11;
        f14902s = i11 + 1;
        Intent intent = getIntent();
        if (intent == null) {
            Log.m6502b("ServiceFragmentGatewayActivity", "onCreate : Intent is null!");
            finish();
            return;
        }
        int intExtra = intent.getIntExtra("serviceFragmentId", -1);
        this.f14904b = intExtra;
        if (intExtra < 0) {
            Log.m6502b("ServiceFragmentGatewayActivity", "onCreate : No fragment id!");
        }
        Intent intent2 = (Intent) intent.getParcelableExtra("activityLaunchIntent");
        this.f14907e = intent2;
        if (intent2 == null) {
            Log.m6502b("ServiceFragmentGatewayActivity", "onCreate : No launch intent!");
            finish();
            return;
        }
        this.f14906d = intent.getBooleanExtra("isRequireResult", false);
        this.f14905c = intent.getIntExtra("activityRequestCode", 0);
        Log.m6501a("ServiceFragmentGatewayActivity", "onCreate : " + m7372b());
        if (bundle != null) {
            Log.m6502b("ServiceFragmentGatewayActivity", "onCreate : saved instance is present!");
            finish();
        }
        Log.m6501a("ServiceFragmentGatewayActivity", "onCreate : Launching activity..");
        if (this.f14906d) {
            startActivityForResult(this.f14907e, this.f14905c);
        } else {
            startActivity(this.f14907e);
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        Log.m6501a("ServiceFragmentGatewayActivity", "onDestroy : " + m7372b());
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onPause() {
        Log.m6501a("ServiceFragmentGatewayActivity", "onPause : " + m7372b());
        super.onPause();
    }

    @Override // android.app.Activity
    public final void onRestart() {
        super.onRestart();
        Log.m6501a("ServiceFragmentGatewayActivity", "onRestart : " + m7372b());
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        this.f14908f++;
        Log.m6501a("ServiceFragmentGatewayActivity", "onResume : " + m7372b() + " Count=" + this.f14908f);
        int i11 = this.f14908f;
        if (i11 == 1) {
            Log.m6501a("ServiceFragmentGatewayActivity", "onResume : First resume");
            ServiceFragment serviceFragmentM7371a = m7371a();
            if (serviceFragmentM7371a != null) {
                Assert.m6495c(serviceFragmentM7371a.f14894b);
                serviceFragmentM7371a.f14894b.setVisibility(8);
                return;
            }
            return;
        }
        if (i11 > 1) {
            Log.m6501a("ServiceFragmentGatewayActivity", "onResume : Returned from next activity");
            ServiceFragment serviceFragmentM7371a2 = m7371a();
            if (serviceFragmentM7371a2 != null) {
                Assert.m6495c(serviceFragmentM7371a2.f14894b);
                serviceFragmentM7371a2.f14894b.setVisibility(0);
            }
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        Log.m6501a("ServiceFragmentGatewayActivity", "onSaveInstanceState : " + m7372b());
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    public final void onStart() {
        super.onStart();
        Log.m6501a("ServiceFragmentGatewayActivity", "onStart : " + m7372b());
    }

    @Override // android.app.Activity
    public final void onStop() {
        Log.m6501a("ServiceFragmentGatewayActivity", "onStop : " + m7372b());
        super.onStop();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z9) {
        Log.m6501a("ServiceFragmentGatewayActivity", "onWindowFocusChanged : " + m7372b() + " hasFocus = " + z9);
        super.onWindowFocusChanged(z9);
    }
}
