package com.samsung.android.sdk.scs.p071ai.extension.lts;

import java.util.function.Predicate;

/* JADX INFO: renamed from: com.samsung.android.sdk.scs.ai.extension.lts.a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2984a implements Predicate {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18341a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f18342b;

    public /* synthetic */ C2984a(int i11, int i12) {
        this.f18341a = i12;
        this.f18342b = i11;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i11 = this.f18341a;
        int i12 = this.f18342b;
        String str = (String) obj;
        switch (i11) {
            case 0:
                return LineChunkStrategy.lambda$canHandle$0(i12, str);
            case 1:
                return ParagraphChunkStrategy.lambda$canHandle$0(i12, str);
            default:
                return SentenceChunkStrategy.lambda$canHandle$0(i12, str);
        }
    }
}
