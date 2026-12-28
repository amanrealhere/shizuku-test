package com.samsung.android.app.sdk.deepsky.textextraction.translate.data.p058ui;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC0499u;
import bh.ViewOnClickListenerC1132b;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.app.sdk.deepsky.textextraction.R$color;
import com.samsung.android.app.sdk.deepsky.textextraction.R$dimen;
import com.samsung.android.app.sdk.deepsky.textextraction.R$drawable;
import com.samsung.android.app.sdk.deepsky.textextraction.R$id;
import com.samsung.android.app.sdk.deepsky.textextraction.R$layout;
import com.samsung.android.app.sdk.deepsky.textextraction.R$string;
import com.samsung.android.app.sdk.deepsky.textextraction.languagepack.LangPackManager;
import com.samsung.android.app.sdk.deepsky.textextraction.languagepack.LanguageUtil;
import com.samsung.android.app.sdk.deepsky.textextraction.languagepack.OnDeviceLanguage;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LibLogger;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.util.DrawUtil;
import com.samsung.android.vexfwk.imagetranslation.LanguagePackInstaller;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p200hv.C5478g;
import p200hv.C5479h;
import p522w9.AbstractC11346v1;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0000\u0018\u0000 E2\u00020\u0001:\u0001EBg\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\f\u0012\u001a\u0010\u0011\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00100\u000e\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001a\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001d\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001e\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001f\u0010\u0019J\u000f\u0010 \u001a\u00020\u0010H\u0002¢\u0006\u0004\b \u0010\u001cJ\u0017\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020\u000fH\u0002¢\u0006\u0004\b#\u0010$J-\u0010+\u001a\u0004\u0018\u00010\u00162\u0006\u0010&\u001a\u00020%2\b\u0010(\u001a\u0004\u0018\u00010'2\b\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b+\u0010,J\u0019\u0010.\u001a\u00020-2\b\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b.\u0010/J\u0017\u00102\u001a\u00020\u00102\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0010H\u0016¢\u0006\u0004\b4\u0010\u001cJ\u0017\u00107\u001a\u00020\u00102\u0006\u00106\u001a\u000205H\u0016¢\u0006\u0004\b7\u00108R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00109R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010:R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010;R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010<R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010=R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010>R(\u0010\u0011\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00100\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010?R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010@R\u0018\u0010A\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0018\u0010C\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010D¨\u0006F"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/data/ui/LanguageSelectFragment;", "Landroidx/fragment/app/u;", "Landroid/content/Context;", "context", "Lcom/samsung/android/app/sdk/deepsky/textextraction/languagepack/LangPackManager;", "langPackManager", "", "isSourceLanguageSelection", "", "currentSelectedLanguage", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/data/ui/TranslateDialogTheme;", "dialogTheme", "", "recentlyUsedLanguages", "Lkotlin/Function2;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/languagepack/OnDeviceLanguage;", "", "onLanguageSelected", "Lkotlin/Function0;", "onAddLanguageClicked", "<init>", "(Landroid/content/Context;Lcom/samsung/android/app/sdk/deepsky/textextraction/languagepack/LangPackManager;ZLjava/lang/String;Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/data/ui/TranslateDialogTheme;Ljava/util/List;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)V", "Landroid/view/View;", "view", "updateDialogLocation", "(Landroid/view/View;)V", "setContent", "addAutoAndRecentlyUsedLanguages", "()V", "addDivider", "addInstalledLanguages", "addAddLanguageButton", "checkSelectedLanguage", "lang", "Landroid/widget/LinearLayout;", "createLanguageItem", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/languagepack/OnDeviceLanguage;)Landroid/widget/LinearLayout;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "onPause", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "Landroid/content/Context;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/languagepack/LangPackManager;", "Z", "Ljava/lang/String;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/data/ui/TranslateDialogTheme;", "Ljava/util/List;", "Lkotlin/jvm/functions/Function2;", "Lkotlin/jvm/functions/Function0;", "selectedLanguage", "Lcom/samsung/android/app/sdk/deepsky/textextraction/languagepack/OnDeviceLanguage;", "selectableLanguageGroup", "Landroid/widget/LinearLayout;", "Companion", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class LanguageSelectFragment extends DialogInterfaceOnCancelListenerC0499u {
    private final Context context;
    private final String currentSelectedLanguage;
    private final TranslateDialogTheme dialogTheme;
    private final boolean isSourceLanguageSelection;
    private final LangPackManager langPackManager;
    private final Function0 onAddLanguageClicked;
    private final Function2 onLanguageSelected;
    private final List<String> recentlyUsedLanguages;
    private LinearLayout selectableLanguageGroup;
    private OnDeviceLanguage selectedLanguage;

    public LanguageSelectFragment(Context context, LangPackManager langPackManager, boolean z9, String currentSelectedLanguage, TranslateDialogTheme dialogTheme, List<String> recentlyUsedLanguages, Function2 onLanguageSelected, Function0 onAddLanguageClicked) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(langPackManager, "langPackManager");
        AbstractC6405j.m14278f(currentSelectedLanguage, "currentSelectedLanguage");
        AbstractC6405j.m14278f(dialogTheme, "dialogTheme");
        AbstractC6405j.m14278f(recentlyUsedLanguages, "recentlyUsedLanguages");
        AbstractC6405j.m14278f(onLanguageSelected, "onLanguageSelected");
        AbstractC6405j.m14278f(onAddLanguageClicked, "onAddLanguageClicked");
        this.context = context;
        this.langPackManager = langPackManager;
        this.isSourceLanguageSelection = z9;
        this.currentSelectedLanguage = currentSelectedLanguage;
        this.dialogTheme = dialogTheme;
        this.recentlyUsedLanguages = recentlyUsedLanguages;
        this.onLanguageSelected = onLanguageSelected;
        this.onAddLanguageClicked = onAddLanguageClicked;
    }

    private final void addAddLanguageButton(View view) {
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R$id.lang_select_add_languages_button);
        linearLayout.setOnClickListener(new ViewOnClickListenerC1132b(7, linearLayout, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addAddLanguageButton$lambda$8$lambda$7(LinearLayout linearLayout, LanguageSelectFragment languageSelectFragment, View view) {
        Intent intent = new Intent(LanguagePackInstaller.LANGUAGE_PACK_SETTINGS_ACTION);
        intent.putExtra("package", linearLayout.getContext().getPackageName());
        linearLayout.getContext().startActivity(intent);
        languageSelectFragment.onAddLanguageClicked.invoke();
    }

    private final void addAutoAndRecentlyUsedLanguages() {
        LinearLayout linearLayout;
        if (this.isSourceLanguageSelection && (linearLayout = this.selectableLanguageGroup) != null) {
            linearLayout.addView(createLanguageItem(OnDeviceLanguage.INSTANCE.getAUTO()));
        }
        Iterator<String> it = this.recentlyUsedLanguages.iterator();
        while (it.hasNext()) {
            OnDeviceLanguage onDeviceLanguage = new OnDeviceLanguage(it.next(), "", null, null, false, null, 60, null);
            LinearLayout linearLayout2 = this.selectableLanguageGroup;
            if (linearLayout2 != null) {
                linearLayout2.addView(createLanguageItem(onDeviceLanguage));
            }
        }
    }

    private final void addDivider() {
        LinearLayout linearLayout = this.selectableLanguageGroup;
        if (linearLayout != null) {
            View view = new View(this.context);
            view.setBackgroundResource(R$drawable.line_dotted);
            DrawUtil drawUtil = DrawUtil.INSTANCE;
            Context context = view.getContext();
            AbstractC6405j.m14277e(context, "getContext(...)");
            RadioGroup.LayoutParams layoutParams = new RadioGroup.LayoutParams(-1, drawUtil.convertDpToPx(context, Float.valueOf(8.0f)));
            layoutParams.setMargins(view.getContext().getResources().getDimensionPixelSize(R$dimen.language_dialog_divider_margin_horizontal), view.getContext().getResources().getDimensionPixelSize(R$dimen.language_dialog_divider_margin_vertical), view.getContext().getResources().getDimensionPixelSize(R$dimen.language_dialog_divider_margin_horizontal), view.getContext().getResources().getDimensionPixelSize(R$dimen.language_dialog_divider_margin_vertical));
            view.setLayoutParams(layoutParams);
            linearLayout.addView(view);
        }
    }

    private final void addInstalledLanguages() {
        LinearLayout linearLayout;
        for (OnDeviceLanguage onDeviceLanguage : this.langPackManager.getAllInstalledOnDeviceLangList()) {
            if (!this.recentlyUsedLanguages.contains(onDeviceLanguage.getCode()) && (linearLayout = this.selectableLanguageGroup) != null) {
                linearLayout.addView(createLanguageItem(onDeviceLanguage));
            }
        }
    }

    private final void checkSelectedLanguage() {
        LinearLayout linearLayout = this.selectableLanguageGroup;
        if (linearLayout != null) {
            C5479h c5479hM20600g = AbstractC11346v1.m20600g(0, linearLayout.getChildCount());
            ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(c5479hM20600g, 10));
            Iterator it = c5479hM20600g.iterator();
            while (it.hasNext()) {
                arrayList.add(linearLayout.getChildAt(((C5478g) it).nextInt()));
            }
            ArrayList<LinearLayout> arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (obj instanceof LinearLayout) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(arrayList2, 10));
            for (LinearLayout linearLayout2 : arrayList2) {
                linearLayout2.setBackground(this.context.getResources().getDrawable(this.dialogTheme.getItemBackground(), null));
                TextView textView = (TextView) linearLayout2.findViewById(R$id.language_item_text);
                if (AbstractC6405j.m14274b(textView.getTag(), this.currentSelectedLanguage)) {
                    textView.setTextColor(getResources().getColor(R$color.lang_select_checked_button_color));
                    ((ImageView) linearLayout2.findViewById(R$id.language_item_select_checkmark)).setVisibility(0);
                }
                arrayList3.add(Unit.f28134a);
            }
        }
    }

    private final LinearLayout createLanguageItem(OnDeviceLanguage lang) {
        boolean zM14274b = AbstractC6405j.m14274b(lang.getCode(), this.currentSelectedLanguage);
        View viewInflate = LayoutInflater.from(this.context).inflate(R$layout.language_item, (ViewGroup) null);
        AbstractC6405j.m14276d(viewInflate, "null cannot be cast to non-null type android.widget.LinearLayout");
        LinearLayout linearLayout = (LinearLayout) viewInflate;
        TextView textView = (TextView) linearLayout.findViewById(R$id.language_item_text);
        LanguageUtil languageUtil = LanguageUtil.INSTANCE;
        Context context = textView.getContext();
        AbstractC6405j.m14277e(context, "getContext(...)");
        textView.setText(languageUtil.getDisplayNameFromLangCode(context, lang.getCode()));
        textView.setTag(lang.getCode());
        String string = zM14274b ? textView.getContext().getString(R$string.selected) : textView.getContext().getString(R$string.not_selected);
        AbstractC6405j.m14275c(string);
        textView.setContentDescription(((Object) textView.getText()) + ArcCommonLog.TAG_COMMA + string);
        textView.setTextColor(zM14274b ? linearLayout.getResources().getColor(R$color.lang_select_checked_button_color) : this.dialogTheme.getTextColor());
        linearLayout.setOnClickListener(new ViewOnClickListenerC1132b(8, this, lang));
        return linearLayout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createLanguageItem$lambda$15$lambda$14(LanguageSelectFragment languageSelectFragment, OnDeviceLanguage onDeviceLanguage, View view) {
        languageSelectFragment.selectedLanguage = onDeviceLanguage;
        languageSelectFragment.dismiss();
    }

    private final void setContent(View view) {
        this.selectableLanguageGroup = (LinearLayout) view.findViewById(R$id.lang_select_group);
        addAutoAndRecentlyUsedLanguages();
        addDivider();
        addInstalledLanguages();
        checkSelectedLanguage();
        addAddLanguageButton(view);
        updateDialogLocation(view);
    }

    private final void updateDialogLocation(View view) {
        Window window;
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R$id.language_select_dialog_inner_layout);
        int dimensionPixelSize = this.context.getResources().getDimensionPixelSize(R$dimen.language_select_popup_height);
        linearLayout.measure(0, 0);
        if (linearLayout.getMeasuredHeight() > dimensionPixelSize) {
            linearLayout.getLayoutParams().height = dimensionPixelSize;
            linearLayout.requestLayout();
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            Dialog dialog = getDialog();
            WindowManager.LayoutParams attributes = (dialog == null || (window = dialog.getWindow()) == null) ? null : window.getAttributes();
            if (attributes != null) {
                attributes.x = arguments.getInt("ANCHOR_X") - this.context.getResources().getDimensionPixelSize(R$dimen.language_dialog_margin);
            }
            if (attributes != null) {
                attributes.y = (arguments.getInt("ANCHOR_BOTTOM") - Math.min(linearLayout.getMeasuredHeight(), dimensionPixelSize)) - this.context.getResources().getDimensionPixelSize(R$dimen.language_dialog_margin);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        AbstractC6405j.m14278f(newConfig, "newConfig");
        LibLogger.m5344i("LanguageSelectFragment", "onConfigurationChanged called");
        dismiss();
        super.onConfigurationChanged(newConfig);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0499u
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialog = new Dialog(this.context);
        Window window = dialog.getWindow();
        if (window != null) {
            window.setGravity(8388659);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.requestFeature(1);
            window.addFlags(256);
        }
        return dialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        AbstractC6405j.m14278f(inflater, "inflater");
        View viewInflate = inflater.inflate(R$layout.language_select_dialog_popup, container, false);
        ((LinearLayout) viewInflate.findViewById(R$id.language_select_dialog_inner_layout)).setBackground(viewInflate.getContext().getDrawable(this.dialogTheme.getDialogBackground()));
        ((LinearLayout) viewInflate.findViewById(R$id.lang_select_add_languages_button)).setBackground(viewInflate.getContext().getDrawable(this.dialogTheme.getItemBackground()));
        ((TextView) viewInflate.findViewById(R$id.add_languages_text_view)).setTextColor(this.dialogTheme.getTextColor());
        setContent(viewInflate);
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0499u, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        AbstractC6405j.m14278f(dialog, "dialog");
        List<String> list = this.recentlyUsedLanguages;
        OnDeviceLanguage onDeviceLanguage = this.selectedLanguage;
        this.onLanguageSelected.invoke(this.selectedLanguage, Boolean.valueOf(AbstractC7332o.m15710A(list, onDeviceLanguage != null ? onDeviceLanguage.getCode() : null)));
        super.onDismiss(dialog);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        dismissAllowingStateLoss();
        super.onPause();
    }
}
