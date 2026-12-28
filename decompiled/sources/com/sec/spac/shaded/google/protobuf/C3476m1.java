package com.sec.spac.shaded.google.protobuf;

/* JADX INFO: renamed from: com.sec.spac.shaded.google.protobuf.m1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3476m1 {

    /* JADX INFO: renamed from: a */
    public final AbstractC3426a f19247a;

    /* JADX INFO: renamed from: b */
    public final String f19248b;

    /* JADX INFO: renamed from: c */
    public final Object[] f19249c;

    /* JADX INFO: renamed from: d */
    public final int f19250d;

    public C3476m1(AbstractC3426a abstractC3426a, String str, Object[] objArr) {
        this.f19247a = abstractC3426a;
        this.f19248b = str;
        this.f19249c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f19250d = cCharAt;
            return;
        }
        int i11 = cCharAt & 8191;
        int i12 = 13;
        int i13 = 1;
        while (true) {
            int i14 = i13 + 1;
            char cCharAt2 = str.charAt(i13);
            if (cCharAt2 < 55296) {
                this.f19250d = i11 | (cCharAt2 << i12);
                return;
            } else {
                i11 |= (cCharAt2 & 8191) << i12;
                i12 += 13;
                i13 = i14;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final EnumC3464j1 m10644a() {
        int i11 = this.f19250d;
        if ((i11 & 1) != 0) {
            return EnumC3464j1.PROTO2;
        }
        return (i11 & 4) == 4 ? EnumC3464j1.EDITIONS : EnumC3464j1.PROTO3;
    }
}
