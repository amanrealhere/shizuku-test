package p208i2;

import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: i2.s */
/* JADX INFO: loaded from: classes.dex */
public final class C5622s {

    /* JADX INFO: renamed from: a */
    public final String f25676a;

    /* JADX INFO: renamed from: b */
    public final Function2 f25677b;

    /* JADX INFO: renamed from: c */
    public boolean f25678c;

    public C5622s(String str, Function2 function2) {
        this.f25676a = str;
        this.f25677b = function2;
    }

    /* JADX INFO: renamed from: a */
    public final void m13143a(C5612i c5612i, Object obj) {
        c5612i.m13122f(this, obj);
    }

    public final String toString() {
        return "AccessibilityKey: " + this.f25676a;
    }

    public /* synthetic */ C5622s(String str) {
        this(str, C5618o.f25636Y);
    }

    public C5622s(String str, boolean z9, Function2 function2) {
        this(str, function2);
        this.f25678c = z9;
    }
}
