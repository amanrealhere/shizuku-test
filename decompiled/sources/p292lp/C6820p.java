package p292lp;

import com.sec.spac.core.domain.model.StagedFptCredentials;
import kotlin.jvm.functions.Function0;
import su.AbstractC9529c;

/* JADX INFO: renamed from: lp.p */
/* JADX INFO: loaded from: classes2.dex */
public final class C6820p extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public StagedFptCredentials f29688H;

    /* JADX INFO: renamed from: L */
    public /* synthetic */ Object f29689L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ C6815m0 f29690M;

    /* JADX INFO: renamed from: Q */
    public int f29691Q;

    /* JADX INFO: renamed from: e */
    public C6815m0 f29692e;

    /* JADX INFO: renamed from: f */
    public byte[] f29693f;

    /* JADX INFO: renamed from: s */
    public Function0 f29694s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6820p(C6815m0 c6815m0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f29690M = c6815m0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f29689L = obj;
        this.f29691Q |= Integer.MIN_VALUE;
        return this.f29690M.m15015y(null, null, null, this);
    }
}
