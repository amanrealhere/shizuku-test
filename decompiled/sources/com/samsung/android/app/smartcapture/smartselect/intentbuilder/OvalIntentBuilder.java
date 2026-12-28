package com.samsung.android.app.smartcapture.smartselect.intentbuilder;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.smartselect.preview.OvalPreviewActivity;

/* JADX INFO: loaded from: classes.dex */
public class OvalIntentBuilder extends IntentBuilder {

    /* JADX INFO: renamed from: i */
    public final Context f15846i;

    /* JADX INFO: renamed from: j */
    public final Bundle f15847j;

    public OvalIntentBuilder(Context context, Bundle bundle) {
        this.f15846i = context;
        this.f15847j = bundle;
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.intentbuilder.IntentBuilder
    /* JADX INFO: renamed from: a */
    public final Intent mo7657a(Intent intent, Bundle bundle) {
        Log.m6501a("OvalIntentBuilder", "build");
        Intent intent2 = new Intent(this.f15846i, (Class<?>) OvalPreviewActivity.class);
        super.mo7657a(intent2, this.f15847j);
        return intent2;
    }
}
