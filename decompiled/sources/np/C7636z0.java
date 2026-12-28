package np;

import com.sec.spac.core.domain.model.tuf.TufMetadataBundle;
import su.AbstractC9529c;

/* JADX INFO: renamed from: np.z0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7636z0 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C7608l1 f32044H;

    /* JADX INFO: renamed from: L */
    public int f32045L;

    /* JADX INFO: renamed from: e */
    public C7608l1 f32046e;

    /* JADX INFO: renamed from: f */
    public TufMetadataBundle f32047f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f32048s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7636z0(C7608l1 c7608l1, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f32044H = c7608l1;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f32048s = obj;
        this.f32045L |= Integer.MIN_VALUE;
        return this.f32044H.m16134s(this);
    }
}
