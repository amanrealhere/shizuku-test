package com.samsung.android.app.sdk.deepsky.textextraction.util.sep;

import com.samsung.android.feature.SemFloatingFeature;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/util/sep/SemFloatingFeatureWrapper;", "", "<init>", "()V", "", "tag", "", "getBoolean", "(Ljava/lang/String;)Ljava/lang/Boolean;", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class SemFloatingFeatureWrapper {
    public static final SemFloatingFeatureWrapper INSTANCE = new SemFloatingFeatureWrapper();

    private SemFloatingFeatureWrapper() {
    }

    public final Boolean getBoolean(String tag) {
        AbstractC6405j.m14278f(tag, "tag");
        SemFloatingFeature semFloatingFeature = SemFloatingFeature.getInstance();
        if (semFloatingFeature != null) {
            return Boolean.valueOf(semFloatingFeature.getBoolean(tag));
        }
        return null;
    }
}
