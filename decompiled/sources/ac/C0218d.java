package ac;

import co.AbstractC1708a;
import com.google.protobuf.EnumC1814f0;
import java.util.Arrays;
import java.util.Iterator;
import p522w9.AbstractC10988c0;
import p522w9.C10950a0;
import p522w9.C11045f0;

/* JADX INFO: renamed from: ac.d */
/* JADX INFO: loaded from: classes.dex */
public final class C0218d {

    /* JADX INFO: renamed from: a */
    public Object[] f665a;

    /* JADX INFO: renamed from: b */
    public int f666b;

    /* JADX INFO: renamed from: c */
    public boolean f667c;

    public C0218d(int i11) {
        switch (i11) {
            case 1:
                this.f665a = new Object[4];
                this.f666b = 0;
                break;
            default:
                AbstractC1708a.m3538b(4, "initialCapacity");
                this.f665a = new Object[4];
                this.f666b = 0;
                break;
        }
    }

    /* JADX INFO: renamed from: d */
    public static int m512d(int i11, int i12) {
        if (i12 < 0) {
            throw new IllegalArgumentException("cannot store more than Integer.MAX_VALUE elements");
        }
        if (i12 <= i11) {
            return i11;
        }
        int iHighestOneBit = i11 + (i11 >> 1) + 1;
        if (iHighestOneBit < i12) {
            iHighestOneBit = Integer.highestOneBit(i12 - 1) << 1;
        }
        return iHighestOneBit < 0 ? EnumC1814f0.EDITION_MAX_VALUE : iHighestOneBit;
    }

    /* JADX INFO: renamed from: a */
    public void m513a(Object obj) {
        obj.getClass();
        m515c(1);
        Object[] objArr = this.f665a;
        int i11 = this.f666b;
        this.f666b = i11 + 1;
        objArr[i11] = obj;
    }

    /* JADX INFO: renamed from: b */
    public void m514b(AbstractC0220f abstractC0220f) {
        if (abstractC0220f != null) {
            m515c(abstractC0220f.size());
            this.f666b = abstractC0220f.mo507f(this.f666b, this.f665a);
        } else {
            Iterator<E> it = abstractC0220f.iterator();
            while (it.hasNext()) {
                m513a(it.next());
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public void m515c(int i11) {
        Object[] objArr = this.f665a;
        int iM512d = m512d(objArr.length, this.f666b + i11);
        if (iM512d > objArr.length || this.f667c) {
            this.f665a = Arrays.copyOf(this.f665a, iM512d);
            this.f667c = false;
        }
    }

    /* JADX INFO: renamed from: e */
    public void m516e(Object obj) {
        obj.getClass();
        m517f(this.f666b + 1);
        Object[] objArr = this.f665a;
        int i11 = this.f666b;
        this.f666b = i11 + 1;
        objArr[i11] = obj;
    }

    /* JADX INFO: renamed from: f */
    public void m517f(int i11) {
        Object[] objArr = this.f665a;
        int length = objArr.length;
        if (length >= i11) {
            if (this.f667c) {
                this.f665a = (Object[]) objArr.clone();
                this.f667c = false;
                return;
            }
            return;
        }
        int i12 = length + (length >> 1) + 1;
        if (i12 < i11) {
            int iHighestOneBit = Integer.highestOneBit(i11 - 1);
            i12 = iHighestOneBit + iHighestOneBit;
        }
        if (i12 < 0) {
            i12 = EnumC1814f0.EDITION_MAX_VALUE;
        }
        this.f665a = Arrays.copyOf(objArr, i12);
        this.f667c = false;
    }

    /* JADX INFO: renamed from: g */
    public C11045f0 m518g() {
        this.f667c = true;
        Object[] objArr = this.f665a;
        int i11 = this.f666b;
        C10950a0 c10950a0 = AbstractC10988c0.f43761b;
        return i11 == 0 ? C11045f0.f43820e : new C11045f0(i11, objArr);
    }
}
