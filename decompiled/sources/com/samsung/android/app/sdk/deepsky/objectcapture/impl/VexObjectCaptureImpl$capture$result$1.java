package com.samsung.android.app.sdk.deepsky.objectcapture.impl;

import com.samsung.android.vexfwk.sdk.imgclipper.VexFwkImageClipper;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6403h;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
public /* synthetic */ class VexObjectCaptureImpl$capture$result$1 extends AbstractC6403h implements Function1 {
    public VexObjectCaptureImpl$capture$result$1(Object obj) {
        super(1, 0, VexObjectCaptureImpl.class, obj, "shouldDiscard", "shouldDiscard(Lcom/samsung/android/vexfwk/sdk/imgclipper/VexFwkImageClipper$ClipResult;)Z");
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(VexFwkImageClipper.ClipResult p3) {
        AbstractC6405j.m14278f(p3, "p0");
        return Boolean.valueOf(((VexObjectCaptureImpl) this.receiver).shouldDiscard(p3));
    }
}
