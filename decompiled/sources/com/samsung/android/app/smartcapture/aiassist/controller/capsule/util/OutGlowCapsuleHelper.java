package com.samsung.android.app.smartcapture.aiassist.controller.capsule.util;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.PathInterpolator;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.sesl.visualeffect.lighteffects.guidinglight.GuidingLightEffect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/util/OutGlowCapsuleHelper;", "", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class OutGlowCapsuleHelper {

    /* JADX INFO: renamed from: a */
    public static final OutGlowCapsuleHelper f11277a = new OutGlowCapsuleHelper();

    /* JADX INFO: renamed from: b */
    public static final LinkedHashMap f11278b = new LinkedHashMap();

    /* JADX INFO: renamed from: c */
    public static final LinkedHashMap f11279c = new LinkedHashMap();

    /* JADX INFO: renamed from: d */
    public static final LinkedHashMap f11280d = new LinkedHashMap();

    /* JADX INFO: renamed from: e */
    public static final ArrayList f11281e = new ArrayList();

    /* JADX INFO: renamed from: f */
    public static final PathInterpolator f11282f = new PathInterpolator(0.17f, 0.17f, 0.67f, 1.0f);

    /* JADX INFO: renamed from: g */
    public static final LinkedHashMap f11283g = new LinkedHashMap();

    /* JADX INFO: renamed from: h */
    public static final LoggerBase f11284h;

    static {
        Logger.f13199a.getClass();
        f11284h = Logger.Companion.m6513b("OutGlowCapsuleHelper");
    }

    private OutGlowCapsuleHelper() {
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m5809a() {
        try {
            LoggerBase loggerBase = f11284h;
            ArrayList arrayList = f11281e;
            loggerBase.m6514d("clearContextualGlowEffects " + arrayList.size(), new Object[0]);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((GuidingLightEffect) it.next()).release();
            }
            f11281e.clear();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m5810b(View view) {
        try {
            AbstractC6405j.m14278f(view, "view");
            ValueAnimator valueAnimator = (ValueAnimator) f11280d.get(Integer.valueOf(view.hashCode()));
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                if (valueAnimator.isRunning()) {
                    valueAnimator.cancel();
                }
                GuidingLightEffect guidingLightEffect = (GuidingLightEffect) f11279c.get(valueAnimator);
                if (guidingLightEffect != null) {
                    guidingLightEffect.release();
                }
            }
            f11283g.remove(Integer.valueOf(view.hashCode()));
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m5811c() {
        try {
            LoggerBase loggerBase = f11284h;
            LinkedHashMap linkedHashMap = f11279c;
            loggerBase.m6514d("clearPreviousGlows " + linkedHashMap.size() + " ", new Object[0]);
            Iterator it = f11278b.entrySet().iterator();
            if (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                ValueAnimator valueAnimator = (ValueAnimator) entry.getKey();
                if (entry.getValue() != null) {
                    throw new ClassCastException();
                }
                valueAnimator.removeAllListeners();
                if (valueAnimator.isRunning()) {
                    valueAnimator.cancel();
                }
                throw null;
            }
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                ValueAnimator valueAnimator2 = (ValueAnimator) entry2.getKey();
                GuidingLightEffect guidingLightEffect = (GuidingLightEffect) entry2.getValue();
                valueAnimator2.removeAllListeners();
                if (valueAnimator2.isRunning()) {
                    valueAnimator2.cancel();
                }
                guidingLightEffect.release();
            }
            f11283g.clear();
            f11280d.clear();
            f11278b.clear();
            f11279c.clear();
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
