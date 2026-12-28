package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.h4 */
/* JADX INFO: loaded from: classes.dex */
public final class C1842h4 extends AbstractC1902m4 implements InterfaceC1988t6 {

    /* JADX INFO: renamed from: f */
    public static final C1830g4 f7612f = new C1830g4();

    /* JADX INFO: renamed from: c */
    public final C1958r0 f7613c;

    /* JADX INFO: renamed from: d */
    public final String f7614d;

    /* JADX INFO: renamed from: e */
    public final C1818f4 f7615e;

    public C1842h4(C1958r0 c1958r0, C1890l4 c1890l4, C1818f4 c1818f4) {
        this.f7817a = c1818f4;
        this.f7613c = c1958r0;
        this.f7615e = c1818f4;
        this.f7614d = c1818f4.f7564d + '.' + c1958r0.m4547N();
        c1890l4.f7788M.m584f(this);
    }

    @Override // com.google.protobuf.InterfaceC1988t6
    /* JADX INFO: renamed from: a */
    public final int mo3888a() {
        return this.f7613c.f8028e;
    }

    @Override // com.google.protobuf.AbstractC1902m4
    /* JADX INFO: renamed from: c */
    public final C1890l4 mo3898c() {
        return this.f7615e.f7565e;
    }

    @Override // com.google.protobuf.AbstractC1902m4
    /* JADX INFO: renamed from: d */
    public final String mo3899d() {
        return this.f7614d;
    }

    @Override // com.google.protobuf.AbstractC1902m4
    /* JADX INFO: renamed from: e */
    public final String mo3900e() {
        return this.f7613c.m4547N();
    }

    @Override // com.google.protobuf.AbstractC1902m4
    /* JADX INFO: renamed from: i */
    public final AbstractC1777c mo3901i() {
        return this.f7613c;
    }

    public final String toString() {
        return this.f7613c.m4547N();
    }

    public C1842h4(C1818f4 c1818f4, Integer num) {
        String str = "UNKNOWN_ENUM_VALUE_" + c1818f4.f7563c.m4241N() + "_" + num;
        C1946q0 c1946q0Mo3883d = C1958r0.f8024H.mo3883d();
        str.getClass();
        c1946q0Mo3883d.f7969f = str;
        c1946q0Mo3883d.f7968e |= 1;
        c1946q0Mo3883d.m4634Z();
        c1946q0Mo3883d.f7970s = num.intValue();
        c1946q0Mo3883d.f7968e |= 2;
        c1946q0Mo3883d.m4634Z();
        C1958r0 c1958r0Mo3855A = c1946q0Mo3883d.mo3855A();
        if (c1958r0Mo3855A.mo3882b()) {
            this.f7817a = c1818f4;
            this.f7613c = c1958r0Mo3855A;
            this.f7615e = c1818f4;
            this.f7614d = c1818f4.f7564d + '.' + c1958r0Mo3855A.m4547N();
            return;
        }
        throw AbstractC1752a.m3854N(c1958r0Mo3855A);
    }
}
