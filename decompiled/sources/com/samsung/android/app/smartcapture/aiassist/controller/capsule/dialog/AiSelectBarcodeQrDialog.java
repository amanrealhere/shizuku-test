package com.samsung.android.app.smartcapture.aiassist.controller.capsule.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.AbstractActivityC0464l0;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC0499u;
import bh.RunnableC1133c;
import bh.ViewOnClickListenerC1132b;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.dialog.AiSelectBarcodeQrDialog;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.baseutil.view.ViewHelper;
import com.samsung.android.app.smartcapture.solution.model.BarcodeAction;
import com.samsung.android.app.smartcapture.solution.model.BarcodeEntity;
import com.samsung.android.app.smartcapture.solution.model.BarcodeUiResource;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7313b0;
import p566xx.AbstractC12165o;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/dialog/AiSelectBarcodeQrDialog;", "Landroidx/fragment/app/u;", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class AiSelectBarcodeQrDialog extends DialogInterfaceOnCancelListenerC0499u {

    /* JADX INFO: renamed from: H */
    public static final Companion f11025H = new Companion(0);

    /* JADX INFO: renamed from: L */
    public static final LoggerBase f11026L;

    /* JADX INFO: renamed from: M */
    public static final Object f11027M;

    /* JADX INFO: renamed from: a */
    public final Context f11028a;

    /* JADX INFO: renamed from: b */
    public final BarcodeDialogListener f11029b;

    /* JADX INFO: renamed from: c */
    public final BarcodeEntity f11030c;

    /* JADX INFO: renamed from: d */
    public final Function0 f11031d;

    /* JADX INFO: renamed from: e */
    public View f11032e;

    /* JADX INFO: renamed from: f */
    public View f11033f;

    /* JADX INFO: renamed from: s */
    public Dialog f11034s;

    @Metadata(m14255d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R \u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00110\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/dialog/AiSelectBarcodeQrDialog$Companion;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "Lcom/samsung/android/app/smartcapture/baseutil/log/Logger;", "log", "Lcom/samsung/android/app/smartcapture/baseutil/log/Logger;", "", "DELAY_ON_AI_SELECT_ACTIVITY_FINISH", "J", "QR_DIALOG_CLOSE_ANIMATION_DURATION", "", "FONT_LARGE_LEVEL_SCALE", "F", "", "BLUR_RADIUS", "I", "", "actionImageMap", "Ljava/util/Map;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public static void m5755a(Context context, BarcodeDialogListener barcodeDialogListener, BarcodeEntity barcodeEntity, Function0 function0) {
            if (context instanceof AbstractActivityC0464l0) {
                new AiSelectBarcodeQrDialog(context, barcodeDialogListener, barcodeEntity, function0).show(((AbstractActivityC0464l0) context).m1360w(), "AiSelectBarcodeQrDialog");
            } else {
                AiSelectBarcodeQrDialog.f11026L.mo6510b("Context is not FragmentActivity, so the dialog cannot be shown.", new Object[0]);
            }
        }

        private Companion() {
        }
    }

    static {
        Logger.f13199a.getClass();
        f11026L = Logger.Companion.m6513b("AiSelectBarcodeQrDialog");
        Integer numValueOf = Integer.valueOf(R.drawable.qr_dialog_pix_icon);
        Pair pair = new Pair("SendMatter", numValueOf);
        Pair pair2 = new Pair("ConnectSmartThings", Integer.valueOf(R.drawable.qr_dialog_smart_things_icon));
        Pair pair3 = new Pair("SearchProduct", Integer.valueOf(R.drawable.qr_dialog_search_nearby_icon));
        Pair pair4 = new Pair("SendToPix", numValueOf);
        Pair pair5 = new Pair("ConnectCmc", Integer.valueOf(R.drawable.qr_dialog_link_to_phone_icon));
        Pair pair6 = new Pair("LaunchGalaxyWearable", Integer.valueOf(R.drawable.qr_dialog_galaxy_icon));
        Pair pair7 = new Pair("LaunchSimCardManager", Integer.valueOf(R.drawable.qr_dialog_sim_icon));
        Integer numValueOf2 = Integer.valueOf(R.drawable.qr_dialog_link_icon);
        Pair pair8 = new Pair("LinkOpen", numValueOf2);
        Pair pair9 = new Pair("PlayStoreLinkOpen", numValueOf2);
        Pair pair10 = new Pair("GalaxyStoreLinkOpen", numValueOf2);
        Pair pair11 = new Pair("SamsungHealthLinkOpen", numValueOf2);
        Pair pair12 = new Pair("SamsungPassLinkOpen", numValueOf2);
        Pair pair13 = new Pair("SamsungAccountLinkOpen", Integer.valueOf(R.drawable.qr_dialog_account_icon));
        Integer numValueOf3 = Integer.valueOf(R.drawable.qr_dialog_pay_icon);
        Pair pair14 = new Pair("SendToSamsungPayIndia", numValueOf3);
        Pair pair15 = new Pair("SendToSamsungPayIndonesia", numValueOf3);
        Pair pair16 = new Pair("Wifi", Integer.valueOf(R.drawable.qr_dialog_wifi_icon));
        Pair pair17 = new Pair("ViewOnMap", Integer.valueOf(R.drawable.qr_dialog_map_icon));
        Pair pair18 = new Pair("ViewText", Integer.valueOf(R.drawable.ic_notes));
        Pair pair19 = new Pair("CopyText", Integer.valueOf(R.drawable.ic_copy_rectangle_portrait_on_rectangle_portrait));
        Pair pair20 = new Pair("ShareText", Integer.valueOf(R.drawable.ic_share_point_3_connected_dotted));
        Pair pair21 = new Pair("AddToCalendar", Integer.valueOf(R.drawable.ic_calendar_planner_schedule));
        Integer numValueOf4 = Integer.valueOf(R.drawable.ic_email_envelope);
        Pair pair22 = new Pair("Email", numValueOf4);
        Integer numValueOf5 = Integer.valueOf(R.drawable.ic_call_phone);
        Pair pair23 = new Pair("PhoneNumberCall", numValueOf5);
        Integer numValueOf6 = Integer.valueOf(R.drawable.ic_message);
        f11027M = AbstractC7313b0.m15640g(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, pair10, pair11, pair12, pair13, pair14, pair15, pair16, pair17, pair18, pair19, pair20, pair21, pair22, pair23, new Pair("Sms", numValueOf6), new Pair("AddToContacts", Integer.valueOf(R.drawable.ic_contact_people_phonebook_person)), new Pair("ContactCall", numValueOf5), new Pair("ContactEmail", numValueOf4), new Pair("ContactMessage", numValueOf6), new Pair("WebSearch", Integer.valueOf(R.drawable.ic_internet_web_globe)));
    }

    public AiSelectBarcodeQrDialog(Context context, BarcodeDialogListener barcodeDialogListener, BarcodeEntity barcodeEntity, Function0 function0) {
        this.f11028a = context;
        this.f11029b = barcodeDialogListener;
        this.f11030c = barcodeEntity;
        this.f11031d = function0;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0499u
    public final void dismiss() {
        this.f11029b.onDismiss();
        super.dismiss();
    }

    /* JADX INFO: renamed from: g */
    public final void m5754g(BarcodeAction barcodeAction) {
        Context context = this.f11028a;
        try {
            String str = barcodeAction.f16643b.getPackage();
            AbstractC6405j.m14275c(str);
            AbstractC6405j.m14275c(context.getPackageManager().getApplicationInfo(str, 0));
        } catch (Exception unused) {
            String string = getResources().getString(barcodeAction.f16646e);
            AbstractC6405j.m14277e(string, "getString(...)");
            String lowerCase = string.toLowerCase(Locale.ROOT);
            AbstractC6405j.m14277e(lowerCase, "toLowerCase(...)");
            if (lowerCase.equals("call")) {
                Intent intentAddFlags = new Intent("android.intent.action.DIAL", barcodeAction.f16643b.getData()).addFlags(268435456);
                AbstractC6405j.m14277e(intentAddFlags, "addFlags(...)");
                context.startActivity(intentAddFlags);
            }
        }
        Dialog dialog = this.f11034s;
        if (dialog != null) {
            dialog.dismiss();
        }
        new Handler(Looper.getMainLooper()).postDelayed(new RunnableC1133c(this, barcodeAction), 300L);
    }

    public final float getMaxTextSize(float f11) {
        float f12 = this.f11028a.getResources().getConfiguration().fontScale;
        return Math.min(f12, 1.3f) * (f11 / f12);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0499u
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = this.f11034s;
        Context context = this.f11028a;
        if (dialog == null) {
            Dialog dialog2 = new Dialog(context);
            WindowManager.LayoutParams layoutParams = null;
            View viewInflate = LayoutInflater.from(dialog2.getContext()).inflate(R.layout.ai_select_proactive_qr_dialog, (ViewGroup) null);
            Window window = dialog2.getWindow();
            if (window != null) {
                window.requestFeature(1);
                window.setBackgroundDrawable(new ColorDrawable(0));
                View decorView = window.getDecorView();
                if (decorView != null) {
                    decorView.setBackgroundColor(0);
                }
                WindowManager.LayoutParams attributes = window.getAttributes();
                if (attributes != null) {
                    attributes.gravity = 81;
                    attributes.windowAnimations = R.style.DialogAnimation;
                    layoutParams = attributes;
                }
                window.setAttributes(layoutParams);
            }
            dialog2.setContentView(viewInflate);
            this.f11034s = dialog2;
        }
        Dialog dialog3 = this.f11034s;
        return dialog3 == null ? new Dialog(context) : dialog3;
    }

    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.Object, java.util.Map] */
    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        AbstractC6405j.m14278f(inflater, "inflater");
        final int i11 = 0;
        View viewInflate = inflater.inflate(R.layout.ai_select_proactive_qr_dialog, viewGroup, false);
        AbstractC6405j.m14275c(viewInflate);
        View viewFindViewById = viewInflate.findViewById(R.id.layoutQRCard);
        AbstractC6405j.m14277e(viewFindViewById, "findViewById(...)");
        viewFindViewById.setBackground(null);
        Context context = this.f11028a;
        ViewHelper.m6762i(viewFindViewById, 60, context.getResources().getDimension(R.dimen.ai_select_qr_dialog_bg_radius), context.getColor(R.color.ai_select_qr_dialog_bg_color));
        View viewFindViewById2 = viewInflate.findViewById(R.id.txtQRContentLayout);
        viewFindViewById2.setOnClickListener(new View.OnClickListener(this) { // from class: bh.a

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ AiSelectBarcodeQrDialog f4995b;

            {
                this.f4995b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i11) {
                    case 0:
                        AiSelectBarcodeQrDialog aiSelectBarcodeQrDialog = this.f4995b;
                        if (!aiSelectBarcodeQrDialog.f11030c.f16654h.f16655a.isEmpty()) {
                            aiSelectBarcodeQrDialog.m5754g((BarcodeAction) aiSelectBarcodeQrDialog.f11030c.f16654h.f16655a.get(0));
                        }
                        break;
                    default:
                        Dialog dialog = this.f4995b.f11034s;
                        if (dialog != null) {
                            dialog.dismiss();
                        }
                        break;
                }
            }
        });
        this.f11033f = viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.txtQRHeading);
        TextView textView = (TextView) viewFindViewById3;
        textView.setTextSize(0, getMaxTextSize(textView.getTextSize()));
        BarcodeEntity barcodeEntity = this.f11030c;
        textView.setText(barcodeEntity.f16654h.f16656b);
        AbstractC6405j.m14277e(viewFindViewById3, "apply(...)");
        View viewFindViewById4 = viewInflate.findViewById(R.id.txtQRContent);
        TextView textView2 = (TextView) viewFindViewById4;
        textView2.setTextSize(0, getMaxTextSize(textView2.getTextSize()));
        BarcodeUiResource barcodeUiResource = barcodeEntity.f16654h;
        textView2.setText(AbstractC12165o.m21669X(barcodeUiResource.f16657c).toString());
        AbstractC6405j.m14277e(viewFindViewById4, "apply(...)");
        View viewFindViewById5 = viewInflate.findViewById(R.id.txtQRContentNextBtn);
        ImageView imageView = (ImageView) viewFindViewById5;
        imageView.setImageTintList(ColorStateList.valueOf(imageView.getContext().getColor(R.color.ai_select_qr_dialog_qr_icon_bg_color)));
        AbstractC6405j.m14277e(viewFindViewById5, "apply(...)");
        View viewFindViewById6 = viewInflate.findViewById(R.id.btnQRClose);
        final int i12 = 1;
        viewFindViewById6.setOnClickListener(new View.OnClickListener(this) { // from class: bh.a

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ AiSelectBarcodeQrDialog f4995b;

            {
                this.f4995b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i12) {
                    case 0:
                        AiSelectBarcodeQrDialog aiSelectBarcodeQrDialog = this.f4995b;
                        if (!aiSelectBarcodeQrDialog.f11030c.f16654h.f16655a.isEmpty()) {
                            aiSelectBarcodeQrDialog.m5754g((BarcodeAction) aiSelectBarcodeQrDialog.f11030c.f16654h.f16655a.get(0));
                        }
                        break;
                    default:
                        Dialog dialog = this.f4995b.f11034s;
                        if (dialog != null) {
                            dialog.dismiss();
                        }
                        break;
                }
            }
        });
        this.f11032e = viewFindViewById6;
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.layoutQRActions);
        for (BarcodeAction barcodeAction : barcodeUiResource.f16655a) {
            f11026L.mo6511c(AbstractC2834b.m8492i("Add action: ", barcodeAction.f16644c), new Object[0]);
            View viewInflate2 = LayoutInflater.from(context).inflate(R.layout.ai_select_qr_dialog_action_layout, (ViewGroup) null);
            TextView textView3 = (TextView) viewInflate2.findViewById(R.id.qrActionTextView);
            ImageView imageView2 = (ImageView) viewInflate2.findViewById(R.id.qrActionIcon);
            Resources resources = imageView2.getResources();
            Integer num = (Integer) f11027M.get(barcodeAction.f16644c);
            imageView2.setImageDrawable(resources.getDrawable(num != null ? num.intValue() : R.drawable.qr_dialog_defult_icon));
            imageView2.setImageTintList(ColorStateList.valueOf(imageView2.getContext().getColor(R.color.ai_select_qr_dialog_qr_icon_bg_color)));
            viewInflate2.setClickable(true);
            viewInflate2.setOnClickListener(new ViewOnClickListenerC1132b(i11, this, barcodeAction));
            textView3.setTextSize(0, getMaxTextSize(textView3.getTextSize()));
            textView3.setTextColor(requireContext().getColor(R.color.ai_select_qr_dialog_content_text_color));
            textView3.setText(textView3.getResources().getString(barcodeAction.f16646e));
            linearLayout.addView(viewInflate2);
        }
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        Dialog dialog = this.f11034s;
        if (dialog != null) {
            dialog.dismiss();
        }
        this.f11034s = null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        dismiss();
        super.onPause();
    }
}
