package com.samsung.android.aidrawing.imagen.delegate;

import com.samsung.android.aidrawing.imagen.logger.ServerLogger;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import kotlin.Metadata;
import su.AbstractC9529c;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.imagen.delegate.GeminiDelegate", m18691f = "GeminiDelegate.kt", m18692l = {Configuration.ScreenAiEngineConfiguration.ENABLELAZYTEXTEXTRACTION_FIELD_NUMBER}, m18693m = "getSketchDescription", m18694v = 1)
final class GeminiDelegate$getSketchDescription$1 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f9201H;

    /* JADX INFO: renamed from: e */
    public ServerLogger f9202e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f9203f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ GeminiDelegate f9204s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GeminiDelegate$getSketchDescription$1(GeminiDelegate geminiDelegate, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f9204s = geminiDelegate;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f9203f = obj;
        this.f9201H |= Integer.MIN_VALUE;
        return this.f9204s.m4955a(null, null, null, this);
    }
}
