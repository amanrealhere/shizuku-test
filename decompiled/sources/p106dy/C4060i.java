package p106dy;

import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: dy.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C4060i extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f20919e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C4061j f20920f;

    /* JADX INFO: renamed from: s */
    public int f20921s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4060i(C4061j c4061j, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f20920f = c4061j;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f20919e = obj;
        this.f20921s |= Integer.MIN_VALUE;
        Object objM11485E = this.f20920f.m11485E(null, 0, 0L, this);
        return objM11485E == EnumC9174a.COROUTINE_SUSPENDED ? objM11485E : new C4068q(objM11485E);
    }
}
