package com.samsung.android.aidrawing.imagen.gemini;

import com.samsung.android.ocr.MOCRLang;
import kotlin.Metadata;
import kotlin.Result;
import ru.EnumC9174a;
import su.AbstractC9529c;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.imagen.gemini.GeminiServiceImpl", m18691f = "GeminiServiceImpl.kt", m18692l = {MOCRLang.CYRILLIC, 51}, m18693m = "requestImageToText-0E7RQCE", m18694v = 1)
final class GeminiServiceImpl$requestImageToText$1 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f9287H;

    /* JADX INFO: renamed from: e */
    public int f9288e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f9289f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ GeminiServiceImpl f9290s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GeminiServiceImpl$requestImageToText$1(GeminiServiceImpl geminiServiceImpl, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f9290s = geminiServiceImpl;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f9289f = obj;
        this.f9287H |= Integer.MIN_VALUE;
        Object objM4965a = this.f9290s.m4965a(null, null, this);
        return objM4965a == EnumC9174a.COROUTINE_SUSPENDED ? objM4965a : new Result(objM4965a);
    }
}
