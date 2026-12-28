package com.samsung.android.app.smartcapture.smartselect.intentbuilder;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.smartselect.preview.RectanglePreviewActivity;

/* JADX INFO: loaded from: classes.dex */
public class RectangleIntentBuilder extends IntentBuilder {

    /* JADX INFO: renamed from: i */
    public final Context f15849i;

    /* JADX INFO: renamed from: j */
    public final Bundle f15850j;

    public RectangleIntentBuilder(Context context, Bundle bundle) {
        this.f15849i = context;
        this.f15850j = bundle;
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.intentbuilder.IntentBuilder
    /* JADX INFO: renamed from: a */
    public final Intent mo7657a(Intent intent, Bundle bundle) {
        Log.m6501a("RectangleIntentBuilder", "build");
        Intent intent2 = new Intent(this.f15849i, (Class<?>) RectanglePreviewActivity.class);
        super.mo7657a(intent2, this.f15850j);
        return intent2;
    }
}
