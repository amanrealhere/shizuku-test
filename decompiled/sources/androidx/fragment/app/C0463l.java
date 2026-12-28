package androidx.fragment.app;

import android.util.Log;
import android.view.ViewGroup;
import j20.C6010m;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: androidx.fragment.app.l */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0463l implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1950a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0471n f1951b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f1952c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ ViewGroup f1953d;

    public /* synthetic */ C0463l(C0471n c0471n, ViewGroup viewGroup, Object obj) {
        this.f1951b = c0471n;
        this.f1953d = viewGroup;
        this.f1952c = obj;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x005b  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f1950a) {
            case 0:
                this.f1951b.f2000f.mo1454e(this.f1953d, this.f1952c);
                break;
            default:
                C0471n c0471n = this.f1951b;
                ArrayList arrayList = c0471n.f1997c;
                AbstractC0513y1 abstractC0513y1 = c0471n.f2000f;
                if (arrayList.isEmpty()) {
                    if (AbstractC0441f1.m1276J(2)) {
                        Log.v("FragmentManager", "Animating to start");
                    }
                    Object obj = c0471n.f2011q;
                    AbstractC6405j.m14275c(obj);
                    abstractC0513y1.mo1477d(obj, new RunnableC0467m(c0471n, this.f1953d));
                } else {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (!((C0475o) it.next()).f1916a.f1991g) {
                            if (AbstractC0441f1.m1276J(2)) {
                                Log.v("FragmentManager", "Completing animating immediately");
                            }
                            C6010m c6010m = new C6010m();
                            abstractC0513y1.mo1465u(((C0475o) arrayList.get(0)).f1916a.f1987c, this.f1952c, c6010m, new RunnableC0502v(2, c0471n));
                            c6010m.m13776a();
                        }
                    }
                    if (AbstractC0441f1.m1276J(2)) {
                        Log.v("FragmentManager", "Animating to start");
                    }
                    Object obj2 = c0471n.f2011q;
                    AbstractC6405j.m14275c(obj2);
                    abstractC0513y1.mo1477d(obj2, new RunnableC0467m(c0471n, this.f1953d));
                }
                break;
        }
        return Unit.f28134a;
    }

    public /* synthetic */ C0463l(C0471n c0471n, Object obj, ViewGroup viewGroup) {
        this.f1951b = c0471n;
        this.f1952c = obj;
        this.f1953d = viewGroup;
    }
}
