package np;

import com.sec.spac.core.domain.model.PublicMetadata;
import com.sec.spac.core.domain.model.Token;
import su.AbstractC9529c;

/* JADX INFO: renamed from: np.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C7591g extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public boolean f31775H;

    /* JADX INFO: renamed from: L */
    public /* synthetic */ Object f31776L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ C7629w f31777M;

    /* JADX INFO: renamed from: Q */
    public int f31778Q;

    /* JADX INFO: renamed from: e */
    public C7629w f31779e;

    /* JADX INFO: renamed from: f */
    public PublicMetadata f31780f;

    /* JADX INFO: renamed from: s */
    public Token f31781s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7591g(C7629w c7629w, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f31777M = c7629w;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f31776L = obj;
        this.f31778Q |= Integer.MIN_VALUE;
        return this.f31777M.m16149e(false, this);
    }
}
