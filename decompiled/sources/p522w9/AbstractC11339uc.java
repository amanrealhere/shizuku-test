package p522w9;

import java.util.List;
import mu.AbstractC7332o;
import p256k2.C6296j;
import p257k3.AbstractC6317a;

/* JADX INFO: renamed from: w9.uc */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11339uc {
    /* JADX INFO: renamed from: a */
    public static final int m20581a(int i11, List list) {
        byte b9;
        int i12 = ((C6296j) AbstractC7332o.m15729Q(list)).f27796c;
        if (i11 > ((C6296j) AbstractC7332o.m15729Q(list)).f27796c) {
            throw new IllegalArgumentException(AbstractC6317a.m14163g(i11, i12, "Index ", " should be less or equal than last line's end ").toString());
        }
        int size = list.size() - 1;
        int i13 = 0;
        while (i13 <= size) {
            int i14 = (i13 + size) >>> 1;
            C6296j c6296j = (C6296j) list.get(i14);
            if (c6296j.f27795b > i11) {
                b9 = 1;
            } else {
                b9 = c6296j.f27796c <= i11 ? (byte) -1 : (byte) 0;
            }
            if (b9 < 0) {
                i13 = i14 + 1;
            } else {
                if (b9 <= 0) {
                    return i14;
                }
                size = i14 - 1;
            }
        }
        return -(i13 + 1);
    }

    /* JADX INFO: renamed from: b */
    public static final int m20582b(int i11, List list) {
        byte b9;
        int size = list.size() - 1;
        int i12 = 0;
        while (i12 <= size) {
            int i13 = (i12 + size) >>> 1;
            C6296j c6296j = (C6296j) list.get(i13);
            if (c6296j.f27797d > i11) {
                b9 = 1;
            } else {
                b9 = c6296j.f27798e <= i11 ? (byte) -1 : (byte) 0;
            }
            if (b9 < 0) {
                i12 = i13 + 1;
            } else {
                if (b9 <= 0) {
                    return i13;
                }
                size = i13 - 1;
            }
        }
        return -(i12 + 1);
    }
}
