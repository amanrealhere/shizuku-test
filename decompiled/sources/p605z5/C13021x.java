package p605z5;

import androidx.room.EnumC0628b1;
import su.AbstractC9529c;

/* JADX INFO: renamed from: z5.x */
/* JADX INFO: loaded from: classes.dex */
public final class C13021x extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C12998b0 f48141H;

    /* JADX INFO: renamed from: L */
    public int f48142L;

    /* JADX INFO: renamed from: e */
    public EnumC0628b1 f48143e;

    /* JADX INFO: renamed from: f */
    public C13004g f48144f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f48145s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13021x(C12998b0 c12998b0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f48141H = c12998b0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f48145s = obj;
        this.f48142L |= Integer.MIN_VALUE;
        return this.f48141H.m22520e(null, this);
    }
}
