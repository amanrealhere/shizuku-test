package com.samsung.android.app.smartcapture.baseutil.notification;

import android.database.Cursor;
import android.database.SQLException;
import android.net.Uri;
import com.samsung.android.app.smartcapture.baseutil.file.MediaUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;

/* JADX INFO: renamed from: com.samsung.android.app.smartcapture.baseutil.notification.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2348a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13307a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BaseActivity f13308b;

    public /* synthetic */ RunnableC2348a(BaseActivity baseActivity, int i11) {
        this.f13307a = i11;
        this.f13308b = baseActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i11 = this.f13307a;
        BaseActivity baseActivity = this.f13308b;
        switch (i11) {
            case 0:
                int i12 = BaseActivity.f13272f;
                try {
                    Cursor cursorQuery = baseActivity.getApplicationContext().getContentResolver().query(baseActivity.f13274b, new String[]{"_id"}, null, null, null);
                    int i13 = 1;
                    if (cursorQuery != null) {
                        try {
                            if (cursorQuery.getCount() < 1) {
                                Uri uriM6432b = MediaUtils.m6432b(baseActivity, baseActivity.f13275c);
                                baseActivity.f13274b = uriM6432b;
                                if (uriM6432b == null) {
                                    Log.m6502b(baseActivity.mo6543c(), "onCreate() : mImageUri is null");
                                    baseActivity.m6542b();
                                    cursorQuery.close();
                                    return;
                                }
                            }
                        } catch (Throwable th2) {
                            try {
                                cursorQuery.close();
                                throw th2;
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                                throw th2;
                            }
                        }
                    }
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    String str = baseActivity.f13276d;
                    if (str == null || str.isEmpty()) {
                        baseActivity.f13276d = MediaUtils.m6431a(baseActivity.f13275c);
                        Log.m6501a(baseActivity.mo6543c(), "onCreate() get mMimeType : " + baseActivity.f13276d);
                    }
                    if (baseActivity.f13276d != null) {
                        baseActivity.f13277e.post(new RunnableC2348a(baseActivity, i13));
                        return;
                    } else {
                        Log.m6502b(baseActivity.mo6543c(), "onCreate() : mMimeType is null");
                        baseActivity.m6542b();
                        return;
                    }
                } catch (SQLException e2) {
                    Log.m6502b(baseActivity.mo6543c(), "onCreate() : Exception : " + e2);
                    baseActivity.m6542b();
                    return;
                }
            default:
                baseActivity.mo6541a();
                return;
        }
    }
}
