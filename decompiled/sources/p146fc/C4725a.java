package p146fc;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.io.Serializable;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: fc.a */
/* JADX INFO: loaded from: classes.dex */
public final class C4725a implements Serializable {

    /* JADX INFO: renamed from: c */
    public static final C4725a f23060c = new C4725a(new int[0]);

    /* JADX INFO: renamed from: a */
    public final int[] f23061a;

    /* JADX INFO: renamed from: b */
    public final int f23062b;

    public C4725a(int[] iArr) {
        int length = iArr.length;
        this.f23061a = iArr;
        this.f23062b = length;
    }

    public final boolean equals(Object obj) {
        C4725a c4725a;
        int i11;
        int i12;
        if (obj == this) {
            return true;
        }
        if ((obj instanceof C4725a) && (i12 = this.f23062b) == (i11 = (c4725a = (C4725a) obj).f23062b)) {
            for (int i13 = 0; i13 < i12; i13++) {
                AbstractC12580pf.m22111h(i13, i12);
                int i14 = this.f23061a[i13];
                AbstractC12580pf.m22111h(i13, i11);
                if (i14 == c4725a.f23061a[i13]) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = 1;
        for (int i11 = 0; i11 < this.f23062b; i11++) {
            iHashCode = (iHashCode * 31) + Integer.hashCode(this.f23061a[i11]);
        }
        return iHashCode;
    }

    public final String toString() {
        int i11 = this.f23062b;
        if (i11 == 0) {
            return "[]";
        }
        StringBuilder sb2 = new StringBuilder(i11 * 5);
        sb2.append('[');
        int[] iArr = this.f23061a;
        sb2.append(iArr[0]);
        for (int i12 = 1; i12 < i11; i12++) {
            sb2.append(ArcCommonLog.TAG_COMMA);
            sb2.append(iArr[i12]);
        }
        sb2.append(']');
        return sb2.toString();
    }
}
