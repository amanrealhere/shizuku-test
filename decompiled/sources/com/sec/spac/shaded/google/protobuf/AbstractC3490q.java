package com.sec.spac.shaded.google.protobuf;

import p115e8.C4206c;

/* JADX INFO: renamed from: com.sec.spac.shaded.google.protobuf.q */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3490q {

    /* JADX INFO: renamed from: a */
    public C4206c f19264a;

    /* JADX INFO: renamed from: b */
    public static int m10717b(int i11, AbstractC3458i abstractC3458i) {
        int iM10720e = m10720e(i11);
        int size = abstractC3458i.size();
        return m10721f(size) + size + iM10720e;
    }

    /* JADX INFO: renamed from: c */
    public static int m10718c(int i11) {
        return m10721f((i11 >> 31) ^ (i11 << 1));
    }

    /* JADX INFO: renamed from: d */
    public static int m10719d(long j11) {
        return m10722g((j11 >> 63) ^ (j11 << 1));
    }

    /* JADX INFO: renamed from: e */
    public static int m10720e(int i11) {
        return m10721f(i11 << 3);
    }

    /* JADX INFO: renamed from: f */
    public static int m10721f(int i11) {
        return (352 - (Integer.numberOfLeadingZeros(i11) * 9)) >>> 6;
    }

    /* JADX INFO: renamed from: g */
    public static int m10722g(long j11) {
        return (640 - (Long.numberOfLeadingZeros(j11) * 9)) >>> 6;
    }

    /* JADX INFO: renamed from: A */
    public abstract void mo10659A(int i11, long j11);

    /* JADX INFO: renamed from: B */
    public abstract void mo10660B(long j11);

    /* JADX INFO: renamed from: a */
    public final void m10723a() {
        if (mo10662h() > 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
        if (mo10662h() < 0) {
            throw new IllegalStateException("Wrote more data than expected.");
        }
    }

    /* JADX INFO: renamed from: h */
    public abstract int mo10662h();

    /* JADX INFO: renamed from: i */
    public abstract void mo10663i(byte b9);

    /* JADX INFO: renamed from: j */
    public abstract void mo10664j(int i11, boolean z9);

    /* JADX INFO: renamed from: k */
    public abstract void mo10665k(int i11, byte[] bArr);

    /* JADX INFO: renamed from: l */
    public abstract void mo10666l(int i11, AbstractC3458i abstractC3458i);

    /* JADX INFO: renamed from: m */
    public abstract void mo10667m(AbstractC3458i abstractC3458i);

    /* JADX INFO: renamed from: n */
    public abstract void mo10668n(int i11, int i12);

    /* JADX INFO: renamed from: o */
    public abstract void mo10669o(int i11);

    /* JADX INFO: renamed from: p */
    public abstract void mo10670p(int i11, long j11);

    /* JADX INFO: renamed from: q */
    public abstract void mo10671q(long j11);

    /* JADX INFO: renamed from: r */
    public abstract void mo10672r(int i11, int i12);

    /* JADX INFO: renamed from: s */
    public abstract void mo10673s(int i11);

    /* JADX INFO: renamed from: t */
    public abstract void mo10674t(int i11, int i12, byte[] bArr);

    /* JADX INFO: renamed from: u */
    public abstract void mo10675u(AbstractC3426a abstractC3426a);

    /* JADX INFO: renamed from: v */
    public abstract void mo10676v(int i11, String str);

    /* JADX INFO: renamed from: w */
    public abstract void mo10677w(String str);

    /* JADX INFO: renamed from: x */
    public abstract void mo10678x(int i11, int i12);

    /* JADX INFO: renamed from: y */
    public abstract void mo10679y(int i11, int i12);

    /* JADX INFO: renamed from: z */
    public abstract void mo10680z(int i11);
}
