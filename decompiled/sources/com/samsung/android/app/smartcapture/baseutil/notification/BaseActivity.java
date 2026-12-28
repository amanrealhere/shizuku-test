package com.samsung.android.app.smartcapture.baseutil.notification;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.file.FileUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;

/* JADX INFO: loaded from: classes.dex */
abstract class BaseActivity extends Activity {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ int f13272f = 0;

    /* JADX INFO: renamed from: a */
    public int f13273a;

    /* JADX INFO: renamed from: b */
    public Uri f13274b;

    /* JADX INFO: renamed from: c */
    public String f13275c;

    /* JADX INFO: renamed from: d */
    public String f13276d;

    /* JADX INFO: renamed from: e */
    public final Handler f13277e = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: a */
    public abstract void mo6541a();

    /* JADX INFO: renamed from: b */
    public final void m6542b() {
        Toast.makeText(this, R.string.no_such_item, 0).show();
        BaseNotification.m6546b(this);
        finish();
    }

    /* JADX INFO: renamed from: c */
    public abstract String mo6543c();

    /* JADX INFO: renamed from: d */
    public abstract void mo6544d();

    @Override // android.app.Activity
    public final void onActivityResult(int i11, int i12, Intent intent) {
        Log.m6501a(mo6543c(), "onActivityResult() resultCode = " + i12);
        super.onActivityResult(i11, i12, intent);
        if (i11 != 1) {
            return;
        }
        if (i12 == -1) {
            mo6541a();
        } else if (i12 == 0) {
            finish();
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        String str;
        super.onCreate(bundle);
        Log.m6501a(mo6543c(), "onCreate()");
        requestWindowFeature(1);
        Intent intent = getIntent();
        this.f13273a = intent.getIntExtra("originId", -1);
        this.f13274b = (Uri) intent.getParcelableExtra("uri");
        this.f13275c = intent.getStringExtra("AbsolutePath");
        this.f13276d = intent.getStringExtra("mimeType");
        mo6544d();
        if (this.f13274b == null || (str = this.f13275c) == null) {
            Log.m6501a(mo6543c(), "onCreate() mImageUri : " + this.f13274b + ", mImagePath : " + this.f13275c);
            m6542b();
            return;
        }
        if (FileUtils.m6414p(str)) {
            new Thread(new RunnableC2348a(this, 0)).start();
            return;
        }
        Log.m6501a(mo6543c(), "onCreate() " + this.f13275c + " is not exist.");
        m6542b();
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        this.f13277e.removeCallbacksAndMessages(null);
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onStart() {
        super.onStart();
        setVisible(true);
    }
}
