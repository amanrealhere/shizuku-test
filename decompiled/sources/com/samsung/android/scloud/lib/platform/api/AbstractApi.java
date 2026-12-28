package com.samsung.android.scloud.lib.platform.api;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import com.samsung.android.ocr.AbstractC2834b;

/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractApi {
    final String TAG;
    protected final Context context;

    public AbstractApi(Context context, String str) {
        this.context = context.getApplicationContext();
        this.TAG = str;
    }

    public Bundle call(String str, String str2, Bundle bundle) {
        try {
            LOG.m8514i(this.TAG, "Method : " + str + ", Argument : " + str2);
            return this.context.getContentResolver().call(ScpmApiContract.URI, str, str2, bundle);
        } catch (Throwable unused) {
            LOG.m8512e(this.TAG, "Unknown exception");
            return new Bundle();
        }
    }

    public ParcelFileDescriptor openFile(String str, String str2) {
        LOG.m8514i(this.TAG, AbstractC2834b.m8492i("openFile : ", str2));
        LOG.m8511d(this.TAG, AbstractC2834b.m8492i("token : ", str));
        try {
            return this.context.getContentResolver().openFileDescriptor(Uri.parse("content://com.samsung.android.scpm.policy/" + str + "/" + str2), "r");
        } catch (Throwable th2) {
            LOG.m8512e(this.TAG, "Unknown exception : " + th2.getMessage());
            return null;
        }
    }
}
