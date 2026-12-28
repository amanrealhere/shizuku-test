package com.samsung.android.aidrawing.settings;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.style.ClickableSpan;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.preference.Preference;
import androidx.preference.PreferenceViewHolder;
import com.samsung.android.aidrawing.common.rune.AiDrawingRune;
import com.samsung.android.aidrawing.common.utils.DeviceUtils;
import com.samsung.android.aidrawing.saccount.AiFeatureController;
import com.samsung.android.aidrawing.settings.utils.AgreementLinkify;
import com.samsung.android.app.smartcapture.R;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p566xx.AbstractC12165o;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/aidrawing/settings/AiDrawingCustomViewPreference;", "Landroidx/preference/Preference;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class AiDrawingCustomViewPreference extends Preference {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AiDrawingCustomViewPreference(Context context) {
        this(context, null, 0, 6, null);
        AbstractC6405j.m14278f(context, "context");
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: o */
    public final void mo1620o(PreferenceViewHolder holder) {
        String string;
        AbstractC6405j.m14278f(holder, "holder");
        super.mo1620o(holder);
        DeviceUtils.f8709a.getClass();
        boolean zEqualsIgnoreCase = "KOREA".equalsIgnoreCase(DeviceUtils.f8710b);
        Context context = this.f2565a;
        if (zEqualsIgnoreCase) {
            View viewM1662q = holder.m1662q(R.id.when_you_generate_desc_text_view);
            AbstractC6405j.m14276d(viewM1662q, "null cannot be cast to non-null type android.widget.TextView");
            ((TextView) viewM1662q).setText(context.getString(R.string.ai_drawing_desc_when_you_generate_kor));
        }
        View viewM1662q2 = holder.m1662q(R.id.ai_drawing_desc_unleash_your_creativity_text_view);
        AbstractC6405j.m14276d(viewM1662q2, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) viewM1662q2;
        AiDrawingRune.f8676a.getClass();
        boolean z9 = AiDrawingRune.f8680e;
        if (z9 && AiDrawingRune.f8678c) {
            string = context.getString(R.string.ai_drawing_desc_unleash_your_creativity_chn);
            AbstractC6405j.m14275c(string);
        } else if (z9) {
            string = context.getString(R.string.ai_drawing_desc_unleash_your_creativity);
            AbstractC6405j.m14275c(string);
        } else if (AiDrawingRune.f8678c) {
            string = context.getString(R.string.ai_drawing_desc_unleash_your_creativity_for_non_spen_chn);
            AbstractC6405j.m14275c(string);
        } else {
            string = context.getString(R.string.ai_drawing_desc_unleash_your_creativity_for_non_spen);
            AbstractC6405j.m14275c(string);
        }
        textView.setText(string);
        View viewM1662q3 = holder.m1662q(R.id.settings_check_our_privacy_text_view);
        AbstractC6405j.m14276d(viewM1662q3, "null cannot be cast to non-null type android.widget.TextView");
        String string2 = context.getString(R.string.ai_drawing_desc_check_our_privacy);
        AbstractC6405j.m14277e(string2, "getString(...)");
        String strM21664S = AbstractC12165o.m21664S(string2, "%1$s", string2);
        String strM21666U = AbstractC12165o.m21666U(strM21664S, "%2$s", strM21664S);
        String strM21664S2 = AbstractC12165o.m21664S(string2, "%3$s", string2);
        String strM21666U2 = AbstractC12165o.m21666U(strM21664S2, "%4$s", strM21664S2);
        ArrayList arrayList = new ArrayList();
        arrayList.add(strM21666U);
        arrayList.add(strM21666U2);
        ClickableSpan clickableSpan = new ClickableSpan() { // from class: com.samsung.android.aidrawing.settings.AiDrawingCustomViewPreference$linkify$clickableSpanForPrivacyNotice$1
            @Override // android.text.style.ClickableSpan
            public final void onClick(View widget) {
                AbstractC6405j.m14278f(widget, "widget");
                Context context2 = this.f9453a.f2565a;
                Intent intent = new Intent();
                intent.setAction("android.intent.action.VIEW");
                AiFeatureController aiFeatureController = AiFeatureController.f9390a;
                AbstractC6405j.m14277e(context2, "getContext(...)");
                aiFeatureController.getClass();
                intent.setData(Uri.parse(AiFeatureController.m4994b(context2, "PN")));
                intent.addFlags(268435456);
                context2.startActivity(intent);
            }
        };
        ClickableSpan clickableSpan2 = new ClickableSpan() { // from class: com.samsung.android.aidrawing.settings.AiDrawingCustomViewPreference$linkify$clickableSpanForTermsAndConditions$1
            @Override // android.text.style.ClickableSpan
            public final void onClick(View widget) {
                AbstractC6405j.m14278f(widget, "widget");
                Context context2 = this.f9454a.f2565a;
                Intent intent = new Intent();
                intent.setAction("android.intent.action.VIEW");
                AiFeatureController aiFeatureController = AiFeatureController.f9390a;
                AbstractC6405j.m14277e(context2, "getContext(...)");
                aiFeatureController.getClass();
                intent.setData(Uri.parse(AiFeatureController.m4994b(context2, "TC")));
                intent.addFlags(268435456);
                context2.startActivity(intent);
            }
        };
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(clickableSpan);
        arrayList2.add(clickableSpan2);
        AgreementLinkify agreementLinkify = AgreementLinkify.f9483a;
        String str = String.format(string2, Arrays.copyOf(new Object[]{"", "", "", ""}, 4));
        agreementLinkify.getClass();
        AgreementLinkify.m5039a((TextView) viewM1662q3, str, arrayList, arrayList2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AiDrawingCustomViewPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        AbstractC6405j.m14278f(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiDrawingCustomViewPreference(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        AbstractC6405j.m14278f(context, "context");
        this.f2589y2 = R.layout.ai_drawing_custom_view_preference;
    }

    public /* synthetic */ AiDrawingCustomViewPreference(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
