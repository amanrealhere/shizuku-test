package androidx.fragment.app;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;

/* JADX INFO: renamed from: androidx.fragment.app.m */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0467m implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1976a = 1;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f1977b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f1978c;

    public /* synthetic */ RunnableC0467m(C0471n c0471n, ViewGroup viewGroup) {
        this.f1977b = c0471n;
        this.f1978c = viewGroup;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1976a) {
            case 0:
                AbstractC0513y1.m1474j((Rect) this.f1978c, (View) this.f1977b);
                break;
            default:
                C0471n c0471n = (C0471n) this.f1977b;
                ViewGroup viewGroup = (ViewGroup) this.f1978c;
                Iterator it = c0471n.f1997c.iterator();
                while (it.hasNext()) {
                    C0470m2 c0470m2 = ((C0475o) it.next()).f1916a;
                    View view = c0470m2.f1987c.getView();
                    if (view != null) {
                        c0470m2.f1985a.m1429a(view, viewGroup);
                    }
                }
                break;
        }
    }

    public /* synthetic */ RunnableC0467m(AbstractC0513y1 abstractC0513y1, View view, Rect rect) {
        this.f1977b = view;
        this.f1978c = rect;
    }
}
