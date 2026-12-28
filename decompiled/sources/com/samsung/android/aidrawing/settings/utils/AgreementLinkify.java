package com.samsung.android.aidrawing.settings.utils;

import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.widget.TextView;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.sesl.token.SeslTokenTypography;
import java.util.ArrayList;
import kotlin.Metadata;
import mu.AbstractC7333p;
import p566xx.AbstractC12165o;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/aidrawing/settings/utils/AgreementLinkify;", "", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class AgreementLinkify {

    /* JADX INFO: renamed from: a */
    public static final AgreementLinkify f9483a = new AgreementLinkify();

    private AgreementLinkify() {
    }

    /* JADX INFO: renamed from: a */
    public static void m5039a(TextView textView, String str, ArrayList arrayList, ArrayList arrayList2) {
        int style = Typeface.create(null, SeslTokenTypography.FontWeight.basic_token_sys_font_weight_600_semibold, false).getStyle();
        SpannableString spannableString = new SpannableString(str);
        int i11 = 0;
        for (Object obj : arrayList) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                AbstractC7333p.m15785o();
                throw null;
            }
            String str2 = (String) obj;
            int iM21646A = AbstractC12165o.m21646A(spannableString, str2, 0, false, 6);
            int length = str2.length() + iM21646A;
            if (iM21646A < 0 || length > spannableString.length()) {
                textView.setText(str);
                return;
            }
            spannableString.setSpan(arrayList2.get(i11), iM21646A, length, 33);
            spannableString.setSpan(new StyleSpan(style), iM21646A, length, 33);
            spannableString.setSpan(new ForegroundColorSpan(textView.getContext().getColor(R.color.screen_recorder_sound_setting_suggestion_title_color)), iM21646A, length, 33);
            i11 = i12;
        }
        textView.setText(spannableString);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }
}
