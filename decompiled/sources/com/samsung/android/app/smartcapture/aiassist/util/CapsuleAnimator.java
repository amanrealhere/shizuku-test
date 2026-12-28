package com.samsung.android.app.smartcapture.aiassist.util;

import android.view.View;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/util/CapsuleAnimator;", "", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class CapsuleAnimator {

    /* JADX INFO: renamed from: a */
    public static final CapsuleAnimator f12423a = new CapsuleAnimator();

    /* JADX INFO: renamed from: b */
    public static final LoggerBase f12424b;

    static {
        Logger.f13199a.getClass();
        f12424b = Logger.Companion.m6513b("CapsuleAnimator");
        new PathInterpolator(0.22f, 0.25f, 0.0f, 1.0f);
    }

    private CapsuleAnimator() {
    }

    /* JADX INFO: renamed from: a */
    public static void m6075a(CapsuleAnimator capsuleAnimator, View buttonLayout) {
        capsuleAnimator.getClass();
        AbstractC6405j.m14278f(buttonLayout, "buttonLayout");
        buttonLayout.setVisibility(0);
        buttonLayout.setAlpha(0.0f);
        buttonLayout.animate().alpha(1.0f).setInterpolator(new LinearInterpolator()).setDuration(200L).setStartDelay(0L).start();
    }
}
