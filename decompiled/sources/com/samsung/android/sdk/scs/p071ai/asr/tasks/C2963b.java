package com.samsung.android.sdk.scs.p071ai.asr.tasks;

import com.samsung.android.sdk.scs.p071ai.asr.DictationType;
import java.io.InputStream;
import java.util.function.Function;

/* JADX INFO: renamed from: com.samsung.android.sdk.scs.ai.asr.tasks.b */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2963b implements Function {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18319a;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int iOrdinal;
        switch (this.f18319a) {
            case 0:
                iOrdinal = ((DictationType) obj).ordinal();
                break;
            case 1:
                iOrdinal = ((InputStream) obj).hashCode();
                break;
            default:
                iOrdinal = ((String) obj).length();
                break;
        }
        return Integer.valueOf(iOrdinal);
    }
}
