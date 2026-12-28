package com.samsung.android.sesl.visualeffect.lighteffects.common.runtimshader;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import androidx.profileinstaller.ProfileInstallerInitializer;
import fi.RunnableC4741b;
import java.util.Random;

/* JADX INFO: renamed from: com.samsung.android.sesl.visualeffect.lighteffects.common.runtimshader.b */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ChoreographerFrameCallbackC3094b implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18485a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f18486b;

    public /* synthetic */ ChoreographerFrameCallbackC3094b(int i11, Object obj) {
        this.f18485a = i11;
        this.f18486b = obj;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j11) {
        int i11 = this.f18485a;
        Object obj = this.f18486b;
        switch (i11) {
            case 0:
                ((VibeRenderEffectBase) obj).updateOnFrameCallback();
                break;
            case 1:
                ((Runnable) obj).run();
                break;
            default:
                Handler.createAsync(Looper.getMainLooper()).postDelayed(new RunnableC4741b((Context) obj, 2), new Random().nextInt(Math.max(1000, 1)) + 5000);
                break;
        }
    }

    public /* synthetic */ ChoreographerFrameCallbackC3094b(ProfileInstallerInitializer profileInstallerInitializer, Context context) {
        this.f18485a = 2;
        this.f18486b = context;
    }
}
