package com.samsung.android.app.sdk.deepsky.textextraction.selectionui.barcode;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC0499u;
import bh.ViewOnClickListenerC1132b;
import com.samsung.android.app.sdk.deepsky.barcode.action.abstraction.Action;
import com.samsung.android.app.sdk.deepsky.barcode.result.Barcode;
import com.samsung.android.app.sdk.deepsky.textextraction.R$color;
import com.samsung.android.app.sdk.deepsky.textextraction.R$drawable;
import com.samsung.android.app.sdk.deepsky.textextraction.R$id;
import com.samsung.android.app.sdk.deepsky.textextraction.R$layout;
import com.samsung.android.app.sdk.deepsky.textextraction.R$style;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LibLogger;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.barcode.BarcodeDialogFragment;
import com.samsung.android.sdk.command.CommandContract;
import ee.AbstractC4251r;
import ee.C4234d;
import ee.C4236e;
import ee.C4250q;
import ee.C4256w;
import ee.EnumC4252s;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7313b0;
import p566xx.AbstractC12165o;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 ;2\u00020\u0001:\u0001;B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ-\u0010\"\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b\"\u0010#J\u0019\u0010%\u001a\u00020$2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0010H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0010H\u0016¢\u0006\u0004\b)\u0010(J\u000f\u0010*\u001a\u00020\u0010H\u0016¢\u0006\u0004\b*\u0010(J\u000f\u0010+\u001a\u00020\u0010H\u0016¢\u0006\u0004\b+\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010,R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010-R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010.R\u0016\u00100\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00102\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00101R\u0016\u00104\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00106\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b6\u00101R\u0016\u00107\u001a\u00020\u000e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u00109\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:¨\u0006<"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/barcode/BarcodeDialogFragment;", "Landroidx/fragment/app/u;", "Landroid/content/Context;", "context", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/barcode/BarcodeDialogListener;", "listener", "Lcom/samsung/android/app/sdk/deepsky/barcode/result/Barcode;", "barcode", "<init>", "(Landroid/content/Context;Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/barcode/BarcodeDialogListener;Lcom/samsung/android/app/sdk/deepsky/barcode/result/Barcode;)V", "", "textSize", "getMaxTextSize", "(F)F", "Landroid/view/View;", "view", "", "setContent", "(Landroid/view/View;)V", "Lcom/samsung/android/app/sdk/deepsky/barcode/action/abstraction/Action;", CommandContract.KEY_ACTION, "performAction", "(Lcom/samsung/android/app/sdk/deepsky/barcode/action/abstraction/Action;)V", "Lee/r;", "parsedResult", "Landroid/content/Intent;", "getCallIntent", "(Lee/r;)Landroid/content/Intent;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "onStart", "()V", "dismiss", "onDestroy", "onPause", "Landroid/content/Context;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/barcode/BarcodeDialogListener;", "Lcom/samsung/android/app/sdk/deepsky/barcode/result/Barcode;", "Landroid/widget/TextView;", "txtQRHeading", "Landroid/widget/TextView;", "txtQRContent", "Landroid/widget/ImageView;", "txtQRContentNextBtn", "Landroid/widget/ImageView;", "txtQrDialogCancelBtn", "txtQRContentLayout", "Landroid/view/View;", "dialog", "Landroid/app/Dialog;", "Companion", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class BarcodeDialogFragment extends DialogInterfaceOnCancelListenerC0499u {
    private static final Map<String, Integer> actionImageMap = AbstractC7313b0.m15640g(new Pair("SendMatter", Integer.valueOf(R$drawable.qr_dialog_pix_icon)), new Pair("ConnectSmartThings", Integer.valueOf(R$drawable.qr_dialog_smart_things_icon)), new Pair("SearchProduct", Integer.valueOf(R$drawable.qr_dialog_search_nearby_icon)), new Pair("SendToPix", Integer.valueOf(R$drawable.qr_dialog_pix_icon)), new Pair("ConnectCmc", Integer.valueOf(R$drawable.qr_dialog_link_to_phone_icon)), new Pair("LaunchGalaxyWearable", Integer.valueOf(R$drawable.qr_dialog_galaxy_icon)), new Pair("LaunchSimCardManager", Integer.valueOf(R$drawable.qr_dialog_sim_icon)), new Pair("LinkOpen", Integer.valueOf(R$drawable.qr_dialog_link_icon)), new Pair("PlayStoreLinkOpen", Integer.valueOf(R$drawable.qr_dialog_link_icon)), new Pair("GalaxyStoreLinkOpen", Integer.valueOf(R$drawable.qr_dialog_link_icon)), new Pair("SamsungHealthLinkOpen", Integer.valueOf(R$drawable.qr_dialog_link_icon)), new Pair("SamsungPassLinkOpen", Integer.valueOf(R$drawable.qr_dialog_link_icon)), new Pair("SamsungAccountLinkOpen", Integer.valueOf(R$drawable.qr_dialog_account_icon)), new Pair("SendToSamsungPayIndia", Integer.valueOf(R$drawable.qr_dialog_pay_icon)), new Pair("SendToSamsungPayIndonesia", Integer.valueOf(R$drawable.qr_dialog_pay_icon)), new Pair("Wifi", Integer.valueOf(R$drawable.qr_dialog_wifi_icon)), new Pair("ViewOnMap", Integer.valueOf(R$drawable.qr_dialog_map_icon)), new Pair("ViewText", Integer.valueOf(R$drawable.ic_notes)), new Pair("CopyText", Integer.valueOf(R$drawable.ic_copy_rectangle_portrait_on_rectangle_portrait)), new Pair("ShareText", Integer.valueOf(R$drawable.ic_share_point_3_connected_dotted)), new Pair("AddToCalendar", Integer.valueOf(R$drawable.ic_calendar_planner_schedule)), new Pair("Email", Integer.valueOf(R$drawable.ic_email_envelope)), new Pair("PhoneNumberCall", Integer.valueOf(R$drawable.ic_call_phone)), new Pair("Sms", Integer.valueOf(R$drawable.ic_message)), new Pair("AddToContacts", Integer.valueOf(R$drawable.ic_contact_people_phonebook_person)), new Pair("ContactCall", Integer.valueOf(R$drawable.ic_call_phone)), new Pair("ContactEmail", Integer.valueOf(R$drawable.ic_email_envelope)), new Pair("ContactMessage", Integer.valueOf(R$drawable.ic_message)), new Pair("WebSearch", Integer.valueOf(R$drawable.ic_internet_web_globe)));
    private final Barcode barcode;
    private final Context context;
    private Dialog dialog;
    private final BarcodeDialogListener listener;
    private TextView txtQRContent;
    private View txtQRContentLayout;
    private ImageView txtQRContentNextBtn;
    private TextView txtQRHeading;
    private TextView txtQrDialogCancelBtn;

    @Metadata(m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EnumC4252s.values().length];
            try {
                iArr[EnumC4252s.TEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC4252s.ADDRESSBOOK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public BarcodeDialogFragment(Context context, BarcodeDialogListener listener, Barcode barcode) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(listener, "listener");
        AbstractC6405j.m14278f(barcode, "barcode");
        this.context = context;
        this.listener = listener;
        this.barcode = barcode;
    }

    private final Intent getCallIntent(AbstractC4251r parsedResult) {
        Uri uriFromParts;
        EnumC4252s enumC4252s = parsedResult.f21477a;
        int i11 = enumC4252s == null ? -1 : WhenMappings.$EnumSwitchMapping$0[enumC4252s.ordinal()];
        if (i11 == 1) {
            uriFromParts = Uri.parse(((C4256w) parsedResult).f21491c);
            AbstractC6405j.m14275c(uriFromParts);
        } else if (i11 != 2) {
            uriFromParts = Uri.fromParts("tel", parsedResult.mo11723a(), null);
            AbstractC6405j.m14275c(uriFromParts);
        } else {
            uriFromParts = Uri.fromParts("tel", ((C4234d) parsedResult).f21389g[0], null);
            AbstractC6405j.m14275c(uriFromParts);
        }
        Intent intent = new Intent("android.intent.action.DIAL", uriFromParts);
        intent.addFlags(268435456);
        return intent;
    }

    private final float getMaxTextSize(float textSize) {
        float f11 = this.context.getResources().getConfiguration().fontScale;
        return Math.min(f11, 1.3f) * (textSize / f11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void performAction(Action action) {
        action.execute();
        try {
            String str = action.getIntent().getPackage();
            AbstractC6405j.m14275c(str);
            AbstractC6405j.m14275c(this.context.getPackageManager().getApplicationInfo(str, 0));
        } catch (Exception unused) {
            String string = getResources().getString(action.getTitleId());
            AbstractC6405j.m14277e(string, "getString(...)");
            String lowerCase = string.toLowerCase(Locale.ROOT);
            AbstractC6405j.m14277e(lowerCase, "toLowerCase(...)");
            if (lowerCase.equals("call")) {
                this.context.startActivity(getCallIntent(new C4234d(new String[0], new C4250q[0], new String[0], null, null, new String[]{AbstractC12165o.m21655J(String.valueOf(action.getIntent().getData()), "tel:")}, new String[]{"Home"}, new String[0], new String[0], null, null, new String[0], new String[0], null, null, null, null, null, null, new C4236e[0], null)));
            }
        }
        Dialog dialog = this.dialog;
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    private final void setContent(View view) {
        View viewFindViewById = view.findViewById(R$id.txtQRContentLayout);
        final int i11 = 0;
        viewFindViewById.setOnClickListener(new View.OnClickListener(this) { // from class: fg.a

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ BarcodeDialogFragment f23091b;

            {
                this.f23091b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i12 = i11;
                BarcodeDialogFragment barcodeDialogFragment = this.f23091b;
                switch (i12) {
                    case 0:
                        BarcodeDialogFragment.setContent$lambda$4$lambda$3(barcodeDialogFragment, view2);
                        break;
                    default:
                        BarcodeDialogFragment.setContent$lambda$9$lambda$8(barcodeDialogFragment, view2);
                        break;
                }
            }
        });
        this.txtQRContentLayout = viewFindViewById;
        TextView textView = (TextView) view.findViewById(R$id.txtQRHeading);
        textView.setTextSize(0, getMaxTextSize(textView.getTextSize()));
        textView.setText(this.barcode.getUiResource().getTitle());
        this.txtQRHeading = textView;
        TextView textView2 = (TextView) view.findViewById(R$id.txtQRContent);
        textView2.setTextSize(0, getMaxTextSize(textView2.getTextSize()));
        textView2.setText(AbstractC12165o.m21669X(this.barcode.getUiResource().getBody()).toString());
        this.txtQRContent = textView2;
        ImageView imageView = (ImageView) view.findViewById(R$id.txtQRContentNextBtn);
        imageView.setImageTintList(ColorStateList.valueOf(imageView.getContext().getColor(R$color.textextraction_dialog_content_action_text_color)));
        this.txtQRContentNextBtn = imageView;
        TextView textView3 = (TextView) view.findViewById(R$id.cancelQRActionBtn);
        textView3.setTextSize(0, getMaxTextSize(textView3.getTextSize()));
        final int i12 = 1;
        textView3.setOnClickListener(new View.OnClickListener(this) { // from class: fg.a

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ BarcodeDialogFragment f23091b;

            {
                this.f23091b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i13 = i12;
                BarcodeDialogFragment barcodeDialogFragment = this.f23091b;
                switch (i13) {
                    case 0:
                        BarcodeDialogFragment.setContent$lambda$4$lambda$3(barcodeDialogFragment, view2);
                        break;
                    default:
                        BarcodeDialogFragment.setContent$lambda$9$lambda$8(barcodeDialogFragment, view2);
                        break;
                }
            }
        });
        this.txtQrDialogCancelBtn = textView3;
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R$id.layoutQRActions);
        for (Action action : this.barcode.getUiResource().getActions()) {
            LibLogger.m5344i("BarcodeDialogFragment", "Add action: " + action + ".getActionId()");
            View viewInflate = LayoutInflater.from(this.context).inflate(R$layout.qr_dialog_action_layout, (ViewGroup) null);
            TextView textView4 = (TextView) viewInflate.findViewById(R$id.qrActionTextView);
            ImageView imageView2 = (ImageView) viewInflate.findViewById(R$id.qrActionIcon);
            Resources resources = imageView2.getResources();
            Integer num = actionImageMap.get(action.getActionId());
            imageView2.setImageDrawable(resources.getDrawable(num != null ? num.intValue() : R$drawable.qr_dialog_defult_icon));
            imageView2.setImageTintList(ColorStateList.valueOf(imageView2.getContext().getColor(R$color.textextraction_dialog_content_action_text_color)));
            viewInflate.setClickable(true);
            viewInflate.setOnClickListener(new ViewOnClickListenerC1132b(3, this, action));
            textView4.setTextSize(0, getMaxTextSize(textView4.getTextSize()));
            textView4.setTextColor(requireContext().getColor(R$color.textextraction_dialog_content_action_text_color));
            textView4.setText(textView4.getResources().getString(action.getTitleId()));
            linearLayout.addView(viewInflate);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setContent$lambda$4$lambda$3(BarcodeDialogFragment barcodeDialogFragment, View view) {
        if (barcodeDialogFragment.barcode.getUiResource().getActions().isEmpty()) {
            return;
        }
        barcodeDialogFragment.performAction(barcodeDialogFragment.barcode.getUiResource().getActions().get(0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setContent$lambda$9$lambda$8(BarcodeDialogFragment barcodeDialogFragment, View view) {
        Dialog dialog = barcodeDialogFragment.dialog;
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0499u
    public void dismiss() {
        this.listener.onDismiss();
        super.dismiss();
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0499u
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        if (this.dialog == null) {
            Dialog dialog = new Dialog(this.context);
            WindowManager.LayoutParams layoutParams = null;
            View viewInflate = LayoutInflater.from(dialog.getContext()).inflate(R$layout.qr_dialog, (ViewGroup) null);
            Window window = dialog.getWindow();
            if (window != null) {
                window.setBackgroundDrawable(new ColorDrawable(0));
                View decorView = window.getDecorView();
                if (decorView != null) {
                    decorView.setBackgroundColor(0);
                }
                window.requestFeature(1);
                WindowManager.LayoutParams attributes = window.getAttributes();
                if (attributes != null) {
                    attributes.gravity = 81;
                    attributes.windowAnimations = R$style.DialogAnimation;
                    layoutParams = attributes;
                }
                window.setAttributes(layoutParams);
            }
            dialog.setContentView(viewInflate);
            this.dialog = dialog;
        }
        Dialog dialog2 = this.dialog;
        return dialog2 == null ? new Dialog(this.context) : dialog2;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        AbstractC6405j.m14278f(inflater, "inflater");
        View viewInflate = inflater.inflate(R$layout.qr_dialog, container, false);
        AbstractC6405j.m14275c(viewInflate);
        setContent(viewInflate);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Dialog dialog = this.dialog;
        if (dialog != null) {
            dialog.dismiss();
        }
        this.dialog = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        dismiss();
        super.onPause();
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0499u, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
    }
}
