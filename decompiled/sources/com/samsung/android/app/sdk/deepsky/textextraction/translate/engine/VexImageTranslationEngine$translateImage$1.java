package com.samsung.android.app.sdk.deepsky.textextraction.translate.engine;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import ru.EnumC9174a;
import su.AbstractC9529c;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.sdk.deepsky.textextraction.translate.engine.VexImageTranslationEngine", m18691f = "VexImageTranslationEngine.kt", m18692l = {444, 450}, m18693m = "translateImage-BWLJW6A")
public final class VexImageTranslationEngine$translateImage$1 extends AbstractC9529c {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ VexImageTranslationEngine<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VexImageTranslationEngine$translateImage$1(VexImageTranslationEngine<T> vexImageTranslationEngine, Continuation<? super VexImageTranslationEngine$translateImage$1> continuation) {
        super(continuation);
        this.this$0 = vexImageTranslationEngine;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) throws Throwable {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM22717translateImageBWLJW6A = this.this$0.m22717translateImageBWLJW6A(null, null, null, this);
        return objM22717translateImageBWLJW6A == EnumC9174a.COROUTINE_SUSPENDED ? objM22717translateImageBWLJW6A : new Result(objM22717translateImageBWLJW6A);
    }
}
