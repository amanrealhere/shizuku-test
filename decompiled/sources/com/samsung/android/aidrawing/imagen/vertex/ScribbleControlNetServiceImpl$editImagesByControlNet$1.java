package com.samsung.android.aidrawing.imagen.vertex;

import kotlin.Metadata;
import kotlin.Result;
import ru.EnumC9174a;
import su.AbstractC9529c;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.imagen.vertex.ScribbleControlNetServiceImpl", m18691f = "ScribbleControlNetServiceImpl.kt", m18692l = {87, 88}, m18693m = "editImagesByControlNet-0E7RQCE", m18694v = 1)
final class ScribbleControlNetServiceImpl$editImagesByControlNet$1 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f9378H;

    /* JADX INFO: renamed from: e */
    public int f9379e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f9380f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ ScribbleControlNetServiceImpl f9381s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScribbleControlNetServiceImpl$editImagesByControlNet$1(ScribbleControlNetServiceImpl scribbleControlNetServiceImpl, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f9381s = scribbleControlNetServiceImpl;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f9380f = obj;
        this.f9378H |= Integer.MIN_VALUE;
        Object objM4992a = this.f9381s.m4992a(null, null, this);
        return objM4992a == EnumC9174a.COROUTINE_SUSPENDED ? objM4992a : new Result(objM4992a);
    }
}
