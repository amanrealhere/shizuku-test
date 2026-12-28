package p042c2;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6419x;
import p004a3.AbstractC0073a;
import p080d1.C3717w;
import p080d1.C3718x;
import p081d2.C3766l;
import p450t0.C9629d;
import p492v0.C10629d;

/* JADX INFO: renamed from: c2.t1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1470t1 {

    /* JADX INFO: renamed from: a */
    public final C3718x f5935a;

    /* JADX INFO: renamed from: b */
    public final C1423e f5936b = C1423e.f5711X;

    /* JADX INFO: renamed from: c */
    public final C1423e f5937c = C1423e.f5712Y;

    /* JADX INFO: renamed from: d */
    public final C1423e f5938d = C1423e.f5713Z;

    /* JADX INFO: renamed from: e */
    public final C1423e f5939e = C1423e.f5707H;

    /* JADX INFO: renamed from: f */
    public final C1423e f5940f = C1423e.f5708L;

    /* JADX INFO: renamed from: g */
    public final C1423e f5941g = C1423e.f5709M;

    /* JADX INFO: renamed from: h */
    public final C1423e f5942h = C1423e.f5710Q;

    public C1470t1(C3766l c3766l) {
        this.f5935a = new C3718x(c3766l);
    }

    /* JADX INFO: renamed from: a */
    public final void m3304a(InterfaceC1467s1 interfaceC1467s1, Function1 function1, Function0 function0) {
        Object obj;
        C3717w c3717w;
        C3718x c3718x = this.f5935a;
        synchronized (c3718x.f19894f) {
            C10629d c10629d = c3718x.f19894f;
            int i11 = c10629d.f42457c;
            if (i11 <= 0) {
                obj = null;
                break;
            }
            Object[] objArr = c10629d.f42455a;
            int i12 = 0;
            while (true) {
                obj = objArr[i12];
                if (((C3717w) obj).f19877a == function1) {
                    break;
                }
                i12++;
                if (i12 >= i11) {
                    obj = null;
                    break;
                }
            }
            c3717w = (C3717w) obj;
            if (c3717w == null) {
                AbstractC6405j.m14276d(function1, "null cannot be cast to non-null type kotlin.Function1<kotlin.Any, kotlin.Unit>");
                AbstractC6419x.m14300e(1, function1);
                c3717w = new C3717w(function1);
                c10629d.m19930b(c3717w);
            }
        }
        C3717w c3717w2 = c3718x.f19896h;
        long j11 = c3718x.f19897i;
        if (j11 == -1 || j11 == C9629d.m18781v()) {
            try {
                c3718x.f19896h = c3717w;
                c3718x.f19897i = C9629d.m18781v();
                c3717w.m10998a(interfaceC1467s1, c3718x.f19893e, function0);
                return;
            } finally {
                c3718x.f19896h = c3717w2;
                c3718x.f19897i = j11;
            }
        }
        StringBuilder sbM169u = AbstractC0073a.m169u(j11, "Detected multithreaded access to SnapshotStateObserver: previousThreadId=", "), currentThread={id=");
        sbM169u.append(C9629d.m18781v());
        sbM169u.append(", name=");
        sbM169u.append(Thread.currentThread().getName());
        sbM169u.append("}. Note that observation on multiple threads in layout/draw is not supported. Make sure your measure/layout/draw for each Owner (AndroidComposeView) is executed on the same thread.");
        C9629d.m18756N(sbM169u.toString());
        throw null;
    }
}
