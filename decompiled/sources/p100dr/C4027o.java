package p100dr;

import com.sec.spac.internal.worker.SpacTransparencyReportCleanupWorker;
import su.AbstractC9529c;

/* JADX INFO: renamed from: dr.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C4027o extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f20862e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ SpacTransparencyReportCleanupWorker f20863f;

    /* JADX INFO: renamed from: s */
    public int f20864s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4027o(SpacTransparencyReportCleanupWorker spacTransparencyReportCleanupWorker, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f20863f = spacTransparencyReportCleanupWorker;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f20862e = obj;
        this.f20864s |= Integer.MIN_VALUE;
        return this.f20863f.mo10429h(this);
    }
}
