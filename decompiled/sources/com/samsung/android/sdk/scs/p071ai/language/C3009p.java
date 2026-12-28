package com.samsung.android.sdk.scs.p071ai.language;

import java.util.function.Consumer;
import p610zc.C13113q;

/* JADX INFO: renamed from: com.samsung.android.sdk.scs.ai.language.p */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3009p implements Consumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18388a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C13113q f18389b;

    public /* synthetic */ C3009p(C13113q c13113q, int i11) {
        this.f18388a = i11;
        this.f18389b = c13113q;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i11 = this.f18388a;
        C13113q c13113q = this.f18389b;
        String str = (String) obj;
        switch (i11) {
            case 0:
                c13113q.m22593y("detail", str);
                break;
            case 1:
                c13113q.m22593y("detail", str);
                break;
            case 2:
                c13113q.m22593y("format", str);
                break;
            default:
                c13113q.m22593y("name", str);
                break;
        }
    }
}
