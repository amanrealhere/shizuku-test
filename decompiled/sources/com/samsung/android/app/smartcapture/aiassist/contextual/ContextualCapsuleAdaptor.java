package com.samsung.android.app.smartcapture.aiassist.contextual;

import android.content.Context;
import android.net.Uri;
import android.widget.LinearLayout;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.AbstractCapsuleAdaptor;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.BasicCapsuleView;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mh.RunnableC7272e;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/contextual/ContextualCapsuleAdaptor;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/adaptor/AbstractCapsuleAdaptor;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ContextualCapsuleAdaptor extends AbstractCapsuleAdaptor {

    /* JADX INFO: renamed from: o */
    public static final /* synthetic */ int f10240o = 0;

    /* JADX INFO: renamed from: l */
    public final ContextualCapsuleView f10241l;

    /* JADX INFO: renamed from: m */
    public final ContextualCapsuleType f10242m;

    /* JADX INFO: renamed from: n */
    public final LoggerBase f10243n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContextualCapsuleAdaptor(Context context, Runnable runnable, Function1 function1, ContextualCapsuleView contextualCapsuleView, ContextualCapsuleType capsuleType) {
        super(context, runnable, function1);
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(capsuleType, "capsuleType");
        this.f10241l = contextualCapsuleView;
        this.f10242m = capsuleType;
        Logger.f13199a.getClass();
        this.f10243n = Logger.Companion.m6513b("ContextualCapsuleAdaptor");
        this.f10868i = contextualCapsuleView;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.AbstractCapsuleAdaptor
    /* JADX INFO: renamed from: h */
    public final BasicCapsuleView mo5546h(LinearLayout capsuleLayout, int i11) {
        AbstractC6405j.m14278f(capsuleLayout, "capsuleLayout");
        ContextualCapsuleView contextualCapsuleView = this.f10241l;
        capsuleLayout.addView(contextualCapsuleView, i11);
        this.f10868i = contextualCapsuleView;
        return contextualCapsuleView;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.AbstractCapsuleAdaptor
    /* JADX INFO: renamed from: j */
    public final String mo5547j() {
        return this.f10242m.name();
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.AbstractCapsuleAdaptor
    /* JADX INFO: renamed from: k */
    public final Runnable mo5548k() {
        return new RunnableC7272e(28, this);
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.AbstractCapsuleAdaptor
    /* JADX INFO: renamed from: l */
    public final String mo5549l() {
        return this.f10241l.getContextualActionName();
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.AbstractCapsuleAdaptor
    /* JADX INFO: renamed from: n */
    public final Uri mo5550n() {
        Object tag = this.f10241l.getTag();
        Uri uri = tag instanceof Uri ? (Uri) tag : null;
        if (uri != null) {
            return uri;
        }
        Uri EMPTY = Uri.EMPTY;
        AbstractC6405j.m14277e(EMPTY, "EMPTY");
        return EMPTY;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.AbstractCapsuleAdaptor
    /* JADX INFO: renamed from: s */
    public final String mo5551s() {
        String string;
        CharSequence contentDescription = this.f10241l.getContentDescription();
        return (contentDescription == null || (string = contentDescription.toString()) == null) ? "" : string;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.AbstractCapsuleAdaptor
    /* JADX INFO: renamed from: t */
    public final void mo5552t() {
        this.f10243n.mo6511c("runCapsuleAction: " + this.f10242m, new Object[0]);
    }
}
