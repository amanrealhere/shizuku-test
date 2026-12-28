package w20;

import a30.AbstractC0084a;
import b50.AbstractC1064d;

/* JADX INFO: renamed from: w20.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C10926c extends AbstractC0084a {

    /* JADX INFO: renamed from: c */
    public final byte[] f43547c;

    /* JADX INFO: renamed from: d */
    public final byte[] f43548d;

    public C10926c(C10924a c10924a, byte[] bArr) {
        super((Object) c10924a, false);
        this.f43547c = AbstractC1064d.m2659t(0, 32, bArr);
        this.f43548d = AbstractC1064d.m2659t(32, bArr.length, bArr);
    }

    public C10926c(C10924a c10924a, byte[] bArr, byte[] bArr2) {
        super((Object) c10924a, false);
        this.f43547c = AbstractC1064d.m2647h(bArr);
        this.f43548d = AbstractC1064d.m2647h(bArr2);
    }
}
