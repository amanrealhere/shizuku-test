package com.samsung.android.app.smartcapture.smartselect.intentbuilder;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.smartselect.preview.GifPreviewActivity;

/* JADX INFO: loaded from: classes.dex */
public class GifIntentBuilder extends IntentBuilder {

    /* JADX INFO: renamed from: i */
    public Context f15835i;

    @Override // com.samsung.android.app.smartcapture.smartselect.intentbuilder.IntentBuilder
    /* JADX INFO: renamed from: a */
    public final Intent mo7657a(Intent intent, Bundle bundle) {
        Log.m6501a("GifIntentBuilder", "build");
        Intent intent2 = new Intent(this.f15835i, (Class<?>) GifPreviewActivity.class);
        intent2.putExtra("previewImageFilePath", this.f15842g);
        super.mo7657a(intent2, null);
        return intent2;
    }
}
