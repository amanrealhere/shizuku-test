package p457t9;

import p257k3.AbstractC6317a;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: t9.e */
/* JADX INFO: loaded from: classes.dex */
public final class C9764e {

    /* JADX INFO: renamed from: a */
    public final Object f40143a;

    /* JADX INFO: renamed from: b */
    public final Object f40144b;

    /* JADX INFO: renamed from: c */
    public final Object f40145c;

    public C9764e(Object obj, Object obj2, Object obj3) {
        this.f40143a = obj;
        this.f40144b = obj2;
        this.f40145c = obj3;
    }

    /* JADX INFO: renamed from: a */
    public final IllegalArgumentException m19012a() {
        Object obj = this.f40143a;
        String strValueOf = String.valueOf(obj);
        String strValueOf2 = String.valueOf(this.f40144b);
        return new IllegalArgumentException(AbstractC6317a.m14170n(AbstractC8471a.m17555p("Multiple entries with same key: ", strValueOf, "=", strValueOf2, " and "), String.valueOf(obj), "=", String.valueOf(this.f40145c)));
    }
}
