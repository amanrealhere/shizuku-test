package com.samsung.android.aidrawing.imagen.vertex;

import com.samsung.android.ocr.MOCRLang;
import kotlin.Metadata;
import kotlin.Result;
import ru.EnumC9174a;
import su.AbstractC9529c;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.imagen.vertex.AbsImagenService", m18691f = "AbsImagenService.kt", m18692l = {MOCRLang.JAPANESE, 71}, m18693m = "editImagesByMask-gIAlu-s$suspendImpl", m18694v = 1)
final class AbsImagenService$editImagesByMask$1 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f9333H;

    /* JADX INFO: renamed from: e */
    public int f9334e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f9335f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ ImagenService006 f9336s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsImagenService$editImagesByMask$1(ImagenService006 imagenService006, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f9336s = imagenService006;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f9335f = obj;
        this.f9333H |= Integer.MIN_VALUE;
        Object objM4988a = AbsImagenService.m4988a(this.f9336s, null, this);
        return objM4988a == EnumC9174a.COROUTINE_SUSPENDED ? objM4988a : new Result(objM4988a);
    }
}
