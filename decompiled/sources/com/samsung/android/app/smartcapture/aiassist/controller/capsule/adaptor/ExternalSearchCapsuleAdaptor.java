package com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor;

import af.C0244b;
import android.content.Context;
import android.net.Uri;
import android.widget.ImageView;
import android.widget.TextView;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.ActionType;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.BasicCapsule;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.CapsuleType;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.ExternalSearchCapsule;
import com.samsung.android.app.smartcapture.aiassist.util.RoleDescriptionAccessibilityDelegate;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.C7339v;
import p083d4.AbstractC3898n0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/adaptor/ExternalSearchCapsuleAdaptor;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/adaptor/BasicCapsuleAdaptor;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ExternalSearchCapsuleAdaptor extends BasicCapsuleAdaptor {

    /* JADX INFO: renamed from: q */
    public final ExternalSearchCapsule f10888q;

    /* JADX WARN: Illegal instructions before constructor call */
    public ExternalSearchCapsuleAdaptor(Context context, ExternalSearchCapsule externalSearchCapsule, Runnable onServiceCloseCallback, Function1 onCapsuleExecuteCallback) {
        AbstractC6405j.m14278f(externalSearchCapsule, "externalSearchCapsule");
        AbstractC6405j.m14278f(onServiceCloseCallback, "onServiceCloseCallback");
        AbstractC6405j.m14278f(onCapsuleExecuteCallback, "onCapsuleExecuteCallback");
        BasicCapsule.f12018j.getClass();
        CapsuleType capsuleType = CapsuleType.INVALID;
        Uri EMPTY = Uri.EMPTY;
        AbstractC6405j.m14277e(EMPTY, "EMPTY");
        super(context, new BasicCapsule("", capsuleType, C7339v.f30921a, EMPTY, new C0244b(0)), onServiceCloseCallback, onCapsuleExecuteCallback);
        this.f10888q = externalSearchCapsule;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.BasicCapsuleAdaptor
    /* JADX INFO: renamed from: A */
    public final Function0 mo5721A() {
        return this.f10888q.f12044j;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.BasicCapsuleAdaptor
    /* JADX INFO: renamed from: B */
    public final CapsuleType mo5722B() {
        return this.f10888q.f12043i;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.BasicCapsuleAdaptor
    /* JADX INFO: renamed from: D */
    public final void mo5724D() {
        mo5723C();
        TextView textView = this.f10874n;
        if (textView == null) {
            AbstractC6405j.m14283k("titleView");
            throw null;
        }
        String string = textView.getContext().getResources().getString(R.string.capsule_role_button);
        AbstractC6405j.m14277e(string, "getString(...)");
        AbstractC3898n0.m11322h(textView, new RoleDescriptionAccessibilityDelegate(string));
        textView.setTextColor(this.f10867h.f10764b);
        ImageView imageView = this.f10875o;
        if (imageView == null) {
            AbstractC6405j.m14283k("imageView");
            throw null;
        }
        this.f10888q.getClass();
        imageView.setImageTintList(null);
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.BasicCapsuleAdaptor, com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.AbstractCapsuleAdaptor
    /* JADX INFO: renamed from: j */
    public final String mo5547j() {
        return AbstractC7332o.m15727O(this.f10888q.f12041g, ",", null, null, null, 62);
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.BasicCapsuleAdaptor, com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.AbstractCapsuleAdaptor
    /* JADX INFO: renamed from: l */
    public final String mo5549l() {
        return this.f10888q.f12043i.name();
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.BasicCapsuleAdaptor, com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.AbstractCapsuleAdaptor
    /* JADX INFO: renamed from: n */
    public final Uri mo5550n() {
        return this.f10888q.f12042h;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.BasicCapsuleAdaptor, com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.AbstractCapsuleAdaptor
    /* JADX INFO: renamed from: s */
    public final String mo5551s() {
        return this.f10888q.f12039e;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.BasicCapsuleAdaptor, com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.AbstractCapsuleAdaptor
    /* JADX INFO: renamed from: t */
    public final void mo5552t() throws IOException {
        ExternalSearchCapsule externalSearchCapsule = this.f10888q;
        this.f10862c.invoke(externalSearchCapsule.f12041g);
        externalSearchCapsule.f12044j.invoke();
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.BasicCapsuleAdaptor
    /* JADX INFO: renamed from: y */
    public final ActionType mo5726y() {
        return this.f10888q.f12040f;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.BasicCapsuleAdaptor
    /* JADX INFO: renamed from: z */
    public final List mo5727z() {
        return this.f10888q.f12041g;
    }
}
