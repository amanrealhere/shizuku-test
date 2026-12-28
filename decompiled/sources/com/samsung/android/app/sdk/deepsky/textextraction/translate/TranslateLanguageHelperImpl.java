package com.samsung.android.app.sdk.deepsky.textextraction.translate;

import android.content.Context;
import android.graphics.Insets;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.AbstractActivityC0464l0;
import androidx.fragment.app.C0436e0;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC0499u;
import com.airbnb.lottie.LottieAnimationView;
import com.samsung.android.app.sdk.deepsky.textextraction.R$color;
import com.samsung.android.app.sdk.deepsky.textextraction.R$dimen;
import com.samsung.android.app.sdk.deepsky.textextraction.R$drawable;
import com.samsung.android.app.sdk.deepsky.textextraction.R$id;
import com.samsung.android.app.sdk.deepsky.textextraction.R$layout;
import com.samsung.android.app.sdk.deepsky.textextraction.R$raw;
import com.samsung.android.app.sdk.deepsky.textextraction.R$string;
import com.samsung.android.app.sdk.deepsky.textextraction.languagepack.LangPackManager;
import com.samsung.android.app.sdk.deepsky.textextraction.languagepack.LanguageUtil;
import com.samsung.android.app.sdk.deepsky.textextraction.languagepack.OnDeviceLanguage;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LibLogger;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.data.RecentlyUsedLanguage;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.data.p058ui.LangCodeButtonShadowDrawable;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.data.p058ui.LanguageSelectFragment;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.data.p058ui.TranslateDialogTheme;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.data.p058ui.TranslateLayoutAnimator;
import com.samsung.android.app.sdk.deepsky.textextraction.util.DeviceUtils;
import com.samsung.android.app.sdk.deepsky.textextraction.util.Rune;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import p286lg.C6737d;
import p286lg.C6738e;
import p286lg.ViewOnClickListenerC6735b;
import p286lg.ViewOnClickListenerC6736c;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u0000 k2\u00020\u0001:\u0001kB1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001d\u0010\u0018J\u000f\u0010\u001e\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001e\u0010\u0018J\u000f\u0010\u001f\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001f\u0010\u0018J\u000f\u0010 \u001a\u00020\u0010H\u0002¢\u0006\u0004\b \u0010\u0018J\u000f\u0010!\u001a\u00020\u0010H\u0002¢\u0006\u0004\b!\u0010\u0018J\u000f\u0010\"\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\"\u0010\u0018J\u000f\u0010#\u001a\u00020\u0010H\u0002¢\u0006\u0004\b#\u0010\u0018J\u000f\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020$H\u0002¢\u0006\u0004\b'\u0010&J\u0019\u0010*\u001a\u00020\u00102\b\b\u0002\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0010H\u0002¢\u0006\u0004\b,\u0010\u0018J\u000f\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0010H\u0002¢\u0006\u0004\b0\u0010\u0018J\u000f\u00101\u001a\u00020\u0010H\u0002¢\u0006\u0004\b1\u0010\u0018J\u000f\u00103\u001a\u000202H\u0002¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0010H\u0002¢\u0006\u0004\b5\u0010\u0018J\u000f\u00106\u001a\u00020\u0010H\u0002¢\u0006\u0004\b6\u0010\u0018J\u0017\u00107\u001a\u00020$2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b7\u00108J\u000f\u0010:\u001a\u000209H\u0002¢\u0006\u0004\b:\u0010;R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010<R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010=R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010>R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010?R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010@R\u0016\u0010A\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010C\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010BR\u0014\u0010E\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010G\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010I\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010K\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0018\u0010N\u001a\u0004\u0018\u00010M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0018\u0010P\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010JR\u0018\u0010R\u001a\u0004\u0018\u00010Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0018\u0010T\u001a\u0004\u0018\u00010M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010OR\u0018\u0010U\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010JR\u0018\u0010V\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010JR\u0018\u0010W\u001a\u0004\u0018\u00010Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010SR\u0018\u0010X\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010JR\u0018\u0010Y\u001a\u0004\u0018\u00010Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010SR\u0018\u0010Z\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010JR\u0018\u0010[\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010JR\u0018\u0010]\u001a\u0004\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0018\u0010`\u001a\u0004\u0018\u00010_8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0018\u0010b\u001a\u0004\u0018\u00010_8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010aR$\u0010d\u001a\u00020\u00132\u0006\u0010c\u001a\u00020\u00138\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bd\u0010e\u001a\u0004\bf\u0010gR\u0016\u0010h\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0016\u0010j\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010i¨\u0006l"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/TranslateLanguageHelperImpl;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/TranslateLanguageHelper;", "Landroid/content/Context;", "context", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/ImageTranslator;", "imageTranslator", "Lcom/samsung/android/app/sdk/deepsky/textextraction/languagepack/LangPackManager;", "langPackManager", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/TextTranslator;", "textTranslator", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/LanguageChangeListener;", "languageChangeListener", "<init>", "(Landroid/content/Context;Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/ImageTranslator;Lcom/samsung/android/app/sdk/deepsky/textextraction/languagepack/LangPackManager;Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/TextTranslator;Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/LanguageChangeListener;)V", "Landroid/widget/LinearLayout;", "layout", "", "initLayout", "(Landroid/widget/LinearLayout;)V", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/LayoutState;", "state", "invalidateLayout", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/LayoutState;)V", "onConfigurationChanged", "()V", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/TranslateLanguageListener;", "listener", "setListener", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/TranslateLanguageListener;)V", "initViewInternal", "updateIsFoldableMain", "initLangCodeButton", "updateLangCodeButtonLayout", "initLangChangeLayout", "initSourceLangChangeLayout", "initTargetLangChangeLayout", "", "langChangeLayoutBottomOnScreen", "()I", "calculateMaxChangeLangTextWidth", "", "doTranslate", "updateLanguage", "(Z)V", "updateSourceLanguage", "", "getDisplaySourceLanguage", "()Ljava/lang/String;", "updateTargetLanguage", "updateLangCodeButton", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/data/ui/TranslateDialogTheme;", "getDefaultLayoutTheme", "()Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/data/ui/TranslateDialogTheme;", "playAutoAnimation", "cancelAutoAnimation", "getLayoutMaxWidth", "(Landroid/content/Context;)I", "", "getButtonOffsetX", "()F", "Landroid/content/Context;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/ImageTranslator;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/languagepack/LangPackManager;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/TextTranslator;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/LanguageChangeListener;", "sourceLanguage", "Ljava/lang/String;", "targetLanguage", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/data/RecentlyUsedLanguage;", "recentlyUsedLanguages", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/data/RecentlyUsedLanguage;", "dialogTheme", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/data/ui/TranslateDialogTheme;", "langManageLayout", "Landroid/widget/LinearLayout;", "translateLanguageListener", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/TranslateLanguageListener;", "Landroid/widget/FrameLayout;", "outerLayout", "Landroid/widget/FrameLayout;", "langCodeButton", "Landroid/widget/TextView;", "langCodeTextView", "Landroid/widget/TextView;", "langChangeLayoutContainer", "langChangeLayout", "langChangeSourceLayout", "langChangeSourceTextView", "langChangeTargetLayout", "langChangeTargetTextView", "langChangeSwapButton", "langChangeCloseButton", "Lcom/airbnb/lottie/LottieAnimationView;", "langChangeAnimationView", "Lcom/airbnb/lottie/LottieAnimationView;", "Landroidx/fragment/app/u;", "sourceLangSelectFragment", "Landroidx/fragment/app/u;", "targetLangSelectFragment", "value", "layoutState", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/LayoutState;", "getLayoutState", "()Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/LayoutState;", "isAnimationPlayed", "Z", "isFoldableMain", "Companion", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class TranslateLanguageHelperImpl implements TranslateLanguageHelper {
    private final Context context;
    private TranslateDialogTheme dialogTheme;
    private final ImageTranslator imageTranslator;
    private boolean isAnimationPlayed;
    private boolean isFoldableMain;
    private LottieAnimationView langChangeAnimationView;
    private LinearLayout langChangeCloseButton;
    private LinearLayout langChangeLayout;
    private FrameLayout langChangeLayoutContainer;
    private LinearLayout langChangeSourceLayout;
    private TextView langChangeSourceTextView;
    private LinearLayout langChangeSwapButton;
    private LinearLayout langChangeTargetLayout;
    private TextView langChangeTargetTextView;
    private LinearLayout langCodeButton;
    private TextView langCodeTextView;
    private LinearLayout langManageLayout;
    private final LangPackManager langPackManager;
    private final LanguageChangeListener languageChangeListener;
    private LayoutState layoutState;
    private FrameLayout outerLayout;
    private final RecentlyUsedLanguage recentlyUsedLanguages;
    private DialogInterfaceOnCancelListenerC0499u sourceLangSelectFragment;
    private String sourceLanguage;
    private DialogInterfaceOnCancelListenerC0499u targetLangSelectFragment;
    private String targetLanguage;
    private final TextTranslator textTranslator;
    private TranslateLanguageListener translateLanguageListener;

    @Metadata(m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LayoutState.values().length];
            try {
                iArr[LayoutState.HIDDEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LayoutState.LANGUAGE_CODE_BUTTON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LayoutState.LANGUAGE_CHANGE_LAYOUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public TranslateLanguageHelperImpl(Context context, ImageTranslator imageTranslator, LangPackManager langPackManager, TextTranslator textTranslator, LanguageChangeListener languageChangeListener) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(imageTranslator, "imageTranslator");
        AbstractC6405j.m14278f(langPackManager, "langPackManager");
        AbstractC6405j.m14278f(textTranslator, "textTranslator");
        this.context = context;
        this.imageTranslator = imageTranslator;
        this.langPackManager = langPackManager;
        this.textTranslator = textTranslator;
        this.languageChangeListener = languageChangeListener;
        this.sourceLanguage = "Auto";
        this.targetLanguage = textTranslator.getTargetLanguage();
        this.recentlyUsedLanguages = new RecentlyUsedLanguage(context);
        this.dialogTheme = getDefaultLayoutTheme();
        this.layoutState = LayoutState.HIDDEN;
    }

    private final int calculateMaxChangeLangTextWidth() {
        return Math.min(this.context.getResources().getDimensionPixelSize(R$dimen.lang_change_layout_text_max_width), (getLayoutMaxWidth(this.context) - this.context.getResources().getDimensionPixelSize(R$dimen.lang_change_layout_without_text_width)) / 2);
    }

    private final void cancelAutoAnimation() {
        LottieAnimationView lottieAnimationView;
        if (!this.isAnimationPlayed || (lottieAnimationView = this.langChangeAnimationView) == null) {
            return;
        }
        lottieAnimationView.setVisibility(8);
    }

    private final float getButtonOffsetX() {
        float width;
        FrameLayout frameLayout = this.langChangeLayoutContainer;
        ViewParent parent = frameLayout != null ? frameLayout.getParent() : null;
        View view = parent instanceof View ? (View) parent : null;
        if (view == null) {
            return 0.0f;
        }
        float width2 = view.getWidth() / 2.0f;
        LinearLayout linearLayout = this.langCodeButton;
        if (linearLayout != null) {
            int[] iArr = new int[2];
            int[] iArr2 = new int[2];
            linearLayout.getLocationOnScreen(iArr);
            view.getLocationOnScreen(iArr2);
            width = (linearLayout.getWidth() / 2.0f) + (iArr[0] - iArr2[0]);
        } else {
            width = width2;
        }
        return width - width2;
    }

    private final TranslateDialogTheme getDefaultLayoutTheme() {
        return new TranslateDialogTheme(R$drawable.lang_code_background, this.context.getColor(R$color.language_layout_text_color), R$drawable.lang_change_background, R$drawable.lang_close_btn_background, this.context.getColor(R$color.lang_change_close_tint_color), R$drawable.language_item_background, R$raw.translation_auto_detecting);
    }

    private final String getDisplaySourceLanguage() {
        String str = this.sourceLanguage;
        ImageTranslator imageTranslator = this.imageTranslator;
        if (AbstractC6405j.m14274b(str, "Auto")) {
            int size = imageTranslator.getDetectedLanguageList().size();
            LibLogger.m5344i("TranslateLanguageHelper", "detected lang number: " + size);
            if (size == 1) {
                return imageTranslator.getMostDetectedLanguage();
            }
        }
        return str;
    }

    private final int getLayoutMaxWidth(Context context) {
        Object systemService = context.getSystemService("window");
        AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        int iWidth = ((WindowManager) systemService).getCurrentWindowMetrics().getBounds().width() - (context.getResources().getDimensionPixelSize(R$dimen.lang_change_layout_horizontal_margin) * 2);
        return iWidth < context.getResources().getDimensionPixelSize(R$dimen.lang_change_layout_min_width) ? iWidth : Math.min(iWidth, this.isFoldableMain ? context.getResources().getDimensionPixelSize(R$dimen.lang_change_layout_width_foldable) : context.getResources().getDimensionPixelSize(R$dimen.lang_change_layout_width));
    }

    private final void initLangChangeLayout() {
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        LottieAnimationView lottieAnimationView;
        Drawable drawable;
        Drawable drawable2;
        Drawable drawable3;
        FrameLayout frameLayout = this.outerLayout;
        FrameLayout frameLayout2 = frameLayout != null ? (FrameLayout) frameLayout.findViewById(R$id.lang_change_layout_container) : null;
        this.langChangeLayoutContainer = frameLayout2;
        this.langChangeLayout = frameLayout2 != null ? (LinearLayout) frameLayout2.findViewById(R$id.lang_change_layout) : null;
        FrameLayout frameLayout3 = this.langChangeLayoutContainer;
        if (frameLayout3 == null || (linearLayout = (LinearLayout) frameLayout3.findViewById(R$id.lang_change_swap_button)) == null) {
            linearLayout = null;
        } else {
            linearLayout.setOnClickListener(new ViewOnClickListenerC6735b(this, 0));
            linearLayout.setContentDescription(linearLayout.getContext().getResources().getString(R$string.lang_select_swap));
            linearLayout.setTooltipText(linearLayout.getContext().getResources().getString(R$string.lang_select_swap));
        }
        this.langChangeSwapButton = linearLayout;
        FrameLayout frameLayout4 = this.langChangeLayoutContainer;
        if (frameLayout4 == null || (linearLayout2 = (LinearLayout) frameLayout4.findViewById(R$id.lang_change_close_button)) == null) {
            linearLayout2 = null;
        } else {
            linearLayout2.setOnClickListener(new ViewOnClickListenerC6735b(this, 1));
            linearLayout2.setContentDescription(linearLayout2.getContext().getResources().getString(R$string.lang_select_close));
            linearLayout2.setTooltipText(linearLayout2.getContext().getResources().getString(R$string.lang_select_close));
            linearLayout2.setBackground(linearLayout2.getContext().getDrawable(this.dialogTheme.getCloseButtonBackground()));
        }
        this.langChangeCloseButton = linearLayout2;
        LinearLayout linearLayout3 = this.langChangeSwapButton;
        if (linearLayout3 != null) {
            linearLayout3.setBackground(this.context.getDrawable(this.dialogTheme.getItemBackground()));
        }
        FrameLayout frameLayout5 = this.langChangeLayoutContainer;
        if (frameLayout5 != null) {
            frameLayout5.setBackground(frameLayout5.getContext().getDrawable(this.dialogTheme.getDialogBackground()));
            ImageView imageView = (ImageView) frameLayout5.findViewById(R$id.lang_change_target_more_button);
            if (imageView != null && (drawable3 = imageView.getDrawable()) != null) {
                drawable3.setTint(this.dialogTheme.getTextColor());
            }
            ImageView imageView2 = (ImageView) frameLayout5.findViewById(R$id.lang_change_source_more_button);
            if (imageView2 != null && (drawable2 = imageView2.getDrawable()) != null) {
                drawable2.setTint(this.dialogTheme.getTextColor());
            }
            if (Rune.INSTANCE.getSUPPORT_DISABLED_MENU_K05()) {
                ImageView imageView3 = (ImageView) frameLayout5.findViewById(R$id.lang_change_target_more_button);
                if (imageView3 != null) {
                    imageView3.setVisibility(8);
                }
                ImageView imageView4 = (ImageView) frameLayout5.findViewById(R$id.lang_change_source_more_button);
                if (imageView4 != null) {
                    imageView4.setVisibility(8);
                }
            }
            ImageView imageView5 = (ImageView) frameLayout5.findViewById(R$id.lang_change_close_icon);
            if (imageView5 != null && (drawable = imageView5.getDrawable()) != null) {
                drawable.setTint(this.dialogTheme.getTextColor());
            }
        }
        FrameLayout frameLayout6 = this.outerLayout;
        LottieAnimationView lottieAnimationView2 = frameLayout6 != null ? (LottieAnimationView) frameLayout6.findViewById(R$id.lang_change_animation_view) : null;
        this.langChangeAnimationView = lottieAnimationView2;
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.setAnimation(this.dialogTheme.getTranslationAutoDetectingAnimation());
        }
        if (Rune.INSTANCE.getSUPPORT_DISABLED_MENU_K05() && (lottieAnimationView = this.langChangeAnimationView) != null) {
            lottieAnimationView.setVisibility(8);
        }
        initSourceLangChangeLayout();
        initTargetLangChangeLayout();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initLangChangeLayout$lambda$7$lambda$6(TranslateLanguageHelperImpl translateLanguageHelperImpl, View view) {
        if (AbstractC6405j.m14274b(translateLanguageHelperImpl.sourceLanguage, "Auto")) {
            String mostDetectedLanguage = translateLanguageHelperImpl.imageTranslator.getMostDetectedLanguage();
            String str = translateLanguageHelperImpl.targetLanguage;
            translateLanguageHelperImpl.targetLanguage = mostDetectedLanguage;
            translateLanguageHelperImpl.textTranslator.setTargetLanguage(mostDetectedLanguage);
            translateLanguageHelperImpl.sourceLanguage = str;
            translateLanguageHelperImpl.textTranslator.setSourceLanguage(str);
        } else {
            String str2 = translateLanguageHelperImpl.targetLanguage;
            String str3 = translateLanguageHelperImpl.sourceLanguage;
            translateLanguageHelperImpl.targetLanguage = str3;
            translateLanguageHelperImpl.textTranslator.setTargetLanguage(str3);
            translateLanguageHelperImpl.sourceLanguage = str2;
            translateLanguageHelperImpl.textTranslator.setSourceLanguage(str2);
        }
        translateLanguageHelperImpl.imageTranslator.removeCache();
        updateLanguage$default(translateLanguageHelperImpl, false, 1, null);
        TranslateLanguageListener translateLanguageListener = translateLanguageHelperImpl.translateLanguageListener;
        if (translateLanguageListener != null) {
            translateLanguageListener.onSwapClicked();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initLangChangeLayout$lambda$9$lambda$8(TranslateLanguageHelperImpl translateLanguageHelperImpl, View view) {
        TranslateLanguageListener translateLanguageListener = translateLanguageHelperImpl.translateLanguageListener;
        if (translateLanguageListener != null) {
            translateLanguageListener.onCloseClicked();
        }
        translateLanguageHelperImpl.invalidateLayout(LayoutState.LANGUAGE_CODE_BUTTON);
        translateLanguageHelperImpl.cancelAutoAnimation();
    }

    private final void initLangCodeButton() {
        LinearLayout linearLayout;
        LangCodeButtonShadowDrawable langCodeButtonShadowDrawable;
        FrameLayout frameLayout = this.outerLayout;
        if (frameLayout == null || (linearLayout = (LinearLayout) frameLayout.findViewById(R$id.lang_code_button)) == null) {
            linearLayout = null;
        } else {
            linearLayout.setOnClickListener(new ViewOnClickListenerC6735b(this, 2));
            Drawable drawable = linearLayout.getContext().getDrawable(this.dialogTheme.getCodeBackground());
            if (drawable != null) {
                Context context = linearLayout.getContext();
                AbstractC6405j.m14277e(context, "getContext(...)");
                langCodeButtonShadowDrawable = new LangCodeButtonShadowDrawable(context, drawable);
            } else {
                langCodeButtonShadowDrawable = null;
            }
            linearLayout.setBackground(langCodeButtonShadowDrawable);
        }
        this.langCodeButton = linearLayout;
        updateLangCodeButtonLayout();
        LinearLayout linearLayout2 = this.langCodeButton;
        TextView textView = linearLayout2 != null ? (TextView) linearLayout2.findViewById(R$id.lang_code_text) : null;
        this.langCodeTextView = textView;
        if (textView != null) {
            textView.setTextColor(this.dialogTheme.getTextColor());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initLangCodeButton$lambda$2$lambda$0(TranslateLanguageHelperImpl translateLanguageHelperImpl, View view) {
        TranslateLanguageListener translateLanguageListener = translateLanguageHelperImpl.translateLanguageListener;
        if (translateLanguageListener != null) {
            translateLanguageListener.onCodeClicked();
        }
        translateLanguageHelperImpl.updateLanguage(false);
        translateLanguageHelperImpl.invalidateLayout(LayoutState.LANGUAGE_CHANGE_LAYOUT);
    }

    private final void initSourceLangChangeLayout() {
        LinearLayout linearLayout;
        TextView textView;
        FrameLayout frameLayout = this.langChangeLayoutContainer;
        if (frameLayout == null || (linearLayout = (LinearLayout) frameLayout.findViewById(R$id.lang_change_source_layout)) == null) {
            linearLayout = null;
        } else {
            linearLayout.setOnClickListener(new ViewOnClickListenerC6736c(this, linearLayout, 1));
        }
        this.langChangeSourceLayout = linearLayout;
        Rune rune = Rune.INSTANCE;
        if (rune.getSUPPORT_DISABLED_MENU_K05()) {
            LinearLayout linearLayout2 = this.langChangeSourceLayout;
            if (linearLayout2 != null) {
                linearLayout2.setOnClickListener(null);
            }
            LinearLayout linearLayout3 = this.langChangeSourceLayout;
            if (linearLayout3 != null) {
                linearLayout3.setClickable(false);
            }
        }
        LinearLayout linearLayout4 = this.langChangeSourceLayout;
        this.langChangeSourceTextView = linearLayout4 != null ? (TextView) linearLayout4.findViewById(R$id.lang_change_source_text) : null;
        if (!rune.getSUPPORT_DISABLED_MENU_K05() && (textView = this.langChangeSourceTextView) != null) {
            textView.semSetButtonShapeEnabled(true);
        }
        TextView textView2 = this.langChangeSourceTextView;
        if (textView2 != null) {
            textView2.setTextColor(this.dialogTheme.getTextColor());
        }
        TextView textView3 = this.langChangeSourceTextView;
        if (textView3 != null) {
            textView3.setMaxWidth(calculateMaxChangeLangTextWidth());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initSourceLangChangeLayout$lambda$17$lambda$16(TranslateLanguageHelperImpl translateLanguageHelperImpl, LinearLayout linearLayout, View view) {
        int[] iArr = new int[2];
        FrameLayout frameLayout = translateLanguageHelperImpl.langChangeLayoutContainer;
        if (frameLayout != null) {
            frameLayout.getLocationOnScreen(iArr);
        }
        TranslateLanguageListener translateLanguageListener = translateLanguageHelperImpl.translateLanguageListener;
        if (translateLanguageListener != null) {
            translateLanguageListener.onSourceExpanded();
        }
        Context context = linearLayout.getContext();
        AbstractC6405j.m14277e(context, "getContext(...)");
        int i11 = 0;
        LanguageSelectFragment languageSelectFragment = new LanguageSelectFragment(context, translateLanguageHelperImpl.langPackManager, true, translateLanguageHelperImpl.sourceLanguage, translateLanguageHelperImpl.dialogTheme, translateLanguageHelperImpl.recentlyUsedLanguages.getRecentlyUsedLanguages(true), new C6737d(translateLanguageHelperImpl, i11), new C6738e(translateLanguageHelperImpl, i11));
        Context context2 = linearLayout.getContext();
        AbstractC6405j.m14276d(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        languageSelectFragment.show(((AbstractActivityC0464l0) context2).m1360w(), "TranslateLanguageHelper");
        Bundle bundle = new Bundle();
        bundle.putInt("ANCHOR_X", iArr[0]);
        bundle.putInt("ANCHOR_BOTTOM", translateLanguageHelperImpl.langChangeLayoutBottomOnScreen());
        languageSelectFragment.setArguments(bundle);
        translateLanguageHelperImpl.sourceLangSelectFragment = languageSelectFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initSourceLangChangeLayout$lambda$17$lambda$16$lambda$11(TranslateLanguageHelperImpl translateLanguageHelperImpl, OnDeviceLanguage onDeviceLanguage, boolean z9) {
        String code;
        String str = translateLanguageHelperImpl.sourceLanguage;
        if (onDeviceLanguage == null || (code = onDeviceLanguage.getCode()) == null) {
            code = translateLanguageHelperImpl.sourceLanguage;
        }
        translateLanguageHelperImpl.sourceLanguage = code;
        translateLanguageHelperImpl.textTranslator.setSourceLanguage(code);
        if (!AbstractC6405j.m14274b(str, translateLanguageHelperImpl.sourceLanguage)) {
            translateLanguageHelperImpl.imageTranslator.removeCache();
        }
        updateLanguage$default(translateLanguageHelperImpl, false, 1, null);
        TranslateLanguageListener translateLanguageListener = translateLanguageHelperImpl.translateLanguageListener;
        if (translateLanguageListener != null) {
            translateLanguageListener.onSourceSelected(translateLanguageHelperImpl.sourceLanguage, z9);
        }
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initSourceLangChangeLayout$lambda$17$lambda$16$lambda$12(TranslateLanguageHelperImpl translateLanguageHelperImpl) {
        TranslateLanguageListener translateLanguageListener = translateLanguageHelperImpl.translateLanguageListener;
        if (translateLanguageListener != null) {
            translateLanguageListener.onAddLanguagesClicked(true);
        }
        return Unit.f28134a;
    }

    private final void initTargetLangChangeLayout() {
        LinearLayout linearLayout;
        TextView textView;
        FrameLayout frameLayout = this.langChangeLayoutContainer;
        if (frameLayout == null || (linearLayout = (LinearLayout) frameLayout.findViewById(R$id.lang_change_target_layout)) == null) {
            linearLayout = null;
        } else {
            linearLayout.setOnClickListener(new ViewOnClickListenerC6736c(this, linearLayout, 0));
        }
        this.langChangeTargetLayout = linearLayout;
        Rune rune = Rune.INSTANCE;
        if (rune.getSUPPORT_DISABLED_MENU_K05()) {
            LinearLayout linearLayout2 = this.langChangeTargetLayout;
            if (linearLayout2 != null) {
                linearLayout2.setOnClickListener(null);
            }
            LinearLayout linearLayout3 = this.langChangeTargetLayout;
            if (linearLayout3 != null) {
                linearLayout3.setClickable(false);
            }
        }
        LinearLayout linearLayout4 = this.langChangeTargetLayout;
        this.langChangeTargetTextView = linearLayout4 != null ? (TextView) linearLayout4.findViewById(R$id.lang_change_target_text) : null;
        if (!rune.getSUPPORT_DISABLED_MENU_K05() && (textView = this.langChangeTargetTextView) != null) {
            textView.semSetButtonShapeEnabled(true);
        }
        TextView textView2 = this.langChangeTargetTextView;
        if (textView2 != null) {
            textView2.setTextColor(this.dialogTheme.getTextColor());
        }
        TextView textView3 = this.langChangeTargetTextView;
        if (textView3 != null) {
            textView3.setMaxWidth(calculateMaxChangeLangTextWidth());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initTargetLangChangeLayout$lambda$24$lambda$23(TranslateLanguageHelperImpl translateLanguageHelperImpl, LinearLayout linearLayout, View view) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        TranslateLanguageListener translateLanguageListener = translateLanguageHelperImpl.translateLanguageListener;
        if (translateLanguageListener != null) {
            translateLanguageListener.onTargetExpanded();
        }
        Context context = linearLayout.getContext();
        AbstractC6405j.m14277e(context, "getContext(...)");
        int i11 = 1;
        LanguageSelectFragment languageSelectFragment = new LanguageSelectFragment(context, translateLanguageHelperImpl.langPackManager, false, translateLanguageHelperImpl.targetLanguage, translateLanguageHelperImpl.dialogTheme, translateLanguageHelperImpl.recentlyUsedLanguages.getRecentlyUsedLanguages(false), new C6737d(translateLanguageHelperImpl, i11), new C6738e(translateLanguageHelperImpl, i11));
        Context context2 = linearLayout.getContext();
        AbstractC6405j.m14276d(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        languageSelectFragment.show(((AbstractActivityC0464l0) context2).m1360w(), "TranslateLanguageHelper");
        Bundle bundle = new Bundle();
        bundle.putInt("ANCHOR_X", iArr[0]);
        bundle.putInt("ANCHOR_BOTTOM", translateLanguageHelperImpl.langChangeLayoutBottomOnScreen());
        languageSelectFragment.setArguments(bundle);
        translateLanguageHelperImpl.targetLangSelectFragment = languageSelectFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initTargetLangChangeLayout$lambda$24$lambda$23$lambda$18(TranslateLanguageHelperImpl translateLanguageHelperImpl, OnDeviceLanguage onDeviceLanguage, boolean z9) {
        String code;
        String str = translateLanguageHelperImpl.targetLanguage;
        if (onDeviceLanguage == null || (code = onDeviceLanguage.getCode()) == null) {
            code = translateLanguageHelperImpl.targetLanguage;
        }
        translateLanguageHelperImpl.targetLanguage = code;
        translateLanguageHelperImpl.textTranslator.setTargetLanguage(code);
        if (!AbstractC6405j.m14274b(str, translateLanguageHelperImpl.targetLanguage)) {
            translateLanguageHelperImpl.imageTranslator.removeCache();
        }
        updateLanguage$default(translateLanguageHelperImpl, false, 1, null);
        TranslateLanguageListener translateLanguageListener = translateLanguageHelperImpl.translateLanguageListener;
        if (translateLanguageListener != null) {
            translateLanguageListener.onTargetSelected(translateLanguageHelperImpl.targetLanguage, z9);
        }
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initTargetLangChangeLayout$lambda$24$lambda$23$lambda$19(TranslateLanguageHelperImpl translateLanguageHelperImpl) {
        TranslateLanguageListener translateLanguageListener = translateLanguageHelperImpl.translateLanguageListener;
        if (translateLanguageListener != null) {
            translateLanguageListener.onAddLanguagesClicked(false);
        }
        return Unit.f28134a;
    }

    private final void initViewInternal() {
        updateIsFoldableMain();
        LinearLayout linearLayout = this.langManageLayout;
        if (linearLayout != null) {
            linearLayout.setClipChildren(false);
        }
        LinearLayout linearLayout2 = this.langManageLayout;
        if (linearLayout2 != null) {
            linearLayout2.removeAllViews();
        }
        LayoutInflater.from(this.context).inflate(R$layout.translate_lang_layout, this.langManageLayout);
        LinearLayout linearLayout3 = this.langManageLayout;
        this.outerLayout = linearLayout3 != null ? (FrameLayout) linearLayout3.findViewById(R$id.lang_outer_layout) : null;
        initLangCodeButton();
        initLangChangeLayout();
        this.sourceLanguage = this.textTranslator.getSourceLanguage();
        String targetLanguage = this.textTranslator.getTargetLanguage();
        this.targetLanguage = targetLanguage;
        LibLogger.m5344i("TranslateLanguageHelper", "initViewInternal - restored sourceLanguage=" + this.sourceLanguage + ", targetLanguage=" + targetLanguage);
        updateLanguage(false);
    }

    private final int langChangeLayoutBottomOnScreen() {
        FrameLayout frameLayout = this.langChangeLayoutContainer;
        if (frameLayout == null) {
            return 0;
        }
        int[] iArr = new int[2];
        frameLayout.getLocationOnScreen(iArr);
        return frameLayout.getHeight() + iArr[1];
    }

    private final void playAutoAnimation() {
        if (Rune.INSTANCE.getSUPPORT_DISABLED_MENU_K05() || this.isAnimationPlayed) {
            return;
        }
        this.isAnimationPlayed = true;
        LottieAnimationView lottieAnimationView = this.langChangeAnimationView;
        if (lottieAnimationView != null) {
            lottieAnimationView.m3558d();
        }
    }

    private final void updateIsFoldableMain() {
        boolean z9 = Rune.INSTANCE.getSUPPORT_FOLDABLE_TYPE_FOLD() && DeviceUtils.INSTANCE.getLidState(this.context) == 0;
        this.isFoldableMain = z9;
        LibLogger.m5344i("TranslateLanguageHelper", "isFoldableMain = " + z9);
    }

    private final void updateLangCodeButton() {
        String strSubstring;
        if (this.targetLanguage.length() == 4) {
            strSubstring = this.targetLanguage.substring(0, 2);
            AbstractC6405j.m14277e(strSubstring, "substring(...)");
        } else {
            strSubstring = this.targetLanguage;
        }
        if (AbstractC6405j.m14274b(strSubstring, "ko")) {
            strSubstring = "kr";
        }
        LibLogger.m5344i("TranslateLanguageHelper", "update language code button text to \"" + strSubstring + "\"");
        String displayNameFromLangCode = LanguageUtil.INSTANCE.getDisplayNameFromLangCode(this.context, this.targetLanguage);
        LinearLayout linearLayout = this.langCodeButton;
        if (linearLayout != null) {
            linearLayout.setTooltipText(displayNameFromLangCode);
            linearLayout.setContentDescription(displayNameFromLangCode);
        }
        TextView textView = this.langCodeTextView;
        if (textView != null) {
            String upperCase = strSubstring.toUpperCase(Locale.ROOT);
            AbstractC6405j.m14277e(upperCase, "toUpperCase(...)");
            textView.setText(upperCase);
        }
    }

    private final void updateLangCodeButtonLayout() {
        LinearLayout linearLayout = this.langCodeButton;
        if (linearLayout != null) {
            Object systemService = linearLayout.getContext().getSystemService("window");
            AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            Insets insets = ((WindowManager) systemService).getCurrentWindowMetrics().getWindowInsets().getInsets(WindowInsets.Type.navigationBars());
            AbstractC6405j.m14277e(insets, "getInsets(...)");
            int i11 = linearLayout.getResources().getConfiguration().getLayoutDirection() == 1 ? insets.left : insets.right;
            int dimensionPixelSize = linearLayout.getResources().getDimensionPixelSize(R$dimen.lang_code_button_base_margin);
            int dimensionPixelSize2 = this.isFoldableMain ? linearLayout.getResources().getDimensionPixelSize(R$dimen.lang_code_button_margin_foldable_main) : linearLayout.getResources().getDimensionPixelSize(R$dimen.lang_code_button_margin);
            ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.setMarginEnd(dimensionPixelSize + dimensionPixelSize2 + i11);
            }
            linearLayout.requestLayout();
        }
    }

    private final void updateLanguage(boolean doTranslate) {
        updateSourceLanguage();
        updateTargetLanguage();
        updateLangCodeButton();
        this.recentlyUsedLanguages.updateLanguages(this.sourceLanguage, this.targetLanguage);
        LanguageChangeListener languageChangeListener = this.languageChangeListener;
        if (languageChangeListener != null) {
            languageChangeListener.onLanguageChanged(doTranslate);
        }
    }

    public static /* synthetic */ void updateLanguage$default(TranslateLanguageHelperImpl translateLanguageHelperImpl, boolean z9, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z9 = true;
        }
        translateLanguageHelperImpl.updateLanguage(z9);
    }

    private final void updateSourceLanguage() {
        this.sourceLanguage = this.textTranslator.getSourceLanguage();
        String displaySourceLanguage = getDisplaySourceLanguage();
        LibLogger.m5344i("TranslateLanguageHelper", "update source language to \"" + displaySourceLanguage + "\"");
        TextView textView = this.langChangeSourceTextView;
        if (textView != null) {
            textView.setText(LanguageUtil.INSTANCE.getDisplayNameFromLangCode(this.context, displaySourceLanguage));
        }
        this.imageTranslator.setSourceLanguage(this.sourceLanguage);
    }

    private final void updateTargetLanguage() {
        String targetLanguage = this.textTranslator.getTargetLanguage();
        this.targetLanguage = targetLanguage;
        LibLogger.m5344i("TranslateLanguageHelper", "update target language to \"" + targetLanguage + "\"");
        TextView textView = this.langChangeTargetTextView;
        if (textView != null) {
            textView.setText(LanguageUtil.INSTANCE.getDisplayNameFromLangCode(this.context, this.targetLanguage));
        }
        this.imageTranslator.setTargetLanguage(this.targetLanguage);
    }

    public final LayoutState getLayoutState() {
        return this.layoutState;
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.translate.TranslateLanguageHelper
    public void initLayout(LinearLayout layout) {
        AbstractC6405j.m14278f(layout, "layout");
        LibLogger.m5344i("TranslateLanguageHelper", "initialize TranslateLanguageHelper layout");
        this.langManageLayout = layout;
        this.isAnimationPlayed = false;
        initViewInternal();
        invalidateLayout(LayoutState.HIDDEN);
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.translate.TranslateLanguageHelper
    public void invalidateLayout(LayoutState state) {
        AbstractC6405j.m14278f(state, "state");
        LibLogger.m5344i("TranslateLanguageHelper", "invalidateLayout (" + this.layoutState + " -> " + state + ")");
        updateLangCodeButtonLayout();
        int layoutMaxWidth = getLayoutMaxWidth(this.context);
        float buttonOffsetX = getButtonOffsetX();
        int dimensionPixelSize = this.context.getResources().getDimensionPixelSize(R$dimen.lang_code_button_size);
        if (this.langManageLayout != null) {
            int i11 = WhenMappings.$EnumSwitchMapping$0[state.ordinal()];
            if (i11 == 1) {
                LinearLayout linearLayout = this.langCodeButton;
                if (linearLayout != null) {
                    linearLayout.setVisibility(4);
                }
                FrameLayout frameLayout = this.langChangeLayoutContainer;
                if (frameLayout != null) {
                    frameLayout.setVisibility(4);
                }
                cancelAutoAnimation();
            } else if (i11 == 2) {
                if (this.layoutState == LayoutState.LANGUAGE_CHANGE_LAYOUT) {
                    TranslateLayoutAnimator.INSTANCE.playCollapseLayoutAnimation(this.outerLayout, this.langChangeLayoutContainer, this.langChangeLayout, this.langCodeButton, layoutMaxWidth, dimensionPixelSize, buttonOffsetX);
                } else {
                    LinearLayout linearLayout2 = this.langCodeButton;
                    if (linearLayout2 != null) {
                        linearLayout2.setVisibility(0);
                    }
                }
                cancelAutoAnimation();
            } else {
                if (i11 != 3) {
                    throw new C0436e0(7);
                }
                if (this.layoutState == LayoutState.LANGUAGE_CODE_BUTTON) {
                    TranslateLayoutAnimator.INSTANCE.playExpandLayoutAnimation(this.outerLayout, this.langChangeLayoutContainer, this.langChangeLayout, this.langCodeButton, layoutMaxWidth, dimensionPixelSize, buttonOffsetX);
                }
                FrameLayout frameLayout2 = this.langChangeLayoutContainer;
                if (frameLayout2 != null) {
                    ViewGroup.LayoutParams layoutParams = frameLayout2.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.width = layoutMaxWidth;
                    }
                    frameLayout2.requestLayout();
                    frameLayout2.setVisibility(0);
                }
                LinearLayout linearLayout3 = this.langCodeButton;
                if (linearLayout3 != null) {
                    linearLayout3.setVisibility(4);
                }
                playAutoAnimation();
            }
        }
        this.layoutState = state;
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.translate.TranslateLanguageHelper
    public void onConfigurationChanged() {
        if (this.langManageLayout != null) {
            initViewInternal();
            invalidateLayout(this.layoutState);
        }
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.translate.TranslateLanguageHelper
    public void setListener(TranslateLanguageListener listener) {
        AbstractC6405j.m14278f(listener, "listener");
        this.translateLanguageListener = listener;
    }
}
