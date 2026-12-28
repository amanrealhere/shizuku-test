package o30;

import b50.AbstractC1064d;
import c10.AbstractC1333b;

/* JADX INFO: renamed from: o30.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C7793c extends AbstractC1333b {

    /* JADX INFO: renamed from: b */
    public final C7791a f32585b;

    /* JADX INFO: renamed from: c */
    public final byte[] f32586c;

    /* JADX INFO: renamed from: d */
    public final byte[] f32587d;

    public C7793c(C7791a c7791a, byte[] bArr) {
        super(false);
        int i11 = c7791a.f32578g;
        if (bArr.length != (c7791a.f32574c - c7791a.f32575d) + i11) {
            throw new IllegalArgumentException("encoded length mismatch");
        }
        this.f32585b = c7791a;
        this.f32586c = AbstractC1064d.m2659t(0, i11, bArr);
        this.f32587d = AbstractC1064d.m2659t(i11, bArr.length, bArr);
    }
}
