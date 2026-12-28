package com.samsung.android.app.smartcapture.smartselect.intentbuilder;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.smartselect.preview.LassoPreviewActivity;

/* JADX INFO: loaded from: classes.dex */
public class LassoIntentBuilder extends IntentBuilder {

    /* JADX INFO: renamed from: i */
    public Context f15844i;

    /* JADX INFO: renamed from: j */
    public Bundle f15845j;

    @Override // com.samsung.android.app.smartcapture.smartselect.intentbuilder.IntentBuilder
    /* JADX INFO: renamed from: a */
    public final Intent mo7657a(Intent intent, Bundle bundle) {
        Log.m6501a("LassoIntentBuilder", "build");
        Intent intent2 = new Intent(this.f15844i, (Class<?>) LassoPreviewActivity.class);
        super.mo7657a(intent2, this.f15845j);
        return intent2;
    }
}
