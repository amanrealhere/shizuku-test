package np;

import com.sec.spac.core.data.local.p075db.model.LTTModel;
import java.util.Iterator;
import su.AbstractC9529c;

/* JADX INFO: renamed from: np.q */
/* JADX INFO: loaded from: classes2.dex */
public final class C7617q extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public /* synthetic */ Object f31921H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ C7629w f31922L;

    /* JADX INFO: renamed from: M */
    public int f31923M;

    /* JADX INFO: renamed from: e */
    public C7629w f31924e;

    /* JADX INFO: renamed from: f */
    public LTTModel f31925f;

    /* JADX INFO: renamed from: s */
    public Iterator f31926s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7617q(C7629w c7629w, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f31922L = c7629w;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f31921H = obj;
        this.f31923M |= Integer.MIN_VALUE;
        return this.f31922L.m16152h(null, this);
    }
}
