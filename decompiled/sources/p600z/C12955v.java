package p600z;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import p200hv.C5479h;
import p522w9.AbstractC11346v1;

/* JADX INFO: renamed from: z.v */
/* JADX INFO: loaded from: classes.dex */
public final class C12955v {

    /* JADX INFO: renamed from: a */
    public Object[] f47913a = new Object[16];

    /* JADX INFO: renamed from: b */
    public int f47914b;

    /* JADX INFO: renamed from: a */
    public final void m22480a(Object obj) {
        int i11 = this.f47914b + 1;
        Object[] objArr = this.f47913a;
        if (objArr.length < i11) {
            int length = objArr.length;
            Object[] objArr2 = new Object[Math.max(i11, (length * 3) / 2)];
            AbstractC7329l.m15691h(0, 0, length, objArr, objArr2);
            this.f47913a = objArr2;
        }
        Object[] objArr3 = this.f47913a;
        int i12 = this.f47914b;
        objArr3[i12] = obj;
        this.f47914b = i12 + 1;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C12955v) {
            C12955v c12955v = (C12955v) obj;
            int i11 = c12955v.f47914b;
            int i12 = this.f47914b;
            if (i11 == i12) {
                Object[] objArr = this.f47913a;
                Object[] objArr2 = c12955v.f47913a;
                C5479h c5479hM20600g = AbstractC11346v1.m20600g(0, i12);
                int i13 = c5479hM20600g.f25222a;
                int i14 = c5479hM20600g.f25223b;
                if (i13 > i14) {
                    return true;
                }
                while (AbstractC6405j.m14274b(objArr[i13], objArr2[i13])) {
                    if (i13 == i14) {
                        return true;
                    }
                    i13++;
                }
                return false;
            }
        }
        return false;
    }

    public final int hashCode() {
        Object[] objArr = this.f47913a;
        int i11 = this.f47914b;
        int iHashCode = 0;
        for (int i12 = 0; i12 < i11; i12++) {
            Object obj = objArr[i12];
            iHashCode += (obj != null ? obj.hashCode() : 0) * 31;
        }
        return iHashCode;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) "[");
        Object[] objArr = this.f47913a;
        int i11 = this.f47914b;
        for (int i12 = 0; i12 < i11; i12++) {
            Object obj = objArr[i12];
            if (i12 == -1) {
                sb2.append((CharSequence) "...");
                String string = sb2.toString();
                AbstractC6405j.m14277e(string, "toString(...)");
                return string;
            }
            if (i12 != 0) {
                sb2.append((CharSequence) ArcCommonLog.TAG_COMMA);
            }
            sb2.append((CharSequence) (obj == this ? "(this)" : String.valueOf(obj)));
        }
        sb2.append((CharSequence) "]");
        String string2 = sb2.toString();
        AbstractC6405j.m14277e(string2, "toString(...)");
        return string2;
    }
}
