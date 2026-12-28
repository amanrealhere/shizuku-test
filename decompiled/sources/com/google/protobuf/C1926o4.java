package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.o4 */
/* JADX INFO: loaded from: classes.dex */
public final class C1926o4 extends AbstractC1902m4 {

    /* JADX INFO: renamed from: H */
    public int f7892H;

    /* JADX INFO: renamed from: L */
    public C1878k4[] f7893L;

    /* JADX INFO: renamed from: c */
    public final int f7894c;

    /* JADX INFO: renamed from: d */
    public final C1781c3 f7895d;

    /* JADX INFO: renamed from: e */
    public final String f7896e;

    /* JADX INFO: renamed from: f */
    public final C1890l4 f7897f;

    /* JADX INFO: renamed from: s */
    public final C1757a4 f7898s;

    public C1926o4(C1781c3 c1781c3, C1890l4 c1890l4, C1757a4 c1757a4, int i11) {
        this.f7817a = c1757a4;
        this.f7895d = c1781c3;
        this.f7896e = AbstractC1950q4.m4488a(c1890l4, c1757a4, c1781c3.m3960N());
        this.f7897f = c1890l4;
        this.f7894c = i11;
        this.f7898s = c1757a4;
        this.f7892H = 0;
    }

    @Override // com.google.protobuf.AbstractC1902m4
    /* JADX INFO: renamed from: c */
    public final C1890l4 mo3898c() {
        return this.f7897f;
    }

    @Override // com.google.protobuf.AbstractC1902m4
    /* JADX INFO: renamed from: d */
    public final String mo3899d() {
        return this.f7896e;
    }

    @Override // com.google.protobuf.AbstractC1902m4
    /* JADX INFO: renamed from: e */
    public final String mo3900e() {
        return this.f7895d.m3960N();
    }

    @Override // com.google.protobuf.AbstractC1902m4
    /* JADX INFO: renamed from: i */
    public final AbstractC1777c mo3901i() {
        return this.f7895d;
    }
}
