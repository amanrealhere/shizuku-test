package p485ur;

import p341ob.C7846j;

/* JADX INFO: renamed from: ur.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C10400a {

    /* JADX INFO: renamed from: a */
    public final String f41634a;

    /* JADX INFO: renamed from: b */
    public final int f41635b;

    /* JADX INFO: renamed from: c */
    public final String f41636c;

    public C10400a(C7846j c7846j) {
        String str = c7846j.f32709b;
        this.f41634a = c7846j.f32710c;
        int i11 = c7846j.f32711d;
        this.f41635b = i11 == -1 ? str.equals("http") ? 80 : str.equals("https") ? 443 : -1 : i11;
        this.f41636c = c7846j.toString();
    }

    /* JADX INFO: renamed from: a */
    public static int m19647a(char c11) {
        if (c11 >= '0' && c11 <= '9') {
            return c11 - '0';
        }
        if (c11 >= 'a' && c11 <= 'f') {
            return c11 - 'W';
        }
        if (c11 < 'A' || c11 > 'F') {
            return -1;
        }
        return c11 - '7';
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C10400a) && ((C10400a) obj).f41636c.equals(this.f41636c);
    }

    public final int hashCode() {
        return this.f41636c.hashCode();
    }

    public final String toString() {
        return this.f41636c;
    }
}
