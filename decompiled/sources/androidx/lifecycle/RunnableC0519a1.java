package androidx.lifecycle;

import kotlin.jvm.internal.AbstractC6405j;
import p430rr.C9107t1;
import p430rr.C9127w1;

/* JADX INFO: renamed from: androidx.lifecycle.a1 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0519a1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2115a = 0;

    /* JADX INFO: renamed from: b */
    public boolean f2116b;

    /* JADX INFO: renamed from: c */
    public final Object f2117c;

    /* JADX INFO: renamed from: d */
    public final Object f2118d;

    public RunnableC0519a1(C0573y registry, EnumC0553o event) {
        AbstractC6405j.m14278f(registry, "registry");
        AbstractC6405j.m14278f(event, "event");
        this.f2117c = registry;
        this.f2118d = event;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2115a) {
            case 0:
                if (!this.f2116b) {
                    ((C0573y) this.f2117c).m1531e((EnumC0553o) this.f2118d);
                    this.f2116b = true;
                }
                break;
            default:
                ((C9127w1) this.f2118d).f37916v.m2710T0((C9107t1) this.f2117c, this.f2116b);
                break;
        }
    }

    public RunnableC0519a1(C9127w1 c9127w1, C9107t1 c9107t1, boolean z9) {
        this.f2118d = c9127w1;
        this.f2117c = c9107t1;
        this.f2116b = z9;
    }
}
