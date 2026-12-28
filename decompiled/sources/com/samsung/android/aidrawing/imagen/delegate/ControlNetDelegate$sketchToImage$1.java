package com.samsung.android.aidrawing.imagen.delegate;

import com.samsung.android.aidrawing.imagen.logger.ServerLogger;
import com.samsung.android.lib.episode.EpisodeConstant;
import kotlin.Metadata;
import su.AbstractC9529c;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.imagen.delegate.ControlNetDelegate", m18691f = "ControlNetDelegate.kt", m18692l = {EpisodeConstant.B_VERSION_CODE}, m18693m = "sketchToImage", m18694v = 1)
final class ControlNetDelegate$sketchToImage$1 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f9192H;

    /* JADX INFO: renamed from: e */
    public ServerLogger f9193e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f9194f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ ControlNetDelegate f9195s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ControlNetDelegate$sketchToImage$1(ControlNetDelegate controlNetDelegate, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f9195s = controlNetDelegate;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f9194f = obj;
        this.f9192H |= Integer.MIN_VALUE;
        return this.f9195s.m4954c(0, null, null, null, 0.0f, this);
    }
}
