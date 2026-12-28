package p256k2;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: k2.d */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6287d {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f27784a = 0;

    static {
        new C6285c("", null, null, null);
    }

    /* JADX INFO: renamed from: a */
    public static final ArrayList m14130a(int i11, int i12, List list) {
        if (i11 > i12) {
            throw new IllegalArgumentException(("start (" + i11 + ") should be less than or equal to end (" + i12 + ')').toString());
        }
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i13 = 0; i13 < size; i13++) {
            Object obj = list.get(i13);
            C6283b c6283b = (C6283b) obj;
            if (m14131b(i11, i12, c6283b.f27770b, c6283b.f27771c)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i14 = 0; i14 < size2; i14++) {
            C6283b c6283b2 = (C6283b) arrayList.get(i14);
            arrayList2.add(new C6283b(Math.max(i11, c6283b2.f27770b) - i11, c6283b2.f27772d, Math.min(i12, c6283b2.f27771c) - i11, c6283b2.f27769a));
        }
        if (arrayList2.isEmpty()) {
            return null;
        }
        return arrayList2;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x001f  */
    /* JADX WARN: Code duplicated, block: B:19:0x0025 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x0027  */
    /* JADX WARN: Code duplicated, block: B:21:0x0029  */
    /* JADX WARN: Code duplicated, block: B:23:0x002c  */
    /* JADX WARN: Code duplicated, block: B:24:0x002e  */
    /* JADX INFO: renamed from: b */
    public static final boolean m14131b(int i11, int i12, int i13, int i14) {
        boolean z9;
        boolean z11;
        if (Math.max(i11, i13) >= Math.min(i12, i14)) {
            if (i11 > i13 || i14 > i12) {
                if (i13 <= i11 && i12 <= i14) {
                    if (i14 == i12) {
                        if (i11 == i12) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        if (i13 == i14) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (z9 == z11) {
                        }
                    }
                }
                return false;
            }
            if (i12 == i14) {
                if ((i13 == i14) != (i11 == i12)) {
                    if (i13 <= i11) {
                        if (i14 == i12) {
                            if (i11 == i12) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            if (i13 == i14) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            if (z9 == z11) {
                            }
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }
}
