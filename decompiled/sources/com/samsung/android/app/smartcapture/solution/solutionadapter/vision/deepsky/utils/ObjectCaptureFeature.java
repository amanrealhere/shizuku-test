package com.samsung.android.app.smartcapture.solution.solutionadapter.vision.deepsky.utils;

import android.content.Context;
import com.samsung.android.app.sdk.deepsky.objectcapture.ObjectCaptureProvider;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;

/* JADX INFO: loaded from: classes.dex */
public abstract class ObjectCaptureFeature {
    /* JADX INFO: renamed from: a */
    public static boolean m8288a(Context context) {
        if (!ObjectCaptureProvider.getInstance(context).isObjectCaptureSupported()) {
            return false;
        }
        Rune.f13043a.getClass();
        return Rune.m6391j();
    }
}
