package com.samsung.android.app.smartcapture.aiassist.controller;

import androidx.fragment.app.C0436e0;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiFeature;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiSubFeature;
import java.util.LinkedHashSet;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/ScreenAiOptionBuildDelegate;", "", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ScreenAiOptionBuildDelegate {
    /* JADX INFO: renamed from: a */
    public static void m5628a(LinkedHashSet linkedHashSet, ScreenAiSubFeature screenAiSubFeature) {
        Rune.f13043a.getClass();
        if (((Boolean) Rune.f13050c0.getValue()).booleanValue()) {
            if (screenAiSubFeature == null) {
                screenAiSubFeature = Rune.m6397p() ? ScreenAiSubFeature.DEFAULT : ScreenAiSubFeature.WITHOUT_MULTIMODAL_CLASSIFICATION;
            }
            linkedHashSet.add(new ScreenAiOption(ScreenAiFeature.AUTO_HIGHLIGHT, screenAiSubFeature, true));
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m5629b(LinkedHashSet linkedHashSet, boolean z9) {
        if (!z9) {
            Rune.f13043a.getClass();
            if (!Rune.m6391j() || ((Boolean) Rune.f13017N.getValue()).booleanValue()) {
                return;
            }
        } else {
            if (!z9) {
                throw new C0436e0(7);
            }
            Rune.f13043a.getClass();
            if (!Rune.m6391j() || !((Boolean) Rune.f13017N.getValue()).booleanValue()) {
                return;
            }
        }
        linkedHashSet.add(new ScreenAiOption(ScreenAiFeature.IMAGE_CLIPPING));
    }

    /* JADX INFO: renamed from: c */
    public static void m5630c(LinkedHashSet linkedHashSet, boolean z9) {
        if (!z9) {
            Rune.f13043a.getClass();
            if (!Rune.m6388g() || Rune.m6393l()) {
                return;
            }
        } else {
            if (!z9) {
                throw new C0436e0(7);
            }
            Rune.f13043a.getClass();
            if (!Rune.m6388g() || !Rune.m6393l()) {
                return;
            }
        }
        if (z9) {
            linkedHashSet.add(new ScreenAiOption(ScreenAiFeature.TEXT_EXTRACTION, ScreenAiSubFeature.MULTILINGUAL, true));
            return;
        }
        ScreenAiFeature screenAiFeature = ScreenAiFeature.TEXT_EXTRACTION;
        linkedHashSet.add(new ScreenAiOption(screenAiFeature));
        linkedHashSet.add(new ScreenAiOption(screenAiFeature, ScreenAiSubFeature.MULTILINGUAL, true));
        ScreenAiFeature screenAiFeature2 = ScreenAiFeature.NAMED_TEXT_EXTRACTION;
        Rune.f13043a.getClass();
        linkedHashSet.add(new ScreenAiOption(screenAiFeature2, Rune.m6392k() ? ScreenAiSubFeature.NAMED_TEXT_FULL : ScreenAiSubFeature.NAMED_TEXT_ESSENTIAL, true));
    }
}
