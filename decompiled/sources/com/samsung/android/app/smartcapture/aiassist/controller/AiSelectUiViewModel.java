package com.samsung.android.app.smartcapture.aiassist.controller;

import android.content.Context;
import androidx.lifecycle.AbstractC0522b1;
import androidx.lifecycle.AbstractC0568v0;
import androidx.lifecycle.InterfaceC0529e;
import androidx.lifecycle.LifecycleOwner;
import com.samsung.android.app.smartcapture.aiassist.controller.state.GuideViewUiState;
import com.samsung.android.app.smartcapture.baseutil.developermenu.ConfigurationRepository;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.baseutil.log.TraceUtils;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p021ay.AbstractC0878d0;
import p131ey.AbstractC4374e1;
import p131ey.C4410q1;
import p455t6.C9749b;
import p471u6.C10037b;
import p471u6.C10038c;
import p471u6.C10044i;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/AiSelectUiViewModel;", "Landroidx/lifecycle/b1;", "Landroidx/lifecycle/e;", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class AiSelectUiViewModel extends AbstractC0522b1 implements InterfaceC0529e {

    /* JADX INFO: renamed from: b */
    public final LoggerBase f10448b;

    /* JADX INFO: renamed from: c */
    public final Configuration.AiSelectVIConfiguration f10449c;

    /* JADX INFO: renamed from: d */
    public final C4410q1 f10450d;

    /* JADX INFO: renamed from: e */
    public final C4410q1 f10451e;

    /* JADX INFO: renamed from: f */
    public boolean f10452f;

    public AiSelectUiViewModel() {
        Logger.f13199a.getClass();
        LoggerBase loggerBaseM6513b = Logger.Companion.m6513b("AiSelectUiViewModel");
        this.f10448b = loggerBaseM6513b;
        ConfigurationRepository.f12930a.getClass();
        Configuration.AiSelectVIConfiguration aiSelectVIConfigurationM6775P = ConfigurationRepository.m6266d().m6775P();
        AbstractC6405j.m14277e(aiSelectVIConfigurationM6775P, "getAiSelectVIConfiguration(...)");
        this.f10449c = aiSelectVIConfigurationM6775P;
        C4410q1 c4410q1M11836c = AbstractC4374e1.m11836c(new GuideViewUiState.HideAll(true));
        this.f10450d = c4410q1M11836c;
        this.f10451e = c4410q1M11836c;
        loggerBaseM6513b.m6514d("AiSelectUiViewModel init.", new Object[0]);
    }

    /* JADX INFO: renamed from: f */
    public final void m5614f(boolean z9) {
        AbstractC0878d0.m2345C(AbstractC0568v0.m1523h(this), null, null, new AiSelectUiViewModel$hideGuideTextAndIcon$1(this, z9, null), 3);
    }

    /* JADX INFO: renamed from: g */
    public final boolean m5615g(Context context) {
        AbstractC6405j.m14278f(context, "context");
        if (this.f10452f || DeviceUtils.m6325l0(context)) {
            return false;
        }
        Rune.f13043a.getClass();
        return Rune.f13066i0 && !this.f10449c.m6840O();
    }

    /* JADX INFO: renamed from: h */
    public final void m5616h(Context context) {
        AbstractC6405j.m14278f(context, "context");
        TraceUtils.m6516a("showGuideTextView");
        AbstractC0878d0.m2345C(AbstractC0568v0.m1523h(this), null, null, new AiSelectUiViewModel$showGuideText$1(context, this, null), 3);
    }

    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object, java.util.List] */
    /* JADX INFO: renamed from: i */
    public final void m5617i(C10044i layoutInfo) {
        Object obj = C10037b.f41063d;
        AbstractC6405j.m14278f(layoutInfo, "layoutInfo");
        ?? r11 = layoutInfo.f41084a;
        boolean zIsEmpty = r11.isEmpty();
        LoggerBase loggerBase = this.f10448b;
        if (zIsEmpty) {
            loggerBase.m6514d("This is one logic / physical display", new Object[0]);
            return;
        }
        Object obj2 = r11.get(0);
        AbstractC6405j.m14276d(obj2, "null cannot be cast to non-null type androidx.window.layout.FoldingFeature");
        C10038c c10038c = (C10038c) obj2;
        C9749b c9749b = c10038c.f41071a;
        if ((c9749b.f40109c - c9749b.f40107a > c9749b.f40110d - c9749b.f40108b ? C10037b.f41064e : obj).equals(obj)) {
            loggerBase.m6514d("Folding as vertical cannot set as flex mode.", new Object[0]);
        } else {
            AbstractC0878d0.m2345C(AbstractC0568v0.m1523h(this), null, null, new AiSelectUiViewModel$updateGuideTextCoordination$1(this, c10038c, null), 3);
        }
    }

    @Override // androidx.lifecycle.InterfaceC0529e
    public final void onCreate(LifecycleOwner lifecycleOwner) {
        this.f10448b.m6514d("onCreate", new Object[0]);
    }

    @Override // androidx.lifecycle.InterfaceC0529e
    public final void onDestroy(LifecycleOwner lifecycleOwner) {
        this.f10448b.m6514d("onDestroy", new Object[0]);
    }

    @Override // androidx.lifecycle.InterfaceC0529e
    public final void onResume(LifecycleOwner lifecycleOwner) {
        this.f10448b.m6514d("onResume", new Object[0]);
    }
}
