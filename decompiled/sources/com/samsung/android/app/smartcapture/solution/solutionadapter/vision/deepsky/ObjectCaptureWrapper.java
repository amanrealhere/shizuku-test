package com.samsung.android.app.smartcapture.solution.solutionadapter.vision.deepsky;

import android.content.Context;
import com.samsung.android.app.sdk.deepsky.objectcapture.ObjectCaptureProvider;
import com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCapture;

/* JADX INFO: loaded from: classes.dex */
public class ObjectCaptureWrapper {

    /* JADX INFO: renamed from: a */
    public final ObjectCapture f17624a;

    public ObjectCaptureWrapper(Context context) {
        this.f17624a = ObjectCaptureProvider.getInstance(context);
    }
}
