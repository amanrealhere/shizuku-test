package com.samsung.android.aidrawing.settings;

import af.C0244b;
import af.DialogInterfaceOnClickListenerC0245c;
import af.DialogInterfaceOnClickListenerC0246d;
import af.DialogInterfaceOnDismissListenerC0250h;
import af.DialogInterfaceOnShowListenerC0249g;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.ScrollView;
import android.widget.TextView;
import com.samsung.android.aidrawing.base.p054sa.AiDrawingSamsungAnalyticsUtils;
import com.samsung.android.aidrawing.base.p054sa.Event;
import com.samsung.android.aidrawing.base.p054sa.SaEvent;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.common.rune.AiDrawingRune;
import com.samsung.android.aidrawing.common.utils.DeviceUtils;
import com.samsung.android.aidrawing.databinding.AiDrawingFtuDialogBinding;
import com.samsung.android.aidrawing.saccount.AiFeatureController;
import com.samsung.android.aidrawing.settings.AiDrawingSettingsProvider;
import com.samsung.android.aidrawing.settings.utils.AgreementLinkify;
import com.samsung.android.app.smartcapture.R;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p210i4.AbstractC5631e;
import p566xx.AbstractC12165o;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/aidrawing/settings/AiDrawingFtuDialogActivity;", "Landroid/app/Activity;", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class AiDrawingFtuDialogActivity extends Activity {

    /* JADX INFO: renamed from: a */
    public final AiDrawingFtuDialog f9463a = new AiDrawingFtuDialog(this);

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        AiDrawingFtuDialogBinding aiDrawingFtuDialogBinding;
        TextView textView;
        AiDrawingFtuDialogBinding aiDrawingFtuDialogBinding2;
        TextView textView2;
        ViewTreeObserver viewTreeObserver;
        super.onCreate(bundle);
        AiDrawingSamsungAnalyticsUtils aiDrawingSamsungAnalyticsUtils = AiDrawingSamsungAnalyticsUtils.f8400a;
        String stringExtra = getIntent().getStringExtra("ftu_status");
        aiDrawingSamsungAnalyticsUtils.getClass();
        AiDrawingSamsungAnalyticsUtils.m4798h(stringExtra);
        int i11 = 0;
        final C0244b c0244b = new C0244b(0);
        final AiDrawingFtuDialog aiDrawingFtuDialog = this.f9463a;
        aiDrawingFtuDialog.getClass();
        LoggerBase loggerBase = aiDrawingFtuDialog.f9456b;
        loggerBase.m4853d("showDialog", new Object[0]);
        AiFeatureController aiFeatureController = AiFeatureController.f9390a;
        AiDrawingFtuDialogActivity aiDrawingFtuDialogActivity = aiDrawingFtuDialog.f9455a;
        aiFeatureController.getClass();
        if (AiFeatureController.m4996d(aiDrawingFtuDialogActivity)) {
            return;
        }
        AiDrawingFtuDialogBinding aiDrawingFtuDialogBinding3 = (AiDrawingFtuDialogBinding) AbstractC5631e.m13150c(LayoutInflater.from(aiDrawingFtuDialogActivity), R.layout.ai_drawing_ftu_dialog, null, false);
        aiDrawingFtuDialog.f9458d = aiDrawingFtuDialogBinding3;
        if (aiDrawingFtuDialogBinding3 == null) {
            return;
        }
        ScrollView scrollView = aiDrawingFtuDialogBinding3.f8824k2;
        if (scrollView != null && (viewTreeObserver = scrollView.getViewTreeObserver()) != null) {
            viewTreeObserver.addOnScrollChangedListener(aiDrawingFtuDialog.f9460f);
        }
        String string = aiDrawingFtuDialogActivity.getString(R.string.ai_drawing_desc_check_our_privacy);
        AbstractC6405j.m14277e(string, "getString(...)");
        String strM21664S = AbstractC12165o.m21664S(string, "%1$s", string);
        String strM21666U = AbstractC12165o.m21666U(strM21664S, "%2$s", strM21664S);
        String strM21664S2 = AbstractC12165o.m21664S(string, "%3$s", string);
        String strM21666U2 = AbstractC12165o.m21666U(strM21664S2, "%4$s", strM21664S2);
        ArrayList arrayList = new ArrayList();
        arrayList.add(strM21666U);
        arrayList.add(strM21666U2);
        ClickableSpan clickableSpan = new ClickableSpan() { // from class: com.samsung.android.aidrawing.settings.AiDrawingFtuDialog$showDialog$clickableSpanForPrivacyNotice$1
            @Override // android.text.style.ClickableSpan
            public final void onClick(View widget) {
                AbstractC6405j.m14278f(widget, "widget");
                AiDrawingFtuDialog aiDrawingFtuDialog2 = aiDrawingFtuDialog;
                AiDrawingFtuDialogActivity aiDrawingFtuDialogActivity2 = aiDrawingFtuDialog2.f9455a;
                Intent intent = new Intent();
                intent.setAction("android.intent.action.VIEW");
                AiFeatureController aiFeatureController2 = AiFeatureController.f9390a;
                AiDrawingFtuDialogActivity aiDrawingFtuDialogActivity3 = aiDrawingFtuDialog2.f9455a;
                aiFeatureController2.getClass();
                intent.setData(Uri.parse(AiFeatureController.m4994b(aiDrawingFtuDialogActivity3, "PN")));
                intent.addFlags(268435456);
                aiDrawingFtuDialogActivity2.startActivity(intent);
            }
        };
        ClickableSpan clickableSpan2 = new ClickableSpan() { // from class: com.samsung.android.aidrawing.settings.AiDrawingFtuDialog$showDialog$clickableSpanForTermsAndConditions$1
            @Override // android.text.style.ClickableSpan
            public final void onClick(View widget) {
                AbstractC6405j.m14278f(widget, "widget");
                AiDrawingFtuDialog aiDrawingFtuDialog2 = aiDrawingFtuDialog;
                AiDrawingFtuDialogActivity aiDrawingFtuDialogActivity2 = aiDrawingFtuDialog2.f9455a;
                Intent intent = new Intent();
                intent.setAction("android.intent.action.VIEW");
                AiFeatureController aiFeatureController2 = AiFeatureController.f9390a;
                AiDrawingFtuDialogActivity aiDrawingFtuDialogActivity3 = aiDrawingFtuDialog2.f9455a;
                aiFeatureController2.getClass();
                intent.setData(Uri.parse(AiFeatureController.m4994b(aiDrawingFtuDialogActivity3, "TC")));
                intent.addFlags(268435456);
                aiDrawingFtuDialogActivity2.startActivity(intent);
            }
        };
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(clickableSpan);
        arrayList2.add(clickableSpan2);
        AiDrawingRune.f8676a.getClass();
        if (AiDrawingRune.f8678c && (aiDrawingFtuDialogBinding2 = aiDrawingFtuDialog.f9458d) != null && (textView2 = aiDrawingFtuDialogBinding2.f8822i2) != null) {
            textView2.setText(aiDrawingFtuDialogActivity.getString(R.string.ai_drawing_transform_simple_drawings_description));
        }
        DeviceUtils.f8709a.getClass();
        if ("KOREA".equalsIgnoreCase(DeviceUtils.f8710b) && (aiDrawingFtuDialogBinding = aiDrawingFtuDialog.f9458d) != null && (textView = aiDrawingFtuDialogBinding.f8825l2) != null) {
            textView.setText(aiDrawingFtuDialogActivity.getString(R.string.ai_drawing_desc_when_you_generate_kor));
        }
        AgreementLinkify agreementLinkify = AgreementLinkify.f9483a;
        AiDrawingFtuDialogBinding aiDrawingFtuDialogBinding4 = aiDrawingFtuDialog.f9458d;
        TextView textView3 = aiDrawingFtuDialogBinding4 != null ? aiDrawingFtuDialogBinding4.f8823j2 : null;
        AbstractC6405j.m14275c(textView3);
        String str = String.format(string, Arrays.copyOf(new Object[]{"", "", "", ""}, 4));
        agreementLinkify.getClass();
        AgreementLinkify.m5039a(textView3, str, arrayList, arrayList2);
        AlertDialog.Builder builder = new AlertDialog.Builder(aiDrawingFtuDialogActivity);
        AiDrawingFtuDialogBinding aiDrawingFtuDialogBinding5 = aiDrawingFtuDialog.f9458d;
        AbstractC6405j.m14275c(aiDrawingFtuDialogBinding5);
        AlertDialog alertDialogCreate = builder.setView(aiDrawingFtuDialogBinding5.f25716e).setNegativeButton(aiDrawingFtuDialogActivity.getString(R.string.ai_drawing_cancel), new DialogInterfaceOnClickListenerC0245c(0, aiDrawingFtuDialog, c0244b)).setPositiveButton(aiDrawingFtuDialog.m5026a(), new DialogInterfaceOnClickListenerC0246d(0, aiDrawingFtuDialog)).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: af.e
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                new AiDrawingSettingsProvider(aiDrawingFtuDialog.f9455a).m5038d(false);
                c0244b.invoke();
                AiDrawingSamsungAnalyticsUtils aiDrawingSamsungAnalyticsUtils2 = AiDrawingSamsungAnalyticsUtils.f8400a;
                aiDrawingSamsungAnalyticsUtils2.getClass();
                Event.f8423a.getClass();
                SaEvent saEvent = Event.f8419Q;
                String str2 = saEvent.f8449a;
                String str3 = saEvent.f8450b;
                long j11 = AiDrawingSamsungAnalyticsUtils.f8402c;
                aiDrawingSamsungAnalyticsUtils2.getClass();
                AiDrawingSamsungAnalyticsUtils.m4794d(AiDrawingSamsungAnalyticsUtils.m4791a(j11, str2, str3));
            }
        }).create();
        aiDrawingFtuDialog.f9457c = alertDialogCreate;
        if (alertDialogCreate != null) {
            alertDialogCreate.setOnDismissListener(new DialogInterfaceOnDismissListenerC0250h(0, aiDrawingFtuDialog));
        }
        int dimensionPixelSize = (DeviceUtils.m4887f() || (DeviceUtils.m4882a() && !DeviceUtils.m4884c())) ? aiDrawingFtuDialogActivity.getResources().getDimensionPixelSize(R.dimen.rp_dialog_width) : -1;
        loggerBase.m4853d("disableButtonByKnox", new Object[0]);
        AlertDialog alertDialog = aiDrawingFtuDialog.f9457c;
        if (alertDialog != null) {
            alertDialog.setOnShowListener(new DialogInterfaceOnShowListenerC0249g(i11, aiDrawingFtuDialog, alertDialog));
        }
        AlertDialog alertDialog2 = aiDrawingFtuDialog.f9457c;
        if (alertDialog2 != null) {
            alertDialog2.setCanceledOnTouchOutside(true);
            alertDialog2.show();
            Window window = alertDialog2.getWindow();
            if (window != null) {
                window.setLayout(dimensionPixelSize, -2);
            }
        }
    }
}
