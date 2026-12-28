package p106dy;

import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: dy.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C4059h extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f20916e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C4061j f20917f;

    /* JADX INFO: renamed from: s */
    public int f20918s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4059h(C4061j c4061j, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f20917f = c4061j;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f20916e = obj;
        this.f20918s |= Integer.MIN_VALUE;
        Object objM11477D = C4061j.m11477D(this.f20917f, this);
        return objM11477D == EnumC9174a.COROUTINE_SUSPENDED ? objM11477D : new C4068q(objM11477D);
    }
}
