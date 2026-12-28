package p080d1;

import kotlin.jvm.functions.Function1;
import p306m8.C7238b;

/* JADX INFO: renamed from: d1.h */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3702h {

    /* JADX INFO: renamed from: a */
    public C3707m f19830a;

    /* JADX INFO: renamed from: b */
    public int f19831b;

    /* JADX INFO: renamed from: c */
    public boolean f19832c;

    /* JADX INFO: renamed from: d */
    public int f19833d;

    public AbstractC3702h(int i11, C3707m c3707m) {
        int iM10951f;
        int iNumberOfTrailingZeros;
        this.f19830a = c3707m;
        this.f19831b = i11;
        if (i11 != 0) {
            C3707m c3707mMo10944e = mo10944e();
            C7238b c7238b = AbstractC3709o.f19854a;
            int i12 = c3707mMo10944e.f19849c;
            int[] iArr = c3707mMo10944e.f19850d;
            if (iArr != null) {
                i11 = iArr[0];
            } else {
                long j11 = c3707mMo10944e.f19848b;
                if (j11 != 0) {
                    iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j11);
                } else {
                    long j12 = c3707mMo10944e.f19847a;
                    if (j12 != 0) {
                        i12 += 64;
                        iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j12);
                    }
                }
                i11 = iNumberOfTrailingZeros + i12;
            }
            synchronized (AbstractC3709o.f19855b) {
                iM10951f = AbstractC3709o.f19858e.m10951f(i11);
            }
        } else {
            iM10951f = -1;
        }
        this.f19833d = iM10951f;
    }

    /* JADX INFO: renamed from: p */
    public static void m10948p(AbstractC3702h abstractC3702h) {
        AbstractC3709o.f19854a.m15546G(abstractC3702h);
    }

    /* JADX INFO: renamed from: a */
    public final void m10949a() {
        synchronized (AbstractC3709o.f19855b) {
            mo10928b();
            mo10934o();
        }
    }

    /* JADX INFO: renamed from: b */
    public void mo10928b() {
        AbstractC3709o.f19856c = AbstractC3709o.f19856c.m10956f(mo10943d());
    }

    /* JADX INFO: renamed from: c */
    public abstract void mo10921c();

    /* JADX INFO: renamed from: d */
    public int mo10943d() {
        return this.f19831b;
    }

    /* JADX INFO: renamed from: e */
    public C3707m mo10944e() {
        return this.f19830a;
    }

    /* JADX INFO: renamed from: f */
    public abstract Function1 mo10929f();

    /* JADX INFO: renamed from: g */
    public abstract boolean mo10930g();

    /* JADX INFO: renamed from: h */
    public int mo10931h() {
        return 0;
    }

    /* JADX INFO: renamed from: i */
    public abstract Function1 mo10932i();

    /* JADX INFO: renamed from: j */
    public final AbstractC3702h m10950j() {
        C7238b c7238b = AbstractC3709o.f19854a;
        AbstractC3702h abstractC3702h = (AbstractC3702h) c7238b.m15563p();
        c7238b.m15546G(this);
        return abstractC3702h;
    }

    /* JADX INFO: renamed from: k */
    public abstract void mo10922k();

    /* JADX INFO: renamed from: l */
    public abstract void mo10923l();

    /* JADX INFO: renamed from: m */
    public abstract void mo10924m();

    /* JADX INFO: renamed from: n */
    public abstract void mo10933n(InterfaceC3720z interfaceC3720z);

    /* JADX INFO: renamed from: o */
    public void mo10934o() {
        int i11 = this.f19833d;
        if (i11 >= 0) {
            AbstractC3709o.m10980u(i11);
            this.f19833d = -1;
        }
    }

    /* JADX INFO: renamed from: q */
    public void mo10945q(int i11) {
        this.f19831b = i11;
    }

    /* JADX INFO: renamed from: r */
    public void mo10946r(C3707m c3707m) {
        this.f19830a = c3707m;
    }

    /* JADX INFO: renamed from: s */
    public void mo10935s(int i11) {
        throw new IllegalStateException("Updating write count is not supported for this snapshot");
    }

    /* JADX INFO: renamed from: t */
    public abstract AbstractC3702h mo10925t(Function1 function1);
}
