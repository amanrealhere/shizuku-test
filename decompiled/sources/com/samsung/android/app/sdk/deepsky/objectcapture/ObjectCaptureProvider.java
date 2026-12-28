package com.samsung.android.app.sdk.deepsky.objectcapture;

import android.content.Context;
import com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCapture;
import com.samsung.android.app.sdk.deepsky.objectcapture.common.Rune;
import com.samsung.android.app.sdk.deepsky.objectcapture.impl.LegacyObjectCaptureFactory;
import com.samsung.android.app.sdk.deepsky.objectcapture.impl.VexObjectCaptureImpl;
import com.samsung.android.app.sdk.deepsky.objectcapture.logger.LibLogger;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/objectcapture/ObjectCaptureProvider;", "", "<init>", "()V", "TAG", "", "getInstance", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/base/ObjectCapture;", "context", "Landroid/content/Context;", "deepsky-sdk-objectcapture-9.5.9_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class ObjectCaptureProvider {
    public static final ObjectCaptureProvider INSTANCE = new ObjectCaptureProvider();
    private static final String TAG = "ObjectCaptureProvider";

    private ObjectCaptureProvider() {
    }

    public static final ObjectCapture getInstance(Context context) {
        AbstractC6405j.m14278f(context, "context");
        LibLogger.m5252i(TAG, "ObjectCapture initialized at " + context.getPackageName());
        if (!Rune.INSTANCE.getSUPPORT_VEX()) {
            return LegacyObjectCaptureFactory.INSTANCE.create(context);
        }
        LibLogger.m5252i(TAG, "initialize VexObjectCapture");
        return new VexObjectCaptureImpl();
    }
}
