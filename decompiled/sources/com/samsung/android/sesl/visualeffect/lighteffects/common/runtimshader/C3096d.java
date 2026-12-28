package com.samsung.android.sesl.visualeffect.lighteffects.common.runtimshader;

import android.view.View;
import java.util.function.Consumer;

/* JADX INFO: renamed from: com.samsung.android.sesl.visualeffect.lighteffects.common.runtimshader.d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3096d implements Consumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18491a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ VibeRenderEffectBase f18492b;

    public /* synthetic */ C3096d(VibeRenderEffectBase vibeRenderEffectBase, int i11) {
        this.f18491a = i11;
        this.f18492b = vibeRenderEffectBase;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i11 = this.f18491a;
        VibeRenderEffectBase vibeRenderEffectBase = this.f18492b;
        View view = (View) obj;
        switch (i11) {
            case 0:
                VibeRenderEffectBase.destroy$lambda$6(vibeRenderEffectBase, view);
                break;
            default:
                VibeRenderEffectBase.update$lambda$9(vibeRenderEffectBase, view);
                break;
        }
    }
}
