package com.samsung.android.app.smartcapture.aiassist.contextual;

import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.ColorStateList;
import android.net.Uri;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.ImageView;
import android.widget.TextView;
import bh.ViewOnClickListenerC1132b;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.BasicCapsuleView;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.usage.CapsuleUsageManager;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.MultimodalEntityCapsule;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.TranslateCapsule;
import com.samsung.android.app.smartcapture.aiassist.util.CapsuleIconResolver;
import com.samsung.android.app.smartcapture.aiassist.util.FocusStrokeUtil;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.baseutil.view.ViewHelper;
import com.samsung.android.app.smartcapture.solution.model.Classification;
import com.samsung.android.app.smartcapture.solution.model.MultimodalEntity;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sesl.AIPresenceView.AIPresenceViewPreset;
import com.samsung.android.sesl.AIPresenceView.PresetType;
import com.samsung.android.sesl.widget.AIPresenceView;
import eg.ViewOnClickListenerC4263a;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mh.RunnableC7272e;
import p314n3.C7464a;
import p526wg.C11449a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u00020\u0001:\u0001&B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0016\u001a\u00020\u000f8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u001e\u001a\u00020\u00178\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010%\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006'"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/contextual/ContextualCapsuleView;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/adaptor/BasicCapsuleView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "getContextualActionName", "()Ljava/lang/String;", "Lcom/samsung/android/app/smartcapture/aiassist/contextual/ContextualCapsuleType;", "d", "Lcom/samsung/android/app/smartcapture/aiassist/contextual/ContextualCapsuleType;", "getContextualCapsuleActionType", "()Lcom/samsung/android/app/smartcapture/aiassist/contextual/ContextualCapsuleType;", "setContextualCapsuleActionType", "(Lcom/samsung/android/app/smartcapture/aiassist/contextual/ContextualCapsuleType;)V", "contextualCapsuleActionType", "Lcom/samsung/android/app/smartcapture/aiassist/contextual/ContextualCapsulePriority;", "e", "Lcom/samsung/android/app/smartcapture/aiassist/contextual/ContextualCapsulePriority;", "getPriority", "()Lcom/samsung/android/app/smartcapture/aiassist/contextual/ContextualCapsulePriority;", "setPriority", "(Lcom/samsung/android/app/smartcapture/aiassist/contextual/ContextualCapsulePriority;)V", "priority", "f", "I", "getDisplayingStatus", "()I", "setDisplayingStatus", "(I)V", "displayingStatus", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ContextualCapsuleView extends BasicCapsuleView {

    /* JADX INFO: renamed from: s */
    public static final /* synthetic */ int f10247s = 0;

    /* JADX INFO: renamed from: b */
    public final LoggerBase f10248b;

    /* JADX INFO: renamed from: c */
    public final CapsuleUsageManager f10249c;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public ContextualCapsuleType contextualCapsuleActionType;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public ContextualCapsulePriority priority;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public int displayingStatus;

    @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/contextual/ContextualCapsuleView$Companion;", "", "<init>", "()V", "VIEW_NOT_DISPLAYED", "", "VIEW_ANIMATION_RUNNING", "VIEW_ANIMATION_DONE", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f10253a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f10254b;

        static {
            int[] iArr = new int[Classification.values().length];
            try {
                iArr[Classification.BOARDING_PASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Classification.MEMBERSHIP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Classification.COUPON.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f10253a = iArr;
            int[] iArr2 = new int[ContextualCapsuleType.values().length];
            try {
                iArr2[ContextualCapsuleType.CONTEXTUAL_TRANSLATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[ContextualCapsuleType.CONTEXTUAL_ADD_TO_WALLET.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[ContextualCapsuleType.CONTEXTUAL_REWIND.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[ContextualCapsuleType.CONTEXTUAL_SAVE_SCREENSHOT.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[ContextualCapsuleType.CONTEXTUAL_ADD_EVENT.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            f10254b = iArr2;
        }
    }

    static {
        new Companion(0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContextualCapsuleView(Context context) {
        super(context, null, 0, 6, null);
        AbstractC6405j.m14278f(context, "context");
        Logger.f13199a.getClass();
        this.f10248b = Logger.Companion.m6513b("ContextualCapsuleView");
        Context context2 = getContext();
        AbstractC6405j.m14277e(context2, "getContext(...)");
        this.f10249c = new CapsuleUsageManager(context2);
    }

    /* JADX INFO: renamed from: a */
    public final void m5556a() {
        AIPresenceView aIPresenceView;
        if (!Rune.f13068j0 || (aIPresenceView = (AIPresenceView) findViewById(R.id.nudgeView)) == null) {
            return;
        }
        AIPresenceView.Preset preset = AIPresenceViewPreset.INSTANCE.getPreset(PresetType.NUDGE);
        if (preset != null) {
            aIPresenceView.setLightsViewData(preset.getLights(), preset.getViewData());
        }
        aIPresenceView.setClipToOutline(true);
        TypedValue typedValue = new TypedValue();
        aIPresenceView.getContext().getTheme().resolveAttribute(R.attr.seslSmallTouchAnimator, typedValue, true);
        aIPresenceView.setStateListAnimator(AnimatorInflater.loadStateListAnimator(aIPresenceView.getContext(), typedValue.resourceId));
    }

    /* JADX INFO: renamed from: b */
    public final void m5557b(MultimodalEntityCapsule multimodalEntityCapsule, MultimodalEntity multimodalEntity) {
        ContextualCapsuleType.Companion companion = ContextualCapsuleType.INSTANCE;
        Classification classification = multimodalEntity.f16688c;
        companion.getClass();
        setContextualCapsuleActionType(ContextualCapsuleType.Companion.m5555a(classification));
        ContextualCapsulePriority.Companion companion2 = ContextualCapsulePriority.INSTANCE;
        ContextualCapsuleType contextualCapsuleActionType = getContextualCapsuleActionType();
        companion2.getClass();
        setPriority(ContextualCapsulePriority.Companion.m5554a(contextualCapsuleActionType));
        this.f10248b.mo6511c("initWithCapsule: category " + classification + " to " + getContextualCapsuleActionType(), new Object[0]);
        TextView textView = (TextView) findViewById(R.id.nudge_capsule_text);
        String str = multimodalEntityCapsule.f12049e;
        textView.setText(str);
        setContentDescription(str);
        textView.semSetHoverPopupType(0);
        ViewHelper.m6754a(this);
        ImageView imageView = (ImageView) findViewById(R.id.capture_ai_bottom_action_icon);
        CapsuleIconResolver capsuleIconResolver = CapsuleIconResolver.f12425a;
        Uri uri = multimodalEntityCapsule.f12051g;
        capsuleIconResolver.getClass();
        if (!CapsuleIconResolver.m6078c(uri)) {
            imageView.setImageTintList(ColorStateList.valueOf(imageView.getContext().getColor(R.color.capture_ai_icon_color)));
        }
        Context context = imageView.getContext();
        AbstractC6405j.m14277e(context, "getContext(...)");
        C7464a c7464aM6076a = CapsuleIconResolver.m6076a(context, uri);
        if (c7464aM6076a != null) {
            imageView.setImageDrawable(c7464aM6076a);
        } else {
            imageView.setImageURI(uri);
        }
        FocusStrokeUtil.f12431a.getClass();
        FocusStrokeUtil.m6087a(this, false);
        setOnClickListener(new ViewOnClickListenerC4263a(this, multimodalEntityCapsule, multimodalEntity, 1));
        m5556a();
    }

    /* JADX INFO: renamed from: c */
    public final void m5558c(TranslateCapsule capsule, RunnableC7272e translateRunnable) {
        AbstractC6405j.m14278f(capsule, "capsule");
        AbstractC6405j.m14278f(translateRunnable, "translateRunnable");
        setContextualCapsuleActionType(ContextualCapsuleType.CONTEXTUAL_TRANSLATION);
        ContextualCapsulePriority.Companion companion = ContextualCapsulePriority.INSTANCE;
        ContextualCapsuleType contextualCapsuleActionType = getContextualCapsuleActionType();
        companion.getClass();
        setPriority(ContextualCapsulePriority.Companion.m5554a(contextualCapsuleActionType));
        this.f10248b.mo6511c("initWithCapsule: " + getContextualCapsuleActionType(), new Object[0]);
        TextView textView = (TextView) findViewById(R.id.nudge_capsule_text);
        String str = capsule.f12019e;
        textView.setText(str);
        setContentDescription(str);
        textView.semSetHoverPopupType(0);
        ViewHelper.m6754a(this);
        ImageView imageView = (ImageView) findViewById(R.id.capture_ai_bottom_action_icon);
        imageView.setImageURI(capsule.f12022h);
        imageView.setImageTintList(ColorStateList.valueOf(imageView.getContext().getColor(R.color.capture_ai_icon_color)));
        FocusStrokeUtil.f12431a.getClass();
        FocusStrokeUtil.m6087a(this, false);
        setOnClickListener(new ViewOnClickListenerC4263a(this, capsule, translateRunnable, 2));
        m5556a();
    }

    /* JADX INFO: renamed from: d */
    public final void m5559d(List list) {
        setContextualCapsuleActionType(ContextualCapsuleType.CONTEXTUAL_REWIND);
        ContextualCapsulePriority.Companion companion = ContextualCapsulePriority.INSTANCE;
        ContextualCapsuleType contextualCapsuleActionType = getContextualCapsuleActionType();
        companion.getClass();
        setPriority(ContextualCapsulePriority.Companion.m5554a(contextualCapsuleActionType));
        this.f10248b.mo6511c("initWithCapsule: " + getContextualCapsuleActionType(), new Object[0]);
        TextView textView = (TextView) findViewById(R.id.nudge_capsule_text);
        String string = getContext().getString(R.string.rewind_title);
        AbstractC6405j.m14277e(string, "getString(...)");
        textView.setText(string);
        setContentDescription(string);
        textView.semSetHoverPopupType(0);
        ViewHelper.m6754a(this);
        ImageView imageView = (ImageView) findViewById(R.id.capture_ai_bottom_action_icon);
        imageView.setImageResource(R.drawable.ic_timeline_play_square_stack);
        imageView.setImageTintList(ColorStateList.valueOf(imageView.getContext().getColor(R.color.capture_ai_icon_color)));
        FocusStrokeUtil.f12431a.getClass();
        FocusStrokeUtil.m6087a(this, false);
        setOnClickListener(new ViewOnClickListenerC1132b(10, this, list));
        m5556a();
    }

    /* JADX INFO: renamed from: e */
    public final void m5560e(C11449a c11449a) {
        setContextualCapsuleActionType(ContextualCapsuleType.CONTEXTUAL_SAVE_SCREENSHOT);
        ContextualCapsulePriority.Companion companion = ContextualCapsulePriority.INSTANCE;
        ContextualCapsuleType contextualCapsuleActionType = getContextualCapsuleActionType();
        companion.getClass();
        setPriority(ContextualCapsulePriority.Companion.m5554a(contextualCapsuleActionType));
        this.f10248b.mo6511c("initWithCapsule: " + getContextualCapsuleActionType(), new Object[0]);
        TextView textView = (TextView) findViewById(R.id.nudge_capsule_text);
        String string = getContext().getString(R.string.capsule_save_screenshot);
        AbstractC6405j.m14277e(string, "getString(...)");
        textView.setText(string);
        setContentDescription(string);
        textView.semSetHoverPopupType(0);
        ViewHelper.m6754a(this);
        ImageView imageView = (ImageView) findViewById(R.id.capture_ai_bottom_action_icon);
        imageView.setImageResource(R.drawable.ai_select_save_by_contextual_capsule);
        imageView.setImageTintList(ColorStateList.valueOf(imageView.getContext().getColor(R.color.capture_ai_icon_color)));
        FocusStrokeUtil.f12431a.getClass();
        FocusStrokeUtil.m6087a(this, false);
        setOnClickListener(new ViewOnClickListenerC1132b(9, c11449a, this));
        m5556a();
    }

    public final String getContextualActionName() {
        int i11 = WhenMappings.f10254b[getContextualCapsuleActionType().ordinal()];
        if (i11 == 1) {
            return "Translate";
        }
        String str = "Others";
        if (i11 != 2) {
            if (i11 == 3) {
                return "Rewind";
            }
            if (i11 != 4) {
                return i11 != 5 ? "Others" : "Add event";
            }
            return "Save screenshot";
        }
        Classification classification = getContextualCapsuleActionType().detail;
        if (classification == null) {
            AbstractC6405j.m14283k("detail");
            throw null;
        }
        int i12 = WhenMappings.f10253a[classification.ordinal()];
        if (i12 == 1) {
            str = "Boarding pass";
        } else if (i12 == 2) {
            str = "Membership";
        } else if (i12 == 3) {
            str = "Coupon";
        }
        return AbstractC2834b.m8493j("Add to Samsung Wallet(", str, ")");
    }

    public final ContextualCapsuleType getContextualCapsuleActionType() {
        ContextualCapsuleType contextualCapsuleType = this.contextualCapsuleActionType;
        if (contextualCapsuleType != null) {
            return contextualCapsuleType;
        }
        AbstractC6405j.m14283k("contextualCapsuleActionType");
        throw null;
    }

    public final int getDisplayingStatus() {
        return this.displayingStatus;
    }

    public final ContextualCapsulePriority getPriority() {
        ContextualCapsulePriority contextualCapsulePriority = this.priority;
        if (contextualCapsulePriority != null) {
            return contextualCapsulePriority;
        }
        AbstractC6405j.m14283k("priority");
        throw null;
    }

    public final void setContextualCapsuleActionType(ContextualCapsuleType contextualCapsuleType) {
        AbstractC6405j.m14278f(contextualCapsuleType, "<set-?>");
        this.contextualCapsuleActionType = contextualCapsuleType;
    }

    public final void setDisplayingStatus(int i11) {
        this.displayingStatus = i11;
    }

    public final void setPriority(ContextualCapsulePriority contextualCapsulePriority) {
        AbstractC6405j.m14278f(contextualCapsulePriority, "<set-?>");
        this.priority = contextualCapsulePriority;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContextualCapsuleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 4, null);
        AbstractC6405j.m14278f(context, "context");
        Logger.f13199a.getClass();
        this.f10248b = Logger.Companion.m6513b("ContextualCapsuleView");
        Context context2 = getContext();
        AbstractC6405j.m14277e(context2, "getContext(...)");
        this.f10249c = new CapsuleUsageManager(context2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContextualCapsuleView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        AbstractC6405j.m14278f(context, "context");
        Logger.f13199a.getClass();
        this.f10248b = Logger.Companion.m6513b("ContextualCapsuleView");
        Context context2 = getContext();
        AbstractC6405j.m14277e(context2, "getContext(...)");
        this.f10249c = new CapsuleUsageManager(context2);
    }
}
