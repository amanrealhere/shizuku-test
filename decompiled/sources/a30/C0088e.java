package a30;

import p474u9.AbstractC10177l0;

/* JADX INFO: renamed from: a30.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C0088e {

    /* JADX INFO: renamed from: a */
    public final int f232a;

    /* JADX INFO: renamed from: b */
    public final int f233b;

    public /* synthetic */ C0088e(int i11, int i12) {
        this.f232a = i11;
        this.f233b = i12;
    }

    public C0088e(int i11, int i12, int i13) {
        int i14 = (i13 * 64) / 8;
        int i15 = (((i12 * i11) * 8) / 8) + 16;
        this.f233b = i15;
        this.f232a = AbstractC10177l0.m19434B(i11, 16, i14, i15 + i14);
    }
}
