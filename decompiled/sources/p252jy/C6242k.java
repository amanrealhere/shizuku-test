package p252jy;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import p021ay.AbstractC0878d0;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: jy.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C6242k extends AbstractRunnableC6241j {

    /* JADX INFO: renamed from: c */
    public final Runnable f27675c;

    public C6242k(Runnable runnable, long j11, boolean z9) {
        super(j11, z9);
        this.f27675c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f27675c.run();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Task[");
        Runnable runnable = this.f27675c;
        sb2.append(runnable.getClass().getSimpleName());
        sb2.append('@');
        sb2.append(AbstractC0878d0.m2378t(runnable));
        sb2.append(ArcCommonLog.TAG_COMMA);
        sb2.append(this.f27673a);
        sb2.append(ArcCommonLog.TAG_COMMA);
        return AbstractC8471a.m17550k(sb2, this.f27674b ? "Blocking" : "Non-blocking", ']');
    }
}
