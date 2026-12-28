package com.samsung.android.app.smartcapture.smartselect.gif;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/smartselect/gif/LegacySmartSelectGifManager;", "Lcom/samsung/android/app/smartcapture/smartselect/gif/AbstractSmartSelectGifManager;", "smartselect_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class LegacySmartSelectGifManager extends AbstractSmartSelectGifManager {

    /* JADX INFO: renamed from: a */
    public final int f15834a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LegacySmartSelectGifManager(Context context) {
        super(context);
        AbstractC6405j.m14278f(context, "context");
        this.f15834a = 15;
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.gif.AbstractSmartSelectGifManager
    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getF15834a() {
        return this.f15834a;
    }
}
