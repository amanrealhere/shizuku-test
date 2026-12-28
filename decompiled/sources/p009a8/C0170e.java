package p009a8;

import java.util.ArrayList;
import p257k3.AbstractC6317a;

/* JADX INFO: renamed from: a8.e */
/* JADX INFO: loaded from: classes.dex */
public final class C0170e {

    /* JADX INFO: renamed from: a */
    public final ArrayList f491a;

    /* JADX INFO: renamed from: b */
    public final char f492b;

    /* JADX INFO: renamed from: c */
    public final double f493c;

    /* JADX INFO: renamed from: d */
    public final String f494d;

    /* JADX INFO: renamed from: e */
    public final String f495e;

    public C0170e(ArrayList arrayList, char c11, double d11, String str, String str2) {
        this.f491a = arrayList;
        this.f492b = c11;
        this.f493c = d11;
        this.f494d = str;
        this.f495e = str2;
    }

    /* JADX INFO: renamed from: a */
    public static int m400a(char c11, String str, String str2) {
        return str2.hashCode() + AbstractC6317a.m14159c(c11 * 31, 31, str);
    }

    public final int hashCode() {
        return m400a(this.f492b, this.f495e, this.f494d);
    }
}
