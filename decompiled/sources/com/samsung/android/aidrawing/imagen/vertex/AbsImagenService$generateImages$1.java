package com.samsung.android.aidrawing.imagen.vertex;

import com.samsung.android.ocr.MOCRLang;
import kotlin.Metadata;
import kotlin.Result;
import ru.EnumC9174a;
import su.AbstractC9529c;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.imagen.vertex.AbsImagenService", m18691f = "AbsImagenService.kt", m18692l = {MOCRLang.JAPANESE, 71}, m18693m = "generateImages-gIAlu-s$suspendImpl", m18694v = 1)
final class AbsImagenService$generateImages$1 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f9337H;

    /* JADX INFO: renamed from: e */
    public int f9338e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f9339f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ ImagenService006 f9340s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsImagenService$generateImages$1(ImagenService006 imagenService006, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f9340s = imagenService006;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f9339f = obj;
        this.f9337H |= Integer.MIN_VALUE;
        Object objM4989b = AbsImagenService.m4989b(this.f9340s, null, this);
        return objM4989b == EnumC9174a.COROUTINE_SUSPENDED ? objM4989b : new Result(objM4989b);
    }
}
