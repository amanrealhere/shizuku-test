package p313n2;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.util.Map;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: n2.c */
/* JADX INFO: loaded from: classes.dex */
public final class C7461c {

    /* JADX INFO: renamed from: a */
    public int[] f31227a;

    /* JADX INFO: renamed from: b */
    public Object[] f31228b;

    /* JADX INFO: renamed from: c */
    public int f31229c;

    /* JADX INFO: renamed from: a */
    public final int m15994a(int i11, Object obj) {
        int i12;
        int i13 = this.f31229c;
        if (i13 == 0) {
            return -1;
        }
        int[] iArr = this.f31227a;
        int i14 = i13 - 1;
        int i15 = 0;
        while (true) {
            if (i15 > i14) {
                i12 = ~i15;
                break;
            }
            i12 = (i15 + i14) >>> 1;
            int i16 = iArr[i12];
            if (i16 >= i11) {
                if (i16 <= i11) {
                    break;
                }
                i14 = i12 - 1;
            } else {
                i15 = i12 + 1;
            }
        }
        if (i12 < 0 || AbstractC6405j.m14274b(obj, this.f31228b[i12 << 1])) {
            return i12;
        }
        int i17 = i12 + 1;
        while (i17 < i13 && this.f31227a[i17] == i11) {
            if (AbstractC6405j.m14274b(obj, this.f31228b[i17 << 1])) {
                return i17;
            }
            i17++;
        }
        for (int i18 = i12 - 1; i18 >= 0 && this.f31227a[i18] == i11; i18--) {
            if (AbstractC6405j.m14274b(obj, this.f31228b[i18 << 1])) {
                return i18;
            }
        }
        return ~i17;
    }

    /* JADX INFO: renamed from: b */
    public final int m15995b() {
        int i11;
        int i12 = this.f31229c;
        if (i12 == 0) {
            return -1;
        }
        int[] iArr = this.f31227a;
        int i13 = i12 - 1;
        int i14 = 0;
        while (true) {
            if (i14 > i13) {
                i11 = ~i14;
                break;
            }
            i11 = (i14 + i13) >>> 1;
            int i15 = iArr[i11];
            if (i15 >= 0) {
                if (i15 <= 0) {
                    break;
                }
                i13 = i11 - 1;
            } else {
                i14 = i11 + 1;
            }
        }
        if (i11 < 0 || this.f31228b[i11 << 1] == null) {
            return i11;
        }
        int i16 = i11 + 1;
        while (i16 < i12 && this.f31227a[i16] == 0) {
            if (this.f31228b[i16 << 1] == null) {
                return i16;
            }
            i16++;
        }
        for (int i17 = i11 - 1; i17 >= 0 && this.f31227a[i17] == 0; i17--) {
            if (this.f31228b[i17 << 1] == null) {
                return i17;
            }
        }
        return ~i16;
    }

    public final boolean equals(Object obj) {
        int i11;
        if (this != obj) {
            try {
                if (!(obj instanceof C7461c)) {
                    if ((obj instanceof Map) && this.f31229c == ((Map) obj).size()) {
                        int i12 = this.f31229c;
                        for (0; i11 < i12; i11 + 1) {
                            Object[] objArr = this.f31228b;
                            int i13 = i11 << 1;
                            Object obj2 = objArr[i13];
                            Object obj3 = objArr[i13 + 1];
                            Object obj4 = ((Map) obj).get(obj2);
                            if (obj3 == null) {
                                i11 = (obj4 == null && ((Map) obj).containsKey(obj2)) ? i11 + 1 : 0;
                            } else if (obj3.equals(obj4)) {
                            }
                        }
                    }
                    return false;
                }
                C7461c c7461c = (C7461c) obj;
                int i14 = this.f31229c;
                if (i14 == c7461c.f31229c) {
                    for (int i15 = 0; i15 < i14; i15++) {
                        Object[] objArr2 = this.f31228b;
                        int i16 = i15 << 1;
                        Object obj5 = objArr2[i16];
                        Object obj6 = objArr2[i16 + 1];
                        int iM15995b = obj5 == null ? c7461c.m15995b() : c7461c.m15994a(obj5.hashCode(), obj5);
                        Object obj7 = iM15995b >= 0 ? c7461c.f31228b[(iM15995b << 1) + 1] : null;
                        if (obj6 == null) {
                            if (obj7 == null) {
                                if ((obj5 == null ? c7461c.m15995b() : c7461c.m15994a(obj5.hashCode(), obj5)) >= 0) {
                                }
                            }
                        } else if (obj6.equals(obj7)) {
                        }
                    }
                }
                return false;
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return true;
    }

    public final int hashCode() {
        int[] iArr = this.f31227a;
        Object[] objArr = this.f31228b;
        int i11 = this.f31229c;
        int i12 = 1;
        int i13 = 0;
        int iHashCode = 0;
        while (i13 < i11) {
            Object obj = objArr[i12];
            iHashCode += (obj != null ? obj.hashCode() : 0) ^ iArr[i13];
            i13++;
            i12 += 2;
        }
        return iHashCode;
    }

    public final String toString() {
        int i11 = this.f31229c;
        if (i11 <= 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(i11 * 28);
        sb2.append('{');
        int i12 = this.f31229c;
        for (int i13 = 0; i13 < i12; i13++) {
            if (i13 > 0) {
                sb2.append(ArcCommonLog.TAG_COMMA);
            }
            int i14 = i13 << 1;
            Object obj = this.f31228b[i14];
            if (obj != this) {
                sb2.append(obj);
            } else {
                sb2.append("(this Map)");
            }
            sb2.append('=');
            Object obj2 = this.f31228b[i14 + 1];
            if (obj2 != this) {
                sb2.append(obj2);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        return sb2.toString();
    }
}
