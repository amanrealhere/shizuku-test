package nc;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import p392qc.AbstractC8567h;

/* JADX INFO: renamed from: nc.m */
/* JADX INFO: loaded from: classes.dex */
public final class C7533m extends AbstractC8567h {

    /* JADX INFO: renamed from: b */
    public final C7531k[] f31438b;

    /* JADX INFO: renamed from: c */
    public int f31439c;

    static {
        new C7533m(0);
    }

    public C7533m(int i11) {
        super(i11 != 0);
        this.f31438b = new C7531k[i11];
        this.f31439c = 0;
    }

    /* JADX INFO: renamed from: d */
    public final C7531k m16066d(int i11) {
        try {
            return this.f31438b[i11];
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new IllegalArgumentException("bogus reg");
        }
    }

    /* JADX INFO: renamed from: e */
    public final int m16067e() {
        int i11 = this.f31439c;
        if (i11 >= 0) {
            return i11;
        }
        int i12 = 0;
        for (C7531k c7531k : this.f31438b) {
            if (c7531k != null) {
                i12++;
            }
        }
        this.f31439c = i12;
        return i12;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C7533m)) {
            return false;
        }
        C7533m c7533m = (C7533m) obj;
        C7531k[] c7531kArr = c7533m.f31438b;
        C7531k[] c7531kArr2 = this.f31438b;
        int length = c7531kArr2.length;
        if (length != c7531kArr.length || m16067e() != c7533m.m16067e()) {
            return false;
        }
        for (int i11 = 0; i11 < length; i11++) {
            C7531k c7531k = c7531kArr2[i11];
            Object obj2 = c7531kArr[i11];
            if (c7531k != obj2 && (c7531k == null || !c7531k.equals(obj2))) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        C7531k[] c7531kArr = this.f31438b;
        int length = c7531kArr.length;
        int iHashCode = 0;
        for (int i11 = 0; i11 < length; i11++) {
            C7531k c7531k = c7531kArr[i11];
            iHashCode = (iHashCode * 31) + (c7531k == null ? 0 : c7531k.hashCode());
        }
        return iHashCode;
    }

    public final String toString() {
        C7531k[] c7531kArr = this.f31438b;
        StringBuffer stringBuffer = new StringBuffer(c7531kArr.length * 25);
        stringBuffer.append('{');
        boolean z9 = false;
        for (C7531k c7531k : c7531kArr) {
            if (c7531k != null) {
                if (z9) {
                    stringBuffer.append(ArcCommonLog.TAG_COMMA);
                } else {
                    z9 = true;
                }
                stringBuffer.append(c7531k);
            }
        }
        stringBuffer.append('}');
        return stringBuffer.toString();
    }
}
