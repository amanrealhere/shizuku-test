package com.samsung.android.motionphoto.utils.p066ex;

import com.samsung.android.sume.core.buffer.MediaBuffer;
import java.util.function.Function;

/* JADX INFO: renamed from: com.samsung.android.motionphoto.utils.ex.a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2831a implements Function {
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return (MediaBuffer) ((MediaBuffer) obj).copy();
    }
}
