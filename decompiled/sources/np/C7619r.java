package np;

import com.sec.spac.core.data.local.p075db.model.LTTModel;
import kotlin.jvm.internal.C6414s;
import kotlinx.coroutines.sync.Mutex;
import su.AbstractC9529c;

/* JADX INFO: renamed from: np.r */
/* JADX INFO: loaded from: classes2.dex */
public final class C7619r extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public LTTModel f31930H;

    /* JADX INFO: renamed from: L */
    public boolean f31931L;

    /* JADX INFO: renamed from: M */
    public boolean f31932M;

    /* JADX INFO: renamed from: Q */
    public /* synthetic */ Object f31933Q;

    /* JADX INFO: renamed from: X */
    public final /* synthetic */ C7629w f31934X;

    /* JADX INFO: renamed from: Y */
    public int f31935Y;

    /* JADX INFO: renamed from: e */
    public C7629w f31936e;

    /* JADX INFO: renamed from: f */
    public C6414s f31937f;

    /* JADX INFO: renamed from: s */
    public Mutex f31938s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7619r(C7629w c7629w, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f31934X = c7629w;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f31933Q = obj;
        this.f31935Y |= Integer.MIN_VALUE;
        return this.f31934X.m16150f(false, false, this);
    }
}
