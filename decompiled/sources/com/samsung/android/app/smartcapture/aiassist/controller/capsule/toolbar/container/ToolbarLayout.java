package com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.container;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleColor;
import com.samsung.android.livetranslation.text.RunnableC2794a;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p008a7.C0153r;
import p099dq.C4010a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/toolbar/container/ToolbarLayout;", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ToolbarLayout {

    /* JADX INFO: renamed from: a */
    public final Context f11266a;

    /* JADX INFO: renamed from: b */
    public final ToolbarContainer f11267b;

    /* JADX INFO: renamed from: c */
    public final boolean f11268c;

    /* JADX INFO: renamed from: d */
    public final C0153r f11269d;

    /* JADX INFO: renamed from: e */
    public final FrameLayout f11270e;

    /* JADX INFO: renamed from: f */
    public final CapsuleColor f11271f;

    /* JADX INFO: renamed from: g */
    public View f11272g;

    /* JADX INFO: renamed from: h */
    public final C4010a f11273h;

    /* JADX INFO: renamed from: i */
    public final RunnableC2794a f11274i;

    public ToolbarLayout(Context context, ToolbarContainer toolbarContainer, boolean z9, C0153r c0153r, FrameLayout frameLayout) {
        AbstractC6405j.m14278f(toolbarContainer, "toolbarContainer");
        this.f11266a = context;
        this.f11267b = toolbarContainer;
        this.f11268c = z9;
        this.f11269d = c0153r;
        this.f11270e = frameLayout;
        this.f11271f = new CapsuleColor(context.getColor(R.color.capsule_background), context.getColor(R.color.capsule_tint_color), context.getColor(R.color.capsule_toggle_on_background), context.getColor(R.color.capsule_toggle_on_tint_color), context.getColor(R.color.capsule_ripple_background_color));
        this.f11273h = new C4010a(8);
        this.f11274i = new RunnableC2794a(9);
    }
}
