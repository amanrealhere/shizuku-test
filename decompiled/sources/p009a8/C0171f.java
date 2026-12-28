package p009a8;

import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: a8.f */
/* JADX INFO: loaded from: classes.dex */
public final class C0171f {

    /* JADX INFO: renamed from: c */
    public static final C0171f f496c = new C0171f("COMPOSITION");

    /* JADX INFO: renamed from: a */
    public final List f497a;

    /* JADX INFO: renamed from: b */
    public InterfaceC0172g f498b;

    public C0171f(String... strArr) {
        this.f497a = Arrays.asList(strArr);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0088 A[RETURN] */
    /* JADX INFO: renamed from: a */
    public final boolean m401a(int i11, String str) {
        List list = this.f497a;
        if (i11 < list.size()) {
            boolean z9 = i11 == list.size() - 1;
            String str2 = (String) list.get(i11);
            if (!str2.equals("**")) {
                boolean z11 = str2.equals(str) || str2.equals("*");
                if ((z9 || (i11 == list.size() - 2 && ((String) list.get(list.size() - 1)).equals("**"))) && z11) {
                    return true;
                }
            } else {
                if (z9 || !((String) list.get(i11 + 1)).equals(str)) {
                    if (!z9) {
                        int i12 = i11 + 1;
                        if (i12 >= list.size() - 1) {
                            return ((String) list.get(i12)).equals(str);
                        }
                    }
                    return true;
                }
                if (i11 == list.size() - 2 || (i11 == list.size() - 3 && ((String) list.get(list.size() - 1)).equals("**"))) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final int m402b(int i11, String str) {
        if ("__container".equals(str)) {
            return 0;
        }
        List list = this.f497a;
        if (((String) list.get(i11)).equals("**")) {
            return (i11 != list.size() - 1 && ((String) list.get(i11 + 1)).equals(str)) ? 2 : 0;
        }
        return 1;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m403c(int i11, String str) {
        if ("__container".equals(str)) {
            return true;
        }
        List list = this.f497a;
        if (i11 >= list.size()) {
            return false;
        }
        return ((String) list.get(i11)).equals(str) || ((String) list.get(i11)).equals("**") || ((String) list.get(i11)).equals("*");
    }

    /* JADX INFO: renamed from: d */
    public final boolean m404d(int i11, String str) {
        if ("__container".equals(str)) {
            return true;
        }
        List list = this.f497a;
        return i11 < list.size() - 1 || ((String) list.get(i11)).equals("**");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0171f.class == obj.getClass()) {
            C0171f c0171f = (C0171f) obj;
            if (!this.f497a.equals(c0171f.f497a)) {
                return false;
            }
            InterfaceC0172g interfaceC0172g = this.f498b;
            if (interfaceC0172g != null) {
                return interfaceC0172g.equals(c0171f.f498b);
            }
            if (c0171f.f498b == null) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f497a.hashCode() * 31;
        InterfaceC0172g interfaceC0172g = this.f498b;
        return iHashCode + (interfaceC0172g != null ? interfaceC0172g.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("KeyPath{keys=");
        sb2.append(this.f497a);
        sb2.append(",resolved=");
        return AbstractC2834b.m8497n(sb2, this.f498b != null, '}');
    }

    public C0171f(C0171f c0171f) {
        this.f497a = new ArrayList(c0171f.f497a);
        this.f498b = c0171f.f498b;
    }
}
