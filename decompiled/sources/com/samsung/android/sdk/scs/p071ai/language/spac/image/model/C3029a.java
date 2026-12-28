package com.samsung.android.sdk.scs.p071ai.language.spac.image.model;

import android.animation.ValueAnimator;
import android.os.ParcelFileDescriptor;
import android.view.View;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.TranslateCapsuleCreator;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.TranslateCapsule;
import com.samsung.android.app.smartcapture.aiassist.translate.TranslateListenerImpl;
import com.samsung.android.app.smartcapture.aiassist.translate.contextual.ContextualTranslateListenerImpl;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.sesl.visualeffect.lighteffects.common.runtimshader.VibeRenderEffectBase;
import java.util.function.Consumer;
import kotlin.jvm.internal.AbstractC6405j;
import p205i.C5543b;

/* JADX INFO: renamed from: com.samsung.android.sdk.scs.ai.language.spac.image.model.a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3029a implements Consumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18413a;

    public /* synthetic */ C3029a(int i11) {
        this.f18413a = i11;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f18413a) {
            case 0:
                ImagesResponse.lambda$close$0((ParcelFileDescriptor) obj);
                break;
            case 1:
                VibeRenderEffectBase.stop$lambda$5((View) obj);
                break;
            case 2:
                VibeRenderEffectBase.start$lambda$4((View) obj);
                break;
            case 3:
                Boolean it = (Boolean) obj;
                LoggerBase loggerBase = TranslateListenerImpl.f12294o;
                AbstractC6405j.m14278f(it, "it");
                break;
            case 4:
                Boolean it2 = (Boolean) obj;
                LoggerBase loggerBase2 = ContextualTranslateListenerImpl.f12339k;
                AbstractC6405j.m14278f(it2, "it");
                break;
            case 5:
                C5543b c5543b = (C5543b) obj;
                boolean z9 = c5543b.f25421d;
                ValueAnimator valueAnimator = c5543b.f25420c;
                if ((z9 || valueAnimator.isRunning()) && c5543b.f25421d) {
                    c5543b.f25421d = false;
                    if (valueAnimator.isRunning()) {
                        valueAnimator.cancel();
                    }
                    valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
                    valueAnimator.setDuration(350L);
                    valueAnimator.setInterpolator(C5543b.f25417g);
                    valueAnimator.start();
                }
                break;
            case 6:
                int i11 = TranslateCapsule.f12070p;
                break;
            default:
                Boolean it3 = (Boolean) obj;
                TranslateCapsuleCreator translateCapsuleCreator = TranslateCapsuleCreator.f10973a;
                AbstractC6405j.m14278f(it3, "it");
                break;
        }
    }
}
