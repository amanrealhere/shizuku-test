package com.google.protobuf;

import androidx.datastore.preferences.protobuf.C0371k;

/* JADX INFO: renamed from: com.google.protobuf.w9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2027w9 {
    /* JADX INFO: renamed from: a */
    public abstract C1788ca mo3993a(Object obj);

    /* JADX INFO: renamed from: b */
    public final boolean m4724b(int i11, C0371k c0371k, Object obj) throws C1760a7 {
        int iM1064f = c0371k.m1064f();
        int i12 = iM1064f >>> 3;
        int i13 = iM1064f & 7;
        if (i13 == 0) {
            ((C1788ca) obj).m3976d(i12 << 3, Long.valueOf(c0371k.m1053Z()));
            return true;
        }
        if (i13 == 1) {
            ((C1788ca) obj).m3976d((i12 << 3) | 1, Long.valueOf(c0371k.m1039M()));
            return true;
        }
        if (i13 == 2) {
            ((C1788ca) obj).m3976d((i12 << 3) | 2, c0371k.m1092t());
            return true;
        }
        if (i13 != 3) {
            if (i13 == 4) {
                return false;
            }
            if (i13 != 5) {
                throw C1760a7.m3914d();
            }
            ((C1788ca) obj).m3976d(5 | (i12 << 3), Integer.valueOf(c0371k.m1031I()));
            return true;
        }
        C1788ca c1788caM3973c = C1788ca.m3973c();
        int i14 = i12 << 3;
        int i15 = i14 | 4;
        int i16 = i11 + 1;
        if (i16 >= 100) {
            throw new C1760a7("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (c0371k.m1058c() != Integer.MAX_VALUE && m4724b(i16, c0371k, c1788caM3973c)) {
        }
        if (i15 != c0371k.m1064f()) {
            throw C1760a7.m3911a();
        }
        if (c1788caM3973c.f7487e) {
            c1788caM3973c.f7487e = false;
        }
        ((C1788ca) obj).m3976d(i14 | 3, c1788caM3973c);
        return true;
    }

    /* JADX INFO: renamed from: c */
    public abstract void mo3994c(Object obj, Object obj2);
}
