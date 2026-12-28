package com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor;

import af.ViewOnClickListenerC0248f;
import android.content.Context;
import android.content.res.ColorStateList;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.ActionType;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.BasicCapsule;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.CapsuleType;
import com.samsung.android.app.smartcapture.aiassist.util.CapsuleIconResolver;
import com.samsung.android.app.smartcapture.aiassist.util.FocusStrokeUtil;
import com.samsung.android.app.smartcapture.aiassist.util.RoleDescriptionAccessibilityDelegate;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.view.ViewHelper;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import p083d4.AbstractC3898n0;
import p314n3.C7464a;
import p491v.RunnableC10523f1;
import p522w9.AbstractC11227oc;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/adaptor/BasicCapsuleAdaptor;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/adaptor/AbstractCapsuleAdaptor;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public class BasicCapsuleAdaptor extends AbstractCapsuleAdaptor {

    /* JADX INFO: renamed from: p */
    public static final /* synthetic */ int f10871p = 0;

    /* JADX INFO: renamed from: l */
    public final BasicCapsule f10872l;

    /* JADX INFO: renamed from: m */
    public LinearLayout f10873m;

    /* JADX INFO: renamed from: n */
    public TextView f10874n;

    /* JADX INFO: renamed from: o */
    public ImageView f10875o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasicCapsuleAdaptor(Context context, BasicCapsule capsule, Runnable onServiceCloseCallback, Function1 onCapsuleExecuteCallback) {
        super(context, onServiceCloseCallback, onCapsuleExecuteCallback);
        AbstractC6405j.m14278f(capsule, "capsule");
        AbstractC6405j.m14278f(onServiceCloseCallback, "onServiceCloseCallback");
        AbstractC6405j.m14278f(onCapsuleExecuteCallback, "onCapsuleExecuteCallback");
        this.f10872l = capsule;
    }

    /* JADX INFO: renamed from: A */
    public Function0 mo5721A() {
        return getF10872l().f12023i;
    }

    /* JADX INFO: renamed from: B */
    public CapsuleType mo5722B() {
        return getF10872l().f12020f;
    }

    /* JADX INFO: renamed from: C */
    public void mo5723C() {
        if (Rune.f13068j0) {
            return;
        }
        LinearLayout linearLayout = this.f10873m;
        if (linearLayout != null) {
            linearLayout.setBackground(AbstractC11227oc.m20516a(this.f10860a, R.drawable.ai_select_awesome_capsule_background));
        } else {
            AbstractC6405j.m14283k("layout");
            throw null;
        }
    }

    /* JADX INFO: renamed from: D */
    public void mo5724D() {
        mo5723C();
        TextView textView = this.f10874n;
        if (textView == null) {
            AbstractC6405j.m14283k("titleView");
            throw null;
        }
        String string = textView.getContext().getResources().getString(R.string.capsule_role_button);
        AbstractC6405j.m14277e(string, "getString(...)");
        AbstractC3898n0.m11322h(textView, new RoleDescriptionAccessibilityDelegate(string));
        textView.setTextColor(textView.getContext().getColor(R.color.capture_ai_header_title_text_color));
        ImageView imageView = this.f10875o;
        if (imageView == null) {
            AbstractC6405j.m14283k("imageView");
            throw null;
        }
        CapsuleIconResolver capsuleIconResolver = CapsuleIconResolver.f12425a;
        Uri uriMo5550n = mo5550n();
        capsuleIconResolver.getClass();
        imageView.setImageTintList(CapsuleIconResolver.m6078c(uriMo5550n) ? null : ColorStateList.valueOf(this.f10860a.getColor(R.color.capture_ai_icon_color)));
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.AbstractCapsuleAdaptor
    /* JADX INFO: renamed from: h */
    public final BasicCapsuleView mo5546h(LinearLayout capsuleLayout, int i11) {
        AbstractC6405j.m14278f(capsuleLayout, "capsuleLayout");
        View viewInflate = LayoutInflater.from(this.f10860a).inflate(Rune.f13068j0 ? R.layout.ai_select_capsule_basic_capsule_view_nudge : R.layout.ai_select_capsule_basic_capsule_view_basic, (ViewGroup) capsuleLayout, false);
        AbstractC6405j.m14276d(viewInflate, "null cannot be cast to non-null type com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.BasicCapsuleView");
        BasicCapsuleView basicCapsuleView = (BasicCapsuleView) viewInflate;
        View viewFindViewById = basicCapsuleView.findViewById(R.id.capture_ai_bottom_action);
        AbstractC6405j.m14277e(viewFindViewById, "findViewById(...)");
        this.f10873m = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = basicCapsuleView.findViewById(R.id.capture_ai_bottom_action_text);
        ((TextView) viewFindViewById2).setText(mo5551s());
        AbstractC6405j.m14277e(viewFindViewById2, "apply(...)");
        this.f10874n = (TextView) viewFindViewById2;
        View viewFindViewById3 = basicCapsuleView.findViewById(R.id.capture_ai_bottom_action_icon);
        ImageView imageView = (ImageView) viewFindViewById3;
        CapsuleIconResolver capsuleIconResolver = CapsuleIconResolver.f12425a;
        Context context = imageView.getContext();
        AbstractC6405j.m14277e(context, "getContext(...)");
        Uri uriMo5550n = mo5550n();
        capsuleIconResolver.getClass();
        C7464a c7464aM6076a = CapsuleIconResolver.m6076a(context, uriMo5550n);
        if (c7464aM6076a != null) {
            imageView.setImageDrawable(c7464aM6076a);
        } else {
            imageView.setImageURI(mo5550n());
        }
        AbstractC6405j.m14277e(viewFindViewById3, "apply(...)");
        this.f10875o = (ImageView) viewFindViewById3;
        FocusStrokeUtil.f12431a.getClass();
        FocusStrokeUtil.m6087a(basicCapsuleView, false);
        basicCapsuleView.setOnClickListener(new ViewOnClickListenerC0248f(28, this));
        basicCapsuleView.setContentDescription(mo5551s());
        ViewHelper.m6754a(basicCapsuleView);
        mo5724D();
        AbstractCapsuleAdaptor.m5708e(basicCapsuleView);
        basicCapsuleView.invalidate();
        this.f10868i = basicCapsuleView;
        return basicCapsuleView;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.AbstractCapsuleAdaptor
    /* JADX INFO: renamed from: j */
    public String mo5547j() {
        return AbstractC7332o.m15727O(mo5727z(), ",", null, null, null, 62);
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.AbstractCapsuleAdaptor
    /* JADX INFO: renamed from: k */
    public final Runnable mo5548k() {
        return new RunnableC10523f1(10, this);
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.AbstractCapsuleAdaptor
    /* JADX INFO: renamed from: l */
    public String mo5549l() {
        return mo5722B().name();
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.AbstractCapsuleAdaptor
    /* JADX INFO: renamed from: n */
    public Uri mo5550n() {
        return getF10872l().f12022h;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.AbstractCapsuleAdaptor
    /* JADX INFO: renamed from: s */
    public String mo5551s() {
        return getF10872l().f12019e;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.AbstractCapsuleAdaptor
    /* JADX INFO: renamed from: t */
    public void mo5552t() {
        mo5721A().invoke();
        this.f10865f.m5808a(mo5722B(), mo5726y());
        this.f10862c.invoke(mo5727z());
        if (mo5726y() == ActionType.ADD_TO_NOTE) {
            this.f10861b.run();
        }
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public BasicCapsule getF10872l() {
        return this.f10872l;
    }

    /* JADX INFO: renamed from: y */
    public ActionType mo5726y() {
        return getF10872l().f12026c;
    }

    /* JADX INFO: renamed from: z */
    public List mo5727z() {
        return getF10872l().f12021g;
    }
}
