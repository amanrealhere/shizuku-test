package p139f5;

import android.os.Bundle;
import p084d5.AbstractC3933g;

/* JADX INFO: renamed from: f5.c */
/* JADX INFO: loaded from: classes.dex */
public final class C4572c {

    /* JADX INFO: renamed from: f */
    public static final String f22509f;

    /* JADX INFO: renamed from: g */
    public static final String f22510g;

    /* JADX INFO: renamed from: h */
    public static final String f22511h;

    /* JADX INFO: renamed from: i */
    public static final String f22512i;

    /* JADX INFO: renamed from: j */
    public static final String f22513j;

    /* JADX INFO: renamed from: k */
    public static final String f22514k;

    /* JADX INFO: renamed from: a */
    public final int f22515a;

    /* JADX INFO: renamed from: b */
    public final int f22516b;

    /* JADX INFO: renamed from: c */
    public final String f22517c;

    /* JADX INFO: renamed from: d */
    public final int f22518d;

    /* JADX INFO: renamed from: e */
    public final Bundle f22519e;

    static {
        int i11 = AbstractC3933g.f20530a;
        f22509f = Integer.toString(0, 36);
        f22510g = Integer.toString(1, 36);
        f22511h = Integer.toString(2, 36);
        f22512i = Integer.toString(3, 36);
        f22513j = Integer.toString(4, 36);
        f22514k = Integer.toString(5, 36);
    }

    public C4572c(int i11, String str, Bundle bundle) {
        Bundle bundle2 = new Bundle(bundle);
        this.f22515a = 1005001300;
        this.f22516b = 7;
        this.f22517c = str;
        this.f22518d = i11;
        this.f22519e = bundle2;
    }

    /* JADX INFO: renamed from: a */
    public final Bundle m12009a() {
        Bundle bundle = new Bundle();
        bundle.putInt(f22509f, this.f22515a);
        bundle.putString(f22510g, this.f22517c);
        bundle.putInt(f22511h, this.f22518d);
        bundle.putBundle(f22512i, this.f22519e);
        bundle.putInt(f22513j, this.f22516b);
        bundle.putInt(f22514k, 0);
        return bundle;
    }
}
