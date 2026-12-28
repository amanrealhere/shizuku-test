package com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor;

import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.SeslProgressBar;
import com.samsung.android.app.sdk.deepsky.textextraction.entity.EntityType;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.BasicCapsuleView;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.EntityCapsuleAdaptor;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.observer.CapsuleStatusObservable;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.popupview.PopupCapsuleListDrawHelper;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.EntityCapsule;
import com.samsung.android.app.smartcapture.aiassist.p061vi.AiSelectAnimator;
import com.samsung.android.app.smartcapture.aiassist.util.CommonUtil;
import com.samsung.android.app.smartcapture.aiassist.util.FocusStrokeUtil;
import com.samsung.android.app.smartcapture.aiassist.view.capsule.CustomMaxHeightScrollView;
import com.samsung.android.app.smartcapture.baseutil.analytics.intelligentanalytics.UserInteractionIAManager;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.baseutil.view.ViewHelper;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import p008a7.C0153r;
import p491v.RunnableC10523f1;
import p522w9.AbstractC11227oc;
import p527wj.RunnableC11458c;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/adaptor/EntityCapsuleAdaptor;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/adaptor/AbstractCapsuleAdaptor;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/observer/CapsuleStatusObservable;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public class EntityCapsuleAdaptor extends AbstractCapsuleAdaptor implements CapsuleStatusObservable {

    /* JADX INFO: renamed from: r */
    public static final /* synthetic */ int f10879r = 0;

    /* JADX INFO: renamed from: l */
    public final EntityCapsule f10880l;

    /* JADX INFO: renamed from: m */
    public final Function1 f10881m;

    /* JADX INFO: renamed from: n */
    public PopupCapsuleListDrawHelper f10882n;

    /* JADX INFO: renamed from: o */
    public boolean f10883o;

    /* JADX INFO: renamed from: p */
    public final LoggerBase f10884p;

    /* JADX INFO: renamed from: q */
    public final ArrayList f10885q;

    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f10886a;

        static {
            int[] iArr = new int[EntityType.values().length];
            try {
                iArr[EntityType.BANK_ACCOUNT_NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EntityType.EMAIL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EntityType.ADDRESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EntityType.DATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EntityType.FLIGHT_NUMBER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EntityType.URL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EntityType.PHONE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EntityType.DATE_TIME.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[EntityType.UNIT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            f10886a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EntityCapsuleAdaptor(Context context, EntityCapsule capsule, Runnable onServiceCloseCallback, Function1 onCapsuleExecuteCallback, Function1 dismissMoreMenuCallback) {
        super(context, onServiceCloseCallback, onCapsuleExecuteCallback);
        AbstractC6405j.m14278f(capsule, "capsule");
        AbstractC6405j.m14278f(onServiceCloseCallback, "onServiceCloseCallback");
        AbstractC6405j.m14278f(onCapsuleExecuteCallback, "onCapsuleExecuteCallback");
        AbstractC6405j.m14278f(dismissMoreMenuCallback, "dismissMoreMenuCallback");
        this.f10880l = capsule;
        this.f10881m = dismissMoreMenuCallback;
        Logger.f13199a.getClass();
        this.f10884p = Logger.Companion.m6513b("EntityCapsuleAdaptor");
        this.f10885q = new ArrayList();
    }

    /* JADX INFO: renamed from: A */
    public final void m5729A() {
        if (!getF10895s().f12038n) {
            switch (WhenMappings.f10886a[EntityType.INSTANCE.toEntityType(getF10895s().f12033i).ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                    this.f10861b.run();
                    break;
            }
        }
        Context context = this.f10860a;
        AbstractC6405j.m14276d(context, "null cannot be cast to non-null type android.app.Activity");
        SeslProgressBar seslProgressBar = (SeslProgressBar) ((Activity) context).findViewById(R.id.progress_default);
        if (seslProgressBar != null) {
            seslProgressBar.setVisibility(0);
            seslProgressBar.bringToFront();
        }
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.observer.CapsuleStatusObservable
    /* JADX INFO: renamed from: b */
    public final void mo5730b() {
        Context context = this.f10860a;
        AbstractC6405j.m14276d(context, "null cannot be cast to non-null type android.app.Activity");
        SeslProgressBar seslProgressBar = (SeslProgressBar) ((Activity) context).findViewById(R.id.progress_default);
        if (seslProgressBar != null) {
            seslProgressBar.setVisibility(8);
        }
        if (this.f10883o) {
            m5732y();
        }
        PopupCapsuleListDrawHelper popupCapsuleListDrawHelper = this.f10882n;
        if (popupCapsuleListDrawHelper != null) {
            CustomMaxHeightScrollView customMaxHeightScrollView = (CustomMaxHeightScrollView) popupCapsuleListDrawHelper.m5764d().findViewById(R.id.entity_scroll_view);
            AiSelectAnimator aiSelectAnimator = AiSelectAnimator.f12476a;
            AbstractC6405j.m14275c(customMaxHeightScrollView);
            boolean z9 = popupCapsuleListDrawHelper.f11048k;
            C0153r c0153r = new C0153r(17, popupCapsuleListDrawHelper);
            aiSelectAnimator.getClass();
            AiSelectAnimator.m6111d(customMaxHeightScrollView, z9, c0153r);
        }
        this.f10882n = null;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.AbstractCapsuleAdaptor
    /* JADX INFO: renamed from: h */
    public final BasicCapsuleView mo5546h(LinearLayout capsuleLayout, int i11) {
        AbstractC6405j.m14278f(capsuleLayout, "capsuleLayout");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f10860a);
        ArrayList arrayList = this.f10885q;
        arrayList.clear();
        arrayList.add(getF10895s());
        boolean z9 = Rune.f13068j0;
        final int i12 = 0;
        View viewInflate = layoutInflaterFrom.inflate(z9 ? R.layout.ai_select_capsule_entity_capsule_view_nudge : R.layout.ai_select_capsule_entity_capsule_view_basic, (ViewGroup) capsuleLayout, false);
        AbstractC6405j.m14276d(viewInflate, "null cannot be cast to non-null type com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.EntityCapsuleView");
        EntityCapsuleView entityCapsuleView = (EntityCapsuleView) viewInflate;
        entityCapsuleView.setContentDescription(getF10895s().f12029e);
        ViewHelper.m6754a(entityCapsuleView);
        LinearLayout linearLayout = (LinearLayout) entityCapsuleView.findViewById(R.id.capture_ai_bottom_action);
        if (!z9) {
            linearLayout.setBackground(AbstractC11227oc.m20516a(linearLayout.getContext(), R.drawable.ai_select_awesome_capsule_background));
        }
        final int i13 = 2;
        linearLayout.setImportantForAccessibility(2);
        TextView textView = (TextView) linearLayout.findViewById(R.id.capture_ai_bottom_action_text);
        textView.setImportantForAccessibility(2);
        if (Rune.f12992A0) {
            textView.setText(getF10895s().f12032h);
        } else {
            textView.setText(getF10895s().f12029e);
        }
        textView.setTextColor(linearLayout.getContext().getColor(R.color.capture_ai_header_title_text_color));
        ImageView imageView = (ImageView) linearLayout.findViewById(R.id.capture_ai_bottom_action_icon);
        Icon icon = getF10895s().f12037m;
        if (icon != null) {
            imageView.setImageIcon(icon);
            imageView.setImageTintList(null);
        } else {
            imageView.setImageURI(getF10895s().f12035k);
            CommonUtil commonUtil = CommonUtil.f12429a;
            String str = getF10895s().f12033i;
            commonUtil.getClass();
            imageView.setImageTintList(CommonUtil.m6083d(str) ? null : ColorStateList.valueOf(imageView.getContext().getColor(R.color.capture_ai_icon_color)));
        }
        String str2 = getF10895s().f12033i;
        final int i14 = 1;
        boolean z11 = getF10895s().f12037m != null;
        CommonUtil commonUtil2 = CommonUtil.f12429a;
        String str3 = getF10895s().f12033i;
        commonUtil2.getClass();
        boolean zM6083d = CommonUtil.m6083d(str3);
        boolean z12 = imageView.getImageTintList() != null;
        this.f10884p.mo6511c("drawCapsule icon: entityType=" + str2 + ", fromActionIcon=" + z11 + ", appIconSupported=" + zM6083d + ", tinted=" + z12 + ", icon=" + getF10895s().f12035k, new Object[0]);
        LinearLayout linearLayout2 = (LinearLayout) linearLayout.findViewById(R.id.capture_ai_capsule_collapse_layout);
        ViewHelper.m6754a(linearLayout2);
        FocusStrokeUtil.f12431a.getClass();
        FocusStrokeUtil.m6087a(linearLayout2, false);
        linearLayout2.setOnClickListener(new View.OnClickListener(this) { // from class: yg.a

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ EntityCapsuleAdaptor f47374b;

            {
                this.f47374b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i15 = i12;
                EntityCapsuleAdaptor entityCapsuleAdaptor = this.f47374b;
                switch (i15) {
                    case 0:
                        int i16 = EntityCapsuleAdaptor.f10879r;
                        if (entityCapsuleAdaptor.f10868i != null) {
                            int i17 = EntityCapsuleAdaptor.f10879r;
                            entityCapsuleAdaptor.mo5730b();
                        }
                        break;
                    case 1:
                        int i18 = EntityCapsuleAdaptor.f10879r;
                        BasicCapsuleView basicCapsuleView = entityCapsuleAdaptor.f10868i;
                        if (basicCapsuleView != null) {
                            new RunnableC11458c(7, entityCapsuleAdaptor, basicCapsuleView).run();
                        }
                        break;
                    default:
                        int i19 = EntityCapsuleAdaptor.f10879r;
                        entityCapsuleAdaptor.m5733z(entityCapsuleAdaptor.getF10895s());
                        break;
                }
            }
        });
        LinearLayout linearLayout3 = (LinearLayout) linearLayout.findViewById(R.id.capture_ai_capsule_expand_layout);
        ViewHelper.m6754a(linearLayout3);
        FocusStrokeUtil.m6087a(linearLayout3, false);
        linearLayout3.setOnClickListener(new View.OnClickListener(this) { // from class: yg.a

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ EntityCapsuleAdaptor f47374b;

            {
                this.f47374b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i15 = i14;
                EntityCapsuleAdaptor entityCapsuleAdaptor = this.f47374b;
                switch (i15) {
                    case 0:
                        int i16 = EntityCapsuleAdaptor.f10879r;
                        if (entityCapsuleAdaptor.f10868i != null) {
                            int i17 = EntityCapsuleAdaptor.f10879r;
                            entityCapsuleAdaptor.mo5730b();
                        }
                        break;
                    case 1:
                        int i18 = EntityCapsuleAdaptor.f10879r;
                        BasicCapsuleView basicCapsuleView = entityCapsuleAdaptor.f10868i;
                        if (basicCapsuleView != null) {
                            new RunnableC11458c(7, entityCapsuleAdaptor, basicCapsuleView).run();
                        }
                        break;
                    default:
                        int i19 = EntityCapsuleAdaptor.f10879r;
                        entityCapsuleAdaptor.m5733z(entityCapsuleAdaptor.getF10895s());
                        break;
                }
            }
        });
        ImageView imageView2 = (ImageView) linearLayout.findViewById(R.id.capture_ai_bottom_expand_icon);
        imageView2.setImageTintList(ColorStateList.valueOf(imageView2.getContext().getColor(R.color.capture_ai_icon_color)));
        FocusStrokeUtil.m6087a(entityCapsuleView, false);
        entityCapsuleView.setOnClickListener(new View.OnClickListener(this) { // from class: yg.a

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ EntityCapsuleAdaptor f47374b;

            {
                this.f47374b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i15 = i13;
                EntityCapsuleAdaptor entityCapsuleAdaptor = this.f47374b;
                switch (i15) {
                    case 0:
                        int i16 = EntityCapsuleAdaptor.f10879r;
                        if (entityCapsuleAdaptor.f10868i != null) {
                            int i17 = EntityCapsuleAdaptor.f10879r;
                            entityCapsuleAdaptor.mo5730b();
                        }
                        break;
                    case 1:
                        int i18 = EntityCapsuleAdaptor.f10879r;
                        BasicCapsuleView basicCapsuleView = entityCapsuleAdaptor.f10868i;
                        if (basicCapsuleView != null) {
                            new RunnableC11458c(7, entityCapsuleAdaptor, basicCapsuleView).run();
                        }
                        break;
                    default:
                        int i19 = EntityCapsuleAdaptor.f10879r;
                        entityCapsuleAdaptor.m5733z(entityCapsuleAdaptor.getF10895s());
                        break;
                }
            }
        });
        AbstractCapsuleAdaptor.m5708e(entityCapsuleView);
        this.f10868i = entityCapsuleView;
        return entityCapsuleView;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.AbstractCapsuleAdaptor
    /* JADX INFO: renamed from: j */
    public final String mo5547j() {
        return AbstractC7332o.m15727O(getF10895s().f12031g, ",", null, null, null, 62);
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.AbstractCapsuleAdaptor
    /* JADX INFO: renamed from: k */
    public final Runnable mo5548k() {
        return new RunnableC10523f1(11, this);
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.AbstractCapsuleAdaptor
    /* JADX INFO: renamed from: l */
    public final String mo5549l() {
        return getF10895s().f12024a.name();
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.AbstractCapsuleAdaptor
    /* JADX INFO: renamed from: n */
    public final Uri mo5550n() {
        return getF10895s().f12035k;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.AbstractCapsuleAdaptor
    /* JADX INFO: renamed from: s */
    public final String mo5551s() {
        return getF10895s().f12029e;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.AbstractCapsuleAdaptor
    /* JADX INFO: renamed from: t */
    public final void mo5552t() {
        getF10895s().f12036l.invoke();
        this.f10865f.m5808a(getF10895s().f12024a, getF10895s().f12030f);
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.AbstractCapsuleAdaptor
    /* JADX INFO: renamed from: u */
    public final void mo5718u() {
        UserInteractionIAManager.f12865g.getClass();
        Context context = this.f10860a;
        UserInteractionIAManager.Companion.m6210a(context).m6208c(mo5549l());
        UserInteractionIAManager.Companion.m6210a(context).m6209d(mo5547j());
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public EntityCapsule getF10895s() {
        return this.f10880l;
    }

    /* JADX INFO: renamed from: y */
    public final void m5732y() {
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        FrameLayout frameLayout;
        this.f10883o = false;
        BasicCapsuleView basicCapsuleView = this.f10868i;
        if (basicCapsuleView != null && (frameLayout = (FrameLayout) basicCapsuleView.findViewById(R.id.capture_ai_padding_end)) != null) {
            frameLayout.setVisibility(8);
        }
        BasicCapsuleView basicCapsuleView2 = this.f10868i;
        if (basicCapsuleView2 != null && (linearLayout2 = (LinearLayout) basicCapsuleView2.findViewById(R.id.capture_ai_capsule_expand_layout)) != null) {
            linearLayout2.setVisibility(0);
        }
        BasicCapsuleView basicCapsuleView3 = this.f10868i;
        if (basicCapsuleView3 == null || (linearLayout = (LinearLayout) basicCapsuleView3.findViewById(R.id.capture_ai_capsule_collapse_layout)) == null) {
            return;
        }
        linearLayout.setVisibility(8);
    }

    /* JADX INFO: renamed from: z */
    public final void m5733z(EntityCapsule capsule) {
        AbstractC6405j.m14278f(capsule, "capsule");
        mo5718u();
        mo5552t();
        this.f10862c.invoke(capsule.f12031g);
        m5729A();
    }
}
