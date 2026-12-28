package com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import android.widget.LinearLayout;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.Capsule;
import com.samsung.android.livetranslation.text.RunnableC2794a;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/adaptor/InvalidCapsuleAdaptor;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/adaptor/AbstractCapsuleAdaptor;", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class InvalidCapsuleAdaptor extends AbstractCapsuleAdaptor {

    /* JADX INFO: renamed from: m */
    public static final String f10891m;

    /* JADX INFO: renamed from: n */
    public static final String f10892n;

    /* JADX INFO: renamed from: l */
    public final Capsule f10893l;

    @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/adaptor/InvalidCapsuleAdaptor$Companion;", "", "<init>", "()V", "TAG", "", "INVALID_CAPSULE_ACTION_TYPE", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
        f10891m = "InvalidCapsuleAdaptor";
        f10892n = "INVALID_CASE";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InvalidCapsuleAdaptor(Context context, Capsule capsule, Runnable onServiceCloseCallback, Function1 onCapsuleExecuteCallback) {
        super(context, onServiceCloseCallback, onCapsuleExecuteCallback);
        AbstractC6405j.m14278f(capsule, "capsule");
        AbstractC6405j.m14278f(onServiceCloseCallback, "onServiceCloseCallback");
        AbstractC6405j.m14278f(onCapsuleExecuteCallback, "onCapsuleExecuteCallback");
        this.f10893l = capsule;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.AbstractCapsuleAdaptor
    /* JADX INFO: renamed from: g */
    public final void mo5712g(LinearLayout capsuleLayout, BasicCapsuleView basicCapsuleView, int i11) {
        AbstractC6405j.m14278f(capsuleLayout, "capsuleLayout");
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.AbstractCapsuleAdaptor
    /* JADX INFO: renamed from: h */
    public final BasicCapsuleView mo5546h(LinearLayout capsuleLayout, int i11) {
        AbstractC6405j.m14278f(capsuleLayout, "capsuleLayout");
        Capsule capsule = this.f10893l;
        Log.d(f10891m, "This capsule isn't supported, " + capsule.getF12045e() + " ,  " + capsule.getF12040f());
        return null;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.AbstractCapsuleAdaptor
    /* JADX INFO: renamed from: j */
    public final String mo5547j() {
        return f10892n;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.AbstractCapsuleAdaptor
    /* JADX INFO: renamed from: k */
    public final Runnable mo5548k() {
        return new RunnableC2794a(16);
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.AbstractCapsuleAdaptor
    /* JADX INFO: renamed from: l */
    public final String mo5549l() {
        return f10892n;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.AbstractCapsuleAdaptor
    /* JADX INFO: renamed from: n */
    public final Uri mo5550n() {
        Uri EMPTY = Uri.EMPTY;
        AbstractC6405j.m14277e(EMPTY, "EMPTY");
        return EMPTY;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.AbstractCapsuleAdaptor
    /* JADX INFO: renamed from: s */
    public final String mo5551s() {
        String f12045e = this.f10893l.getF12045e();
        return f12045e == null ? "" : f12045e;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.AbstractCapsuleAdaptor
    /* JADX INFO: renamed from: t */
    public final void mo5552t() {
    }
}
