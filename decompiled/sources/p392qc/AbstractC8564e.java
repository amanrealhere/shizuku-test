package p392qc;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import java.util.Arrays;
import p373pc.C8218c;

/* JADX INFO: renamed from: qc.e */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8564e extends AbstractC8567h implements InterfaceC8568i {

    /* JADX INFO: renamed from: b */
    public final Object[] f36185b;

    public AbstractC8564e(int i11) {
        super(i11 != 0);
        try {
            this.f36185b = new Object[i11];
        } catch (NegativeArraySizeException unused) {
            throw new IllegalArgumentException("size < 0");
        }
    }

    /* JADX INFO: renamed from: a */
    public String mo13896a() {
        String name = getClass().getName();
        return m17674f(name.substring(name.lastIndexOf(46) + 1) + '{', ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT, true);
    }

    /* JADX INFO: renamed from: d */
    public final Object m17672d(int i11) {
        try {
            Object obj = this.f36185b[i11];
            if (obj != null) {
                return obj;
            }
            throw new NullPointerException("unset: " + i11);
        } catch (ArrayIndexOutOfBoundsException unused) {
            if (i11 < 0) {
                throw new IndexOutOfBoundsException("n < 0");
            }
            throw new IndexOutOfBoundsException("n >= size()");
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m17673e(int i11, Object obj) {
        m17678c();
        try {
            this.f36185b[i11] = obj;
        } catch (ArrayIndexOutOfBoundsException unused) {
            if (i11 >= 0) {
                throw new IndexOutOfBoundsException("n >= size()");
            }
            throw new IndexOutOfBoundsException("n < 0");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f36185b, ((AbstractC8564e) obj).f36185b);
    }

    /* JADX INFO: renamed from: f */
    public final String m17674f(String str, String str2, boolean z9) {
        Object[] objArr = this.f36185b;
        int length = objArr.length;
        StringBuffer stringBuffer = new StringBuffer((length * 10) + 10);
        if (str != null) {
            stringBuffer.append(str);
        }
        for (int i11 = 0; i11 < length; i11++) {
            if (i11 != 0) {
                stringBuffer.append(ArcCommonLog.TAG_COMMA);
            }
            if (z9) {
                stringBuffer.append(((InterfaceC8568i) objArr[i11]).mo13896a());
            } else {
                stringBuffer.append(objArr[i11]);
            }
        }
        if (str2 != null) {
            stringBuffer.append(str2);
        }
        return stringBuffer.toString();
    }

    public C8218c getType(int i11) {
        return (C8218c) m17672d(i11);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f36185b);
    }

    public final String toString() {
        String name = getClass().getName();
        return m17674f(name.substring(name.lastIndexOf(46) + 1) + '{', ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT, false);
    }
}
