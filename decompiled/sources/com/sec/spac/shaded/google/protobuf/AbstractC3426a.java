package com.sec.spac.shaded.google.protobuf;

import com.samsung.android.ocr.AbstractC2834b;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.sec.spac.shaded.google.protobuf.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3426a {
    protected int memoizedHashCode;

    /* JADX INFO: renamed from: a */
    public static void m10431a(Iterable iterable, List list) {
        byte[] bArr = AbstractC3487p0.f19263a;
        iterable.getClass();
        if (iterable instanceof InterfaceC3507u0) {
            List listM10743b = ((InterfaceC3507u0) iterable).m10743b();
            if (list != null) {
                throw new ClassCastException();
            }
            list.size();
            Iterator it = listM10743b.iterator();
            if (it.hasNext()) {
                Object next = it.next();
                next.getClass();
                if (next instanceof AbstractC3458i) {
                    throw null;
                }
                if (!(next instanceof byte[])) {
                    throw null;
                }
                byte[] bArr2 = (byte[]) next;
                AbstractC3458i.m10582h(0, bArr2.length, bArr2);
                throw null;
            }
            return;
        }
        if (iterable instanceof InterfaceC3460i1) {
            list.addAll((Collection) iterable);
            return;
        }
        if (iterable instanceof Collection) {
            int size = ((Collection) iterable).size();
            if (list instanceof ArrayList) {
                ((ArrayList) list).ensureCapacity(list.size() + size);
            } else if (list instanceof C3472l1) {
                C3472l1 c3472l1 = (C3472l1) list;
                int i11 = c3472l1.f19241c + size;
                Object[] objArr = c3472l1.f19240b;
                if (i11 > objArr.length) {
                    if (objArr.length == 0) {
                        c3472l1.f19240b = new Object[Math.max(i11, 10)];
                    } else {
                        int length = objArr.length;
                        while (length < i11) {
                            length = AbstractC2834b.m8486c(length, 3, 2, 1, 10);
                        }
                        c3472l1.f19240b = Arrays.copyOf(c3472l1.f19240b, length);
                    }
                }
            }
        }
        int size2 = list.size();
        if (!(iterable instanceof List) || !(iterable instanceof RandomAccess)) {
            for (Object obj : iterable) {
                if (obj == null) {
                    AbstractC3443e0.m10465e(size2, list);
                    throw null;
                }
                list.add(obj);
            }
            return;
        }
        List list2 = (List) iterable;
        int size3 = list2.size();
        for (int i12 = 0; i12 < size3; i12++) {
            Object obj2 = list2.get(i12);
            if (obj2 == null) {
                AbstractC3443e0.m10465e(size2, list);
                throw null;
            }
            list.add(obj2);
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract int mo10432b(InterfaceC3480n1 interfaceC3480n1);

    /* JADX INFO: renamed from: c */
    public final byte[] m10433c() {
        try {
            int iMo10432b = ((AbstractC3455h0) this).mo10432b(null);
            byte[] bArr = new byte[iMo10432b];
            C3482o c3482o = new C3482o(0, iMo10432b, bArr);
            mo10434d(c3482o);
            c3482o.m10723a();
            return bArr;
        } catch (IOException e2) {
            throw new RuntimeException("Serializing " + getClass().getName() + " to a byte array threw an IOException (should never happen).", e2);
        }
    }

    /* JADX INFO: renamed from: d */
    public abstract void mo10434d(AbstractC3490q abstractC3490q);
}
