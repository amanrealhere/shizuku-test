package p292lp;

import com.sec.spac.core.data.local.p075db.model.FPTModel;
import com.sec.spac.core.domain.model.PublicMetadata;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.sync.Mutex;
import su.AbstractC9529c;

/* JADX INFO: renamed from: lp.b0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6793b0 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public Function0 f29553H;

    /* JADX INFO: renamed from: L */
    public Mutex f29554L;

    /* JADX INFO: renamed from: M */
    public PublicMetadata f29555M;

    /* JADX INFO: renamed from: Q */
    public FPTModel f29556Q;

    /* JADX INFO: renamed from: V1 */
    public long f29557V1;

    /* JADX INFO: renamed from: X */
    public long f29558X;

    /* JADX INFO: renamed from: Y */
    public long f29559Y;

    /* JADX INFO: renamed from: Z */
    public long f29560Z;

    /* JADX INFO: renamed from: e */
    public C6815m0 f29561e;

    /* JADX INFO: renamed from: f */
    public byte[] f29562f;

    /* JADX INFO: renamed from: h2 */
    public /* synthetic */ Object f29563h2;

    /* JADX INFO: renamed from: i2 */
    public final /* synthetic */ C6815m0 f29564i2;

    /* JADX INFO: renamed from: j2 */
    public int f29565j2;

    /* JADX INFO: renamed from: s */
    public PublicMetadata f29566s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6793b0(C6815m0 c6815m0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f29564i2 = c6815m0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f29563h2 = obj;
        this.f29565j2 |= Integer.MIN_VALUE;
        return this.f29564i2.m15011u(null, null, null, this);
    }
}
