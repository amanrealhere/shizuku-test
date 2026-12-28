package com.sec.spac.shaded.google.protobuf;

import androidx.datastore.preferences.protobuf.C0351d0;
import androidx.datastore.preferences.protobuf.C0371k;

/* JADX INFO: renamed from: com.sec.spac.shaded.google.protobuf.d0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3439d0 implements InterfaceC3467k0 {

    /* JADX INFO: renamed from: b */
    public static final C3439d0 f19177b = new C3439d0(0);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19178a;

    public /* synthetic */ C3439d0(int i11) {
        this.f19178a = i11;
    }

    /* JADX INFO: renamed from: a */
    public static C3429a2 m10459a(Object obj) {
        AbstractC3455h0 abstractC3455h0 = (AbstractC3455h0) obj;
        C3429a2 c3429a2 = abstractC3455h0.unknownFields;
        if (c3429a2 != C3429a2.f19158f) {
            return c3429a2;
        }
        C3429a2 c3429a2M10435c = C3429a2.m10435c();
        abstractC3455h0.unknownFields = c3429a2M10435c;
        return c3429a2M10435c;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m10460b(int i11, C0371k c0371k, Object obj) throws C0351d0, C3499s0 {
        AbstractC3474m abstractC3474m = (AbstractC3474m) c0371k.f1678e;
        int i12 = c0371k.f1675b;
        int i13 = i12 >>> 3;
        int i14 = i12 & 7;
        if (i14 == 0) {
            c0371k.m1036K0(0);
            ((C3429a2) obj).m10438d(i13 << 3, Long.valueOf(abstractC3474m.mo10613q()));
            return true;
        }
        if (i14 == 1) {
            c0371k.m1036K0(1);
            ((C3429a2) obj).m10438d((i13 << 3) | 1, Long.valueOf(abstractC3474m.mo10610n()));
            return true;
        }
        if (i14 == 2) {
            ((C3429a2) obj).m10438d((i13 << 3) | 2, c0371k.m1094u());
            return true;
        }
        if (i14 != 3) {
            if (i14 == 4) {
                if (i11 != 0) {
                    return false;
                }
                throw new C3499s0("Protocol message end-group tag did not match expected tag.");
            }
            if (i14 != 5) {
                throw C3499s0.m10733c();
            }
            c0371k.m1036K0(5);
            ((C3429a2) obj).m10438d(5 | (i13 << 3), Integer.valueOf(abstractC3474m.mo10609m()));
            return true;
        }
        C3429a2 c3429a2M10435c = C3429a2.m10435c();
        int i15 = i13 << 3;
        int i16 = i15 | 4;
        int i17 = i11 + 1;
        if (i17 >= 100) {
            throw new C3499s0("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (c0371k.m1058c() != Integer.MAX_VALUE && m10460b(i17, c0371k, c3429a2M10435c)) {
        }
        if (i16 != c0371k.f1675b) {
            throw new C3499s0("Protocol message end-group tag did not match expected tag.");
        }
        if (c3429a2M10435c.f19163e) {
            c3429a2M10435c.f19163e = false;
        }
        ((C3429a2) obj).m10438d(i15 | 3, c3429a2M10435c);
        return true;
    }
}
