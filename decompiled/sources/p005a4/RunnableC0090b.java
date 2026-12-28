package p005a4;

import android.os.Handler;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import p012ab.RunnableC0209u;
import p143f9.C4682o;
import p276l3.AbstractC6550b;
import p336o4.AbstractC7799f;
import p416r6.C8911q;
import p430rr.AbstractC8979b;
import p430rr.C9025h3;
import p430rr.C9087q2;
import p474u9.AbstractC10299x;
import p509vt.AbstractC10805b;
import p509vt.C10804a;
import p578y9.AbstractC12580pf;
import sr.C9493k;
import tm.C9809a;

/* JADX INFO: renamed from: a4.b */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0090b implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f237a;

    /* JADX INFO: renamed from: b */
    public final int f238b;

    /* JADX INFO: renamed from: c */
    public final Object f239c;

    public /* synthetic */ RunnableC0090b(int i11, int i12, Object obj) {
        this.f237a = i12;
        this.f239c = obj;
        this.f238b = i11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f237a) {
            case 0:
                AbstractC6550b abstractC6550b = (AbstractC6550b) ((C9809a) this.f239c).f40245b;
                if (abstractC6550b != null) {
                    abstractC6550b.mo12206h(this.f238b);
                    return;
                }
                return;
            case 1:
                ((C4682o) this.f239c).m12168g(this.f238b);
                return;
            case 2:
                new Handler().postDelayed(new RunnableC0209u(21, this), 100L);
                return;
            case 3:
                ArrayList arrayList = (ArrayList) this.f239c;
                int size = arrayList.size();
                int i11 = 0;
                if (this.f238b != 1) {
                    while (i11 < size) {
                        ((AbstractC7799f) arrayList.get(i11)).mo16530a();
                        i11++;
                    }
                    return;
                } else {
                    while (i11 < size) {
                        ((AbstractC7799f) arrayList.get(i11)).mo16531b();
                        i11++;
                    }
                    return;
                }
            case 4:
                ((RecyclerView) this.f239c).m1790L0(this.f238b);
                return;
            case 5:
                AbstractC8979b abstractC8979b = (AbstractC8979b) this.f239c;
                try {
                    AbstractC10805b.m20142c();
                    try {
                        C10804a c10804a = AbstractC10805b.f43109a;
                        c10804a.getClass();
                        C9025h3 c9025h3 = abstractC8979b.f37316a;
                        int i12 = this.f238b;
                        c9025h3.getClass();
                        AbstractC12580pf.m22108e(i12 > 0, "numMessages must be > 0");
                        if (!c9025h3.isClosed()) {
                            c9025h3.f37451Y += (long) i12;
                            c9025h3.m18322a();
                            break;
                        }
                        c10804a.getClass();
                        return;
                    } catch (Throwable th2) {
                        try {
                            AbstractC10805b.f43109a.getClass();
                            break;
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                        throw th2;
                    }
                } catch (Throwable th4) {
                    ((C9493k) abstractC8979b).m18639n(th4);
                    return;
                }
            default:
                ((C9087q2) this.f239c).f37680q.mo12612F(this.f238b);
                return;
        }
    }

    public RunnableC0090b(int i11, C8911q c8911q) {
        this.f237a = 4;
        this.f238b = i11;
        this.f239c = c8911q;
    }

    public RunnableC0090b(List list, int i11, Throwable th2) {
        this.f237a = 3;
        AbstractC10299x.m19558a(list, "initCallbacks cannot be null");
        this.f239c = new ArrayList(list);
        this.f238b = i11;
    }
}
