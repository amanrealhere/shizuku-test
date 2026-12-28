package p213i7;

import androidx.work.impl.WorkDatabase;
import cg.C1700b;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import p008a7.C0120a0;
import p187h7.C5354w;
import p474u9.AbstractC10319z;

/* JADX INFO: renamed from: i7.b */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC5648b implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f25740a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ WorkDatabase f25741b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f25742c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C0120a0 f25743d;

    public /* synthetic */ RunnableC5648b(WorkDatabase workDatabase, String str, C0120a0 c0120a0, int i11) {
        this.f25740a = i11;
        this.f25741b = workDatabase;
        this.f25742c = str;
        this.f25743d = c0120a0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f25740a) {
            case 0:
                C5354w c5354wMo2143h = this.f25741b.mo2143h();
                c5354wMo2143h.getClass();
                String name = this.f25742c;
                AbstractC6405j.m14278f(name, "name");
                Iterator it = ((List) AbstractC10319z.m19575c(c5354wMo2143h.f24803a, true, false, new C1700b(name, 26))).iterator();
                while (it.hasNext()) {
                    AbstractC5653g.m13178b(this.f25743d, (String) it.next());
                }
                break;
            default:
                C5354w c5354wMo2143h2 = this.f25741b.mo2143h();
                c5354wMo2143h2.getClass();
                Iterator it2 = ((List) AbstractC10319z.m19575c(c5354wMo2143h2.f24803a, true, false, new C1700b(this.f25742c, 28))).iterator();
                while (it2.hasNext()) {
                    AbstractC5653g.m13178b(this.f25743d, (String) it2.next());
                }
                break;
        }
    }
}
