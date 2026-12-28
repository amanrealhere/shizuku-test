package com.samsung.android.app.smartcapture.aiassist.translate;

import af.ViewOnClickListenerC0248f;
import android.app.PendingIntent;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.graphics.RectF;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.C0436e0;
import cg.C1700b;
import com.airbnb.lottie.LottieAnimationView;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.ImageOverlayHelper;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.LanguageSelectDialogManager;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.TranslateListener;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.TranslateRecentlyUsedLanguageManager;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.TranslateCapsuleCreator;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.layout.AbstractLayoutManager;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.layout.CapsuleLayoutManager;
import com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewModel;
import com.samsung.android.app.smartcapture.aiassist.model.ScreenBoundaryInfo;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.TranslateCapsule;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.TranslateCapsule$toggleCapsuleListener$1;
import com.samsung.android.app.smartcapture.aiassist.util.FocusStrokeUtil;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.baseutil.textextraction.ImageOverlayHelperWrapper;
import com.samsung.android.app.smartcapture.baseutil.textextraction.LanguageUtil;
import com.samsung.android.app.smartcapture.baseutil.view.NavigationBarUtils;
import com.samsung.android.app.smartcapture.baseutil.view.StatusBarUtils;
import com.samsung.android.app.smartcapture.baseutil.view.ViewHelper;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.scs.p071ai.asr.tasks.C2962a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.C7339v;
import p004a3.AbstractC0073a;
import p095di.ViewOnClickListenerC3995a;
import p233j4.C6078q0;
import p257k3.AbstractC6317a;
import p474u9.AbstractC10177l0;
import p474u9.AbstractC10315y5;
import p545x9.AbstractC11664aa;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/translate/TranslateLayoutManager;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/layout/AbstractLayoutManager;", "DialogState", "DialogGrowingDirection", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class TranslateLayoutManager extends AbstractLayoutManager {

    /* JADX INFO: renamed from: a */
    public final Context f12268a;

    /* JADX INFO: renamed from: b */
    public final C6078q0 f12269b;

    /* JADX INFO: renamed from: c */
    public final LoggerBase f12270c;

    /* JADX INFO: renamed from: d */
    public final ImageOverlayHelperWrapper f12271d;

    /* JADX INFO: renamed from: e */
    public final Context f12272e;

    /* JADX INFO: renamed from: f */
    public final LinearLayout f12273f;

    /* JADX INFO: renamed from: g */
    public final FrameLayout f12274g;

    /* JADX INFO: renamed from: h */
    public final LinearLayout f12275h;

    /* JADX INFO: renamed from: i */
    public final LinearLayout f12276i;

    /* JADX INFO: renamed from: j */
    public final FrameLayout f12277j;

    /* JADX INFO: renamed from: k */
    public final FrameLayout f12278k;

    /* JADX INFO: renamed from: l */
    public final FrameLayout f12279l;

    /* JADX INFO: renamed from: m */
    public final AppCompatTextView f12280m;

    /* JADX INFO: renamed from: n */
    public final AppCompatTextView f12281n;

    /* JADX INFO: renamed from: o */
    public final LottieAnimationView f12282o;

    /* JADX INFO: renamed from: p */
    public final LanguageSelectDialogManager f12283p;

    /* JADX INFO: renamed from: q */
    public final LanguageSelectDialogManager f12284q;

    /* JADX INFO: renamed from: r */
    public final TranslateRecentlyUsedLanguageManager f12285r;

    /* JADX INFO: renamed from: s */
    public DialogState f12286s;

    /* JADX INFO: renamed from: t */
    public DialogGrowingDirection f12287t;

    /* JADX INFO: renamed from: u */
    public String f12288u;

    /* JADX INFO: renamed from: v */
    public String f12289v;

    /* JADX INFO: renamed from: w */
    public String f12290w;

    /* JADX INFO: renamed from: x */
    public String f12291x;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/translate/TranslateLayoutManager$DialogGrowingDirection;", "", "UPWARD", "DOWNWARD", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class DialogGrowingDirection {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ DialogGrowingDirection[] $VALUES;
        public static final DialogGrowingDirection DOWNWARD;
        public static final DialogGrowingDirection UPWARD;

        static {
            DialogGrowingDirection dialogGrowingDirection = new DialogGrowingDirection("UPWARD", 0);
            UPWARD = dialogGrowingDirection;
            DialogGrowingDirection dialogGrowingDirection2 = new DialogGrowingDirection("DOWNWARD", 1);
            DOWNWARD = dialogGrowingDirection2;
            DialogGrowingDirection[] dialogGrowingDirectionArr = {dialogGrowingDirection, dialogGrowingDirection2};
            $VALUES = dialogGrowingDirectionArr;
            $ENTRIES = AbstractC11664aa.m20951a(dialogGrowingDirectionArr);
        }

        public static DialogGrowingDirection valueOf(String str) {
            return (DialogGrowingDirection) Enum.valueOf(DialogGrowingDirection.class, str);
        }

        public static DialogGrowingDirection[] values() {
            return (DialogGrowingDirection[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/translate/TranslateLayoutManager$DialogState;", "", "NO_DIALOG", "SOURCE_DIALOG", "TARGET_DIALOG", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class DialogState {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ DialogState[] $VALUES;
        public static final DialogState NO_DIALOG;
        public static final DialogState SOURCE_DIALOG;
        public static final DialogState TARGET_DIALOG;

        static {
            DialogState dialogState = new DialogState("NO_DIALOG", 0);
            NO_DIALOG = dialogState;
            DialogState dialogState2 = new DialogState("SOURCE_DIALOG", 1);
            SOURCE_DIALOG = dialogState2;
            DialogState dialogState3 = new DialogState("TARGET_DIALOG", 2);
            TARGET_DIALOG = dialogState3;
            DialogState[] dialogStateArr = {dialogState, dialogState2, dialogState3};
            $VALUES = dialogStateArr;
            $ENTRIES = AbstractC11664aa.m20951a(dialogStateArr);
        }

        public static DialogState valueOf(String str) {
            return (DialogState) Enum.valueOf(DialogState.class, str);
        }

        public static DialogState[] values() {
            return (DialogState[]) $VALUES.clone();
        }
    }

    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f12292a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f12293b;

        static {
            int[] iArr = new int[DialogGrowingDirection.values().length];
            try {
                iArr[DialogGrowingDirection.UPWARD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DialogGrowingDirection.DOWNWARD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f12292a = iArr;
            int[] iArr2 = new int[DialogState.values().length];
            try {
                iArr2[DialogState.SOURCE_DIALOG.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[DialogState.TARGET_DIALOG.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[DialogState.NO_DIALOG.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            f12293b = iArr2;
        }
    }

    public TranslateLayoutManager(Context context, View rootView, TextExtractionViewModel textExtractionViewModel, C6078q0 c6078q0) {
        String strM6703a;
        AbstractC6405j.m14278f(rootView, "rootView");
        AbstractC6405j.m14278f(textExtractionViewModel, "textExtractionViewModel");
        this.f12268a = context;
        this.f12269b = c6078q0;
        Logger.f13199a.getClass();
        this.f12270c = Logger.Companion.m6513b("TranslateLayoutManager");
        ImageOverlayHelperWrapper imageOverlayHelperWrapper = textExtractionViewModel.f11882Z;
        if (imageOverlayHelperWrapper == null) {
            AbstractC6405j.m14283k("imageOverlayHelper");
            throw null;
        }
        this.f12271d = imageOverlayHelperWrapper;
        this.f12272e = context.getApplicationContext();
        View viewFindViewById = rootView.findViewById(R.id.translate_layout_container);
        AbstractC6405j.m14277e(viewFindViewById, "findViewById(...)");
        LinearLayout linearLayout = (LinearLayout) viewFindViewById;
        this.f12273f = linearLayout;
        TranslateRecentlyUsedLanguageManager translateRecentlyUsedLanguageManager = new TranslateRecentlyUsedLanguageManager(context);
        this.f12285r = translateRecentlyUsedLanguageManager;
        DialogState dialogState = DialogState.NO_DIALOG;
        this.f12286s = dialogState;
        this.f12287t = DialogGrowingDirection.DOWNWARD;
        Rune.f13043a.getClass();
        boolean z9 = Rune.f13005H;
        this.f12288u = z9 ? (String) LanguageUtil.m6704a(LanguageUtil.f13438a).f28131a : "Auto";
        String str = "en";
        if (z9) {
            strM6703a = (String) LanguageUtil.m6704a(LanguageUtil.f13438a).f28132b;
        } else {
            strM6703a = imageOverlayHelperWrapper.m6703a();
            if (strM6703a == null) {
                strM6703a = "en";
            }
        }
        this.f12289v = strM6703a;
        this.f12290w = z9 ? (String) LanguageUtil.m6704a(LanguageUtil.f13438a).f28131a : "Auto";
        if (z9) {
            str = (String) LanguageUtil.m6704a(LanguageUtil.f13438a).f28132b;
        } else {
            String strM6703a2 = imageOverlayHelperWrapper.m6703a();
            if (strM6703a2 != null) {
                str = strM6703a2;
            }
        }
        this.f12291x = str;
        LayoutInflater.from(context).inflate(R.layout.ai_select_translate_translate_lang_layout, linearLayout);
        View viewFindViewById2 = linearLayout.findViewById(R.id.ai_select_translate_lang_change_layout_container);
        AbstractC6405j.m14277e(viewFindViewById2, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewFindViewById2;
        this.f12274g = frameLayout;
        frameLayout.setOnClickListener(new ViewOnClickListenerC3995a());
        View viewFindViewById3 = frameLayout.findViewById(R.id.ai_select_translate_lang_change_close_button);
        AbstractC6405j.m14277e(viewFindViewById3, "findViewById(...)");
        LinearLayout linearLayout2 = (LinearLayout) viewFindViewById3;
        FocusStrokeUtil.f12431a.getClass();
        final int i11 = 0;
        FocusStrokeUtil.m6087a(linearLayout2, false);
        linearLayout2.setOnClickListener(new View.OnClickListener(this) { // from class: com.samsung.android.app.smartcapture.aiassist.translate.a

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ TranslateLayoutManager f12326b;

            {
                this.f12326b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws PendingIntent.CanceledException {
                TranslateCapsule translateCapsule;
                TranslateCapsule$toggleCapsuleListener$1 translateCapsule$toggleCapsuleListener$1;
                switch (i11) {
                    case 0:
                        TranslateLayoutManager.DialogState dialogState2 = TranslateLayoutManager.DialogState.NO_DIALOG;
                        TranslateLayoutManager translateLayoutManager = this.f12326b;
                        translateLayoutManager.m6054f(dialogState2);
                        TranslateCapsuleCreator.f10973a.getClass();
                        TranslateListener translateListener = TranslateCapsuleCreator.f10976d;
                        if (translateListener != null) {
                            translateListener.mo5706a();
                        }
                        WeakReference weakReference = TranslateCapsuleCreator.f10975c;
                        if (weakReference != null && (translateCapsule = (TranslateCapsule) weakReference.get()) != null && (translateCapsule$toggleCapsuleListener$1 = translateCapsule.f12075o) != null) {
                            TranslateCapsule translateCapsule2 = translateCapsule$toggleCapsuleListener$1.f12076a;
                            translateCapsule2.f12073m.m6514d("Off", new Object[0]);
                            translateCapsule2.f12072l.invoke();
                        }
                        translateLayoutManager.f12269b.invoke();
                        break;
                    case 1:
                        TranslateLayoutManager translateLayoutManager2 = this.f12326b;
                        translateLayoutManager2.f12283p.m5702c();
                        translateLayoutManager2.m6054f(TranslateLayoutManager.DialogState.SOURCE_DIALOG);
                        break;
                    default:
                        TranslateLayoutManager translateLayoutManager3 = this.f12326b;
                        translateLayoutManager3.f12284q.m5702c();
                        translateLayoutManager3.m6054f(TranslateLayoutManager.DialogState.TARGET_DIALOG);
                        break;
                }
            }
        });
        View viewFindViewById4 = frameLayout.findViewById(R.id.ai_select_translate_lang_change_swap_button);
        AbstractC6405j.m14277e(viewFindViewById4, "findViewById(...)");
        LinearLayout linearLayout3 = (LinearLayout) viewFindViewById4;
        FocusStrokeUtil.m6087a(linearLayout3, false);
        linearLayout3.setOnClickListener(new ViewOnClickListenerC0248f(7, this));
        View viewFindViewById5 = frameLayout.findViewById(R.id.ai_select_translate_lang_change_source_layout);
        AbstractC6405j.m14277e(viewFindViewById5, "findViewById(...)");
        LinearLayout linearLayout4 = (LinearLayout) viewFindViewById5;
        this.f12275h = linearLayout4;
        final int i12 = 1;
        if (!z9) {
            FocusStrokeUtil.m6087a(linearLayout4, false);
            linearLayout4.setOnClickListener(new View.OnClickListener(this) { // from class: com.samsung.android.app.smartcapture.aiassist.translate.a

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ TranslateLayoutManager f12326b;

                {
                    this.f12326b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) throws PendingIntent.CanceledException {
                    TranslateCapsule translateCapsule;
                    TranslateCapsule$toggleCapsuleListener$1 translateCapsule$toggleCapsuleListener$1;
                    switch (i12) {
                        case 0:
                            TranslateLayoutManager.DialogState dialogState2 = TranslateLayoutManager.DialogState.NO_DIALOG;
                            TranslateLayoutManager translateLayoutManager = this.f12326b;
                            translateLayoutManager.m6054f(dialogState2);
                            TranslateCapsuleCreator.f10973a.getClass();
                            TranslateListener translateListener = TranslateCapsuleCreator.f10976d;
                            if (translateListener != null) {
                                translateListener.mo5706a();
                            }
                            WeakReference weakReference = TranslateCapsuleCreator.f10975c;
                            if (weakReference != null && (translateCapsule = (TranslateCapsule) weakReference.get()) != null && (translateCapsule$toggleCapsuleListener$1 = translateCapsule.f12075o) != null) {
                                TranslateCapsule translateCapsule2 = translateCapsule$toggleCapsuleListener$1.f12076a;
                                translateCapsule2.f12073m.m6514d("Off", new Object[0]);
                                translateCapsule2.f12072l.invoke();
                            }
                            translateLayoutManager.f12269b.invoke();
                            break;
                        case 1:
                            TranslateLayoutManager translateLayoutManager2 = this.f12326b;
                            translateLayoutManager2.f12283p.m5702c();
                            translateLayoutManager2.m6054f(TranslateLayoutManager.DialogState.SOURCE_DIALOG);
                            break;
                        default:
                            TranslateLayoutManager translateLayoutManager3 = this.f12326b;
                            translateLayoutManager3.f12284q.m5702c();
                            translateLayoutManager3.m6054f(TranslateLayoutManager.DialogState.TARGET_DIALOG);
                            break;
                    }
                }
            });
        }
        View viewFindViewById6 = linearLayout4.findViewById(R.id.ai_select_translate_lang_change_source_text);
        AbstractC6405j.m14277e(viewFindViewById6, "findViewById(...)");
        this.f12280m = (AppCompatTextView) viewFindViewById6;
        View viewFindViewById7 = frameLayout.findViewById(R.id.ai_select_translate_lang_change_target_layout);
        AbstractC6405j.m14277e(viewFindViewById7, "findViewById(...)");
        LinearLayout linearLayout5 = (LinearLayout) viewFindViewById7;
        this.f12276i = linearLayout5;
        if (!z9) {
            FocusStrokeUtil.m6087a(linearLayout5, false);
            final int i13 = 2;
            linearLayout5.setOnClickListener(new View.OnClickListener(this) { // from class: com.samsung.android.app.smartcapture.aiassist.translate.a

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ TranslateLayoutManager f12326b;

                {
                    this.f12326b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) throws PendingIntent.CanceledException {
                    TranslateCapsule translateCapsule;
                    TranslateCapsule$toggleCapsuleListener$1 translateCapsule$toggleCapsuleListener$1;
                    switch (i13) {
                        case 0:
                            TranslateLayoutManager.DialogState dialogState2 = TranslateLayoutManager.DialogState.NO_DIALOG;
                            TranslateLayoutManager translateLayoutManager = this.f12326b;
                            translateLayoutManager.m6054f(dialogState2);
                            TranslateCapsuleCreator.f10973a.getClass();
                            TranslateListener translateListener = TranslateCapsuleCreator.f10976d;
                            if (translateListener != null) {
                                translateListener.mo5706a();
                            }
                            WeakReference weakReference = TranslateCapsuleCreator.f10975c;
                            if (weakReference != null && (translateCapsule = (TranslateCapsule) weakReference.get()) != null && (translateCapsule$toggleCapsuleListener$1 = translateCapsule.f12075o) != null) {
                                TranslateCapsule translateCapsule2 = translateCapsule$toggleCapsuleListener$1.f12076a;
                                translateCapsule2.f12073m.m6514d("Off", new Object[0]);
                                translateCapsule2.f12072l.invoke();
                            }
                            translateLayoutManager.f12269b.invoke();
                            break;
                        case 1:
                            TranslateLayoutManager translateLayoutManager2 = this.f12326b;
                            translateLayoutManager2.f12283p.m5702c();
                            translateLayoutManager2.m6054f(TranslateLayoutManager.DialogState.SOURCE_DIALOG);
                            break;
                        default:
                            TranslateLayoutManager translateLayoutManager3 = this.f12326b;
                            translateLayoutManager3.f12284q.m5702c();
                            translateLayoutManager3.m6054f(TranslateLayoutManager.DialogState.TARGET_DIALOG);
                            break;
                    }
                }
            });
        }
        View viewFindViewById8 = linearLayout5.findViewById(R.id.ai_select_translate_lang_change_target_text);
        AbstractC6405j.m14277e(viewFindViewById8, "findViewById(...)");
        this.f12281n = (AppCompatTextView) viewFindViewById8;
        if (z9) {
            frameLayout.findViewById(R.id.ai_select_translate_lang_change_source_more_button).setVisibility(8);
            frameLayout.findViewById(R.id.ai_select_translate_lang_change_target_more_button).setVisibility(8);
        }
        View viewFindViewById9 = linearLayout.findViewById(R.id.ai_select_translate_lang_select_dialog_container);
        AbstractC6405j.m14277e(viewFindViewById9, "findViewById(...)");
        FrameLayout frameLayout2 = (FrameLayout) viewFindViewById9;
        this.f12277j = frameLayout2;
        View viewFindViewById10 = frameLayout2.findViewById(R.id.source_language_dialog);
        AbstractC6405j.m14277e(viewFindViewById10, "findViewById(...)");
        FrameLayout frameLayout3 = (FrameLayout) viewFindViewById10;
        this.f12278k = frameLayout3;
        frameLayout3.setOnClickListener(new ViewOnClickListenerC3995a());
        View viewFindViewById11 = frameLayout2.findViewById(R.id.target_language_dialog);
        AbstractC6405j.m14277e(viewFindViewById11, "findViewById(...)");
        FrameLayout frameLayout4 = (FrameLayout) viewFindViewById11;
        this.f12279l = frameLayout4;
        frameLayout4.setOnClickListener(new ViewOnClickListenerC3995a());
        View viewFindViewById12 = linearLayout.findViewById(R.id.ai_select_translate_lang_change_source_animation_view);
        AbstractC6405j.m14277e(viewFindViewById12, "findViewById(...)");
        LottieAnimationView lottieAnimationView = (LottieAnimationView) viewFindViewById12;
        this.f12282o = lottieAnimationView;
        if (DeviceUtils.m6321j0(context)) {
            lottieAnimationView.setAnimation(R.raw.translation_auto_detecting_dark);
        } else {
            lottieAnimationView.setAnimation(R.raw.translation_auto_detecting_light);
        }
        if (z9) {
            lottieAnimationView.setVisibility(8);
        }
        final int i14 = 0;
        this.f12283p = new LanguageSelectDialogManager(context, frameLayout3, imageOverlayHelperWrapper, true, translateRecentlyUsedLanguageManager, linearLayout4.getId(), new Function1(this) { // from class: com.samsung.android.app.smartcapture.aiassist.translate.b

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ TranslateLayoutManager f12328b;

            {
                this.f12328b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                String langCode = (String) obj;
                switch (i14) {
                    case 0:
                        AbstractC6405j.m14278f(langCode, "langCode");
                        TranslateLayoutManager.DialogState dialogState2 = TranslateLayoutManager.DialogState.NO_DIALOG;
                        TranslateLayoutManager translateLayoutManager = this.f12328b;
                        translateLayoutManager.m6054f(dialogState2);
                        if (langCode.equals(translateLayoutManager.f12291x)) {
                            translateLayoutManager.m6053e();
                        } else {
                            translateLayoutManager.f12288u = translateLayoutManager.f12290w;
                            translateLayoutManager.f12290w = langCode;
                            translateLayoutManager.m6055g(true, true);
                        }
                        break;
                    default:
                        AbstractC6405j.m14278f(langCode, "langCode");
                        TranslateLayoutManager.DialogState dialogState3 = TranslateLayoutManager.DialogState.NO_DIALOG;
                        TranslateLayoutManager translateLayoutManager2 = this.f12328b;
                        translateLayoutManager2.m6054f(dialogState3);
                        if (langCode.equals(translateLayoutManager2.f12290w)) {
                            translateLayoutManager2.m6053e();
                        } else {
                            translateLayoutManager2.f12289v = translateLayoutManager2.f12291x;
                            translateLayoutManager2.f12291x = langCode;
                            translateLayoutManager2.m6056h(true, true);
                        }
                        break;
                }
                return Unit.f28134a;
            }
        });
        final int i15 = 1;
        this.f12284q = new LanguageSelectDialogManager(context, frameLayout4, imageOverlayHelperWrapper, false, translateRecentlyUsedLanguageManager, linearLayout5.getId(), new Function1(this) { // from class: com.samsung.android.app.smartcapture.aiassist.translate.b

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ TranslateLayoutManager f12328b;

            {
                this.f12328b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                String langCode = (String) obj;
                switch (i15) {
                    case 0:
                        AbstractC6405j.m14278f(langCode, "langCode");
                        TranslateLayoutManager.DialogState dialogState2 = TranslateLayoutManager.DialogState.NO_DIALOG;
                        TranslateLayoutManager translateLayoutManager = this.f12328b;
                        translateLayoutManager.m6054f(dialogState2);
                        if (langCode.equals(translateLayoutManager.f12291x)) {
                            translateLayoutManager.m6053e();
                        } else {
                            translateLayoutManager.f12288u = translateLayoutManager.f12290w;
                            translateLayoutManager.f12290w = langCode;
                            translateLayoutManager.m6055g(true, true);
                        }
                        break;
                    default:
                        AbstractC6405j.m14278f(langCode, "langCode");
                        TranslateLayoutManager.DialogState dialogState3 = TranslateLayoutManager.DialogState.NO_DIALOG;
                        TranslateLayoutManager translateLayoutManager2 = this.f12328b;
                        translateLayoutManager2.m6054f(dialogState3);
                        if (langCode.equals(translateLayoutManager2.f12290w)) {
                            translateLayoutManager2.m6053e();
                        } else {
                            translateLayoutManager2.f12289v = translateLayoutManager2.f12291x;
                            translateLayoutManager2.f12291x = langCode;
                            translateLayoutManager2.m6056h(true, true);
                        }
                        break;
                }
                return Unit.f28134a;
            }
        });
        ViewHelper.m6754a(linearLayout3);
        ViewHelper.m6754a(linearLayout2);
        if (!z9) {
            ViewHelper.m6754a(linearLayout4);
            ViewHelper.m6754a(linearLayout5);
        }
        m6054f(dialogState);
    }

    /* JADX INFO: renamed from: b */
    public final void m6050b() {
        String str = this.f12288u;
        String str2 = this.f12290w;
        String str3 = this.f12289v;
        String str4 = this.f12291x;
        this.f12270c.mo6511c(AbstractC6317a.m14170n(AbstractC8471a.m17555p("runTranslate: source = ", str, " > ", str2, ", target = "), str3, " > ", str4), new Object[0]);
        if (AbstractC6405j.m14274b(this.f12288u, this.f12290w) && AbstractC6405j.m14274b(this.f12289v, this.f12291x)) {
            return;
        }
        TranslateCapsuleCreator.f10973a.getClass();
        TranslateListener translateListener = TranslateCapsuleCreator.f10976d;
        if (translateListener != null) {
            translateListener.mo5707b(System.currentTimeMillis());
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:19:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:27:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:30:0x0103  */
    /* JADX WARN: Code duplicated, block: B:32:0x0109 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x010b  */
    /* JADX WARN: Code duplicated, block: B:34:0x0110 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0112  */
    /* JADX WARN: Code duplicated, block: B:36:0x0118  */
    /* JADX WARN: Code duplicated, block: B:39:0x012c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x012e  */
    /* JADX WARN: Code duplicated, block: B:42:0x016a  */
    /* JADX WARN: Code duplicated, block: B:44:0x0171  */
    /* JADX INFO: renamed from: c */
    public final void m6051c(int i11, TranslateLayoutInfo translateLayoutInfo) {
        int iMax;
        int i12;
        int i13;
        int i14;
        FrameLayout frameLayout;
        int i15;
        int iM6748a;
        int i16;
        int iM6735a;
        int i17;
        int dimensionPixelSize;
        int i18;
        FrameLayout frameLayout2;
        FrameLayout frameLayout3;
        int i19 = translateLayoutInfo.f12264f;
        int i21 = translateLayoutInfo.f12263e;
        int i22 = translateLayoutInfo.f12262d;
        int i23 = translateLayoutInfo.f12267i;
        RectF rectF = translateLayoutInfo.f12260b;
        Context context = this.f12272e;
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.ai_select_translate_lang_change_layout_container_margin);
        ScreenBoundaryInfo screenBoundaryInfo = translateLayoutInfo.f12261c;
        int i24 = screenBoundaryInfo.m5977g().x - (dimensionPixelSize2 * 2);
        int dimensionPixelSize3 = context.getResources().getDimensionPixelSize(R.dimen.ai_select_translate_lang_change_layout_container_width);
        if (dimensionPixelSize3 <= i24) {
            dimensionPixelSize2 = AbstractLayoutManager.m5772a(dimensionPixelSize3, rectF, context, context.getResources().getDimensionPixelSize(R.dimen.ai_select_toolbar_capsule_start_end_margin));
            i24 = dimensionPixelSize3;
        }
        int dimensionPixelSize4 = (context.getResources().getDimensionPixelSize(R.dimen.ai_select_translate_lang_change_layout_container_height) - context.getResources().getDimensionPixelSize(R.dimen.ai_select_translate_lang_change_layout_height)) / 2;
        if (i11 != 0) {
            if (i11 == 1) {
                iMax = ((int) rectF.bottom) + i23;
                i14 = (i22 - i21) / 2;
            } else if (i11 != 2) {
                float f11 = rectF.top + translateLayoutInfo.f12266h;
                float f12 = screenBoundaryInfo.m5972b().top;
                CapsuleLayoutManager.f11063n.getClass();
                iMax = (int) Math.max(f11, f12 + CapsuleLayoutManager.f11064o);
                i14 = (i22 - i21) / 2;
            } else {
                iMax = (((int) rectF.top) - i23) - translateLayoutInfo.f12265g;
                i12 = i19 + i21;
                i13 = (i22 - i21) / 2;
            }
            int i25 = iMax - i14;
            FrameLayout frameLayout4 = this.f12274g;
            ViewGroup.LayoutParams layoutParams = frameLayout4.getLayoutParams();
            AbstractC6405j.m14276d(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.width = i24;
            layoutParams2.setMarginStart(dimensionPixelSize2);
            layoutParams2.topMargin = i25;
            frameLayout4.setLayoutParams(layoutParams2);
            frameLayout = this.f12277j;
            ViewGroup.LayoutParams layoutParams3 = frameLayout.getLayoutParams();
            AbstractC6405j.m14276d(layoutParams3, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams3;
            layoutParams4.width = i24;
            frameLayout.setLayoutParams(layoutParams4);
            i15 = i25 + dimensionPixelSize4;
            int iM14160d = AbstractC6317a.m14160d(context, R.dimen.ai_select_translate_lang_change_layout_height, i15);
            if (StatusBarUtils.m6749b()) {
                iM6748a = StatusBarUtils.m6748a(context);
            } else {
                iM6748a = 0;
            }
            i16 = iM14160d - iM6748a;
            Point pointM6332p = DeviceUtils.m6332p(context, context.getDisplay());
            if (NavigationBarUtils.m6737c(context) || NavigationBarUtils.m6739e(context) || NavigationBarUtils.m6736b(context) != 0) {
                iM6735a = 0;
            } else {
                iM6735a = NavigationBarUtils.m6735a(context);
            }
            i17 = (pointM6332p.y - iM6735a) - i15;
            dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.ai_select_translate_lang_select_dialog_max_height);
            if (i17 >= dimensionPixelSize) {
                if (i16 >= dimensionPixelSize) {
                    this.f12287t = DialogGrowingDirection.UPWARD;
                } else if (i17 > i16) {
                    this.f12287t = DialogGrowingDirection.DOWNWARD;
                    i16 = i17;
                } else {
                    this.f12287t = DialogGrowingDirection.UPWARD;
                }
                i18 = WhenMappings.f12292a[this.f12287t.ordinal()];
                frameLayout2 = this.f12279l;
                frameLayout3 = this.f12278k;
                if (i18 != 1) {
                    ViewGroup.LayoutParams layoutParams5 = frameLayout.getLayoutParams();
                    AbstractC6405j.m14276d(layoutParams5, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                    FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) layoutParams5;
                    layoutParams6.setMarginStart(dimensionPixelSize2);
                    layoutParams6.topMargin = 0;
                    layoutParams6.bottomMargin = dimensionPixelSize4;
                    layoutParams6.height = i16;
                    layoutParams6.gravity = 80;
                    frameLayout.setLayoutParams(layoutParams6);
                    ViewGroup.LayoutParams layoutParams7 = frameLayout3.getLayoutParams();
                    AbstractC6405j.m14276d(layoutParams7, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                    FrameLayout.LayoutParams layoutParams8 = (FrameLayout.LayoutParams) layoutParams7;
                    layoutParams8.gravity = 8388691;
                    frameLayout3.setLayoutParams(layoutParams8);
                    ViewGroup.LayoutParams layoutParams9 = frameLayout2.getLayoutParams();
                    AbstractC6405j.m14276d(layoutParams9, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                    FrameLayout.LayoutParams layoutParams10 = (FrameLayout.LayoutParams) layoutParams9;
                    layoutParams10.gravity = 8388693;
                    frameLayout2.setLayoutParams(layoutParams10);
                    return;
                }
                if (i18 == 2) {
                    throw new C0436e0(7);
                }
                ViewGroup.LayoutParams layoutParams11 = frameLayout.getLayoutParams();
                AbstractC6405j.m14276d(layoutParams11, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                FrameLayout.LayoutParams layoutParams12 = (FrameLayout.LayoutParams) layoutParams11;
                layoutParams12.setMarginStart(dimensionPixelSize2);
                layoutParams12.topMargin = i15;
                layoutParams12.bottomMargin = 0;
                layoutParams12.height = i16;
                layoutParams12.gravity = 48;
                frameLayout.setLayoutParams(layoutParams12);
                ViewGroup.LayoutParams layoutParams13 = frameLayout3.getLayoutParams();
                AbstractC6405j.m14276d(layoutParams13, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                FrameLayout.LayoutParams layoutParams14 = (FrameLayout.LayoutParams) layoutParams13;
                layoutParams14.gravity = 8388659;
                frameLayout3.setLayoutParams(layoutParams14);
                ViewGroup.LayoutParams layoutParams15 = frameLayout2.getLayoutParams();
                AbstractC6405j.m14276d(layoutParams15, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                FrameLayout.LayoutParams layoutParams16 = (FrameLayout.LayoutParams) layoutParams15;
                layoutParams16.gravity = 8388661;
                frameLayout2.setLayoutParams(layoutParams16);
            }
            this.f12287t = DialogGrowingDirection.DOWNWARD;
            i16 = dimensionPixelSize;
            i18 = WhenMappings.f12292a[this.f12287t.ordinal()];
            frameLayout2 = this.f12279l;
            frameLayout3 = this.f12278k;
            if (i18 != 1) {
                ViewGroup.LayoutParams layoutParams17 = frameLayout.getLayoutParams();
                AbstractC6405j.m14276d(layoutParams17, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                FrameLayout.LayoutParams layoutParams18 = (FrameLayout.LayoutParams) layoutParams17;
                layoutParams18.setMarginStart(dimensionPixelSize2);
                layoutParams18.topMargin = 0;
                layoutParams18.bottomMargin = dimensionPixelSize4;
                layoutParams18.height = i16;
                layoutParams18.gravity = 80;
                frameLayout.setLayoutParams(layoutParams18);
                ViewGroup.LayoutParams layoutParams19 = frameLayout3.getLayoutParams();
                AbstractC6405j.m14276d(layoutParams19, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                FrameLayout.LayoutParams layoutParams20 = (FrameLayout.LayoutParams) layoutParams19;
                layoutParams20.gravity = 8388691;
                frameLayout3.setLayoutParams(layoutParams20);
                ViewGroup.LayoutParams layoutParams21 = frameLayout2.getLayoutParams();
                AbstractC6405j.m14276d(layoutParams21, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                FrameLayout.LayoutParams layoutParams110 = (FrameLayout.LayoutParams) layoutParams21;
                layoutParams110.gravity = 8388693;
                frameLayout2.setLayoutParams(layoutParams110);
                return;
            }
            if (i18 == 2) {
                throw new C0436e0(7);
            }
            ViewGroup.LayoutParams layoutParams111 = frameLayout.getLayoutParams();
            AbstractC6405j.m14276d(layoutParams111, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams112 = (FrameLayout.LayoutParams) layoutParams111;
            layoutParams112.setMarginStart(dimensionPixelSize2);
            layoutParams112.topMargin = i15;
            layoutParams112.bottomMargin = 0;
            layoutParams112.height = i16;
            layoutParams112.gravity = 48;
            frameLayout.setLayoutParams(layoutParams112);
            ViewGroup.LayoutParams layoutParams113 = frameLayout3.getLayoutParams();
            AbstractC6405j.m14276d(layoutParams113, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams114 = (FrameLayout.LayoutParams) layoutParams113;
            layoutParams114.gravity = 8388659;
            frameLayout3.setLayoutParams(layoutParams114);
            ViewGroup.LayoutParams layoutParams115 = frameLayout2.getLayoutParams();
            AbstractC6405j.m14276d(layoutParams115, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams116 = (FrameLayout.LayoutParams) layoutParams115;
            layoutParams116.gravity = 8388661;
            frameLayout2.setLayoutParams(layoutParams116);
        }
        iMax = (int) rectF.top;
        i12 = i19 + i21;
        i13 = (i22 - i21) / 2;
        i14 = i13 + i12;
        int i26 = iMax - i14;
        FrameLayout frameLayout5 = this.f12274g;
        ViewGroup.LayoutParams layoutParams22 = frameLayout5.getLayoutParams();
        AbstractC6405j.m14276d(layoutParams22, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams23 = (FrameLayout.LayoutParams) layoutParams22;
        layoutParams23.width = i24;
        layoutParams23.setMarginStart(dimensionPixelSize2);
        layoutParams23.topMargin = i26;
        frameLayout5.setLayoutParams(layoutParams23);
        frameLayout = this.f12277j;
        ViewGroup.LayoutParams layoutParams24 = frameLayout.getLayoutParams();
        AbstractC6405j.m14276d(layoutParams24, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams25 = (FrameLayout.LayoutParams) layoutParams24;
        layoutParams25.width = i24;
        frameLayout.setLayoutParams(layoutParams25);
        i15 = i26 + dimensionPixelSize4;
        int iM14160d2 = AbstractC6317a.m14160d(context, R.dimen.ai_select_translate_lang_change_layout_height, i15);
        if (StatusBarUtils.m6749b()) {
            iM6748a = StatusBarUtils.m6748a(context);
        } else {
            iM6748a = 0;
        }
        i16 = iM14160d2 - iM6748a;
        Point pointM6332p2 = DeviceUtils.m6332p(context, context.getDisplay());
        if (NavigationBarUtils.m6737c(context)) {
            iM6735a = 0;
        } else {
            iM6735a = 0;
        }
        i17 = (pointM6332p2.y - iM6735a) - i15;
        dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.ai_select_translate_lang_select_dialog_max_height);
        if (i17 >= dimensionPixelSize) {
            if (i16 >= dimensionPixelSize) {
                this.f12287t = DialogGrowingDirection.UPWARD;
            } else if (i17 > i16) {
                this.f12287t = DialogGrowingDirection.DOWNWARD;
                i16 = i17;
            } else {
                this.f12287t = DialogGrowingDirection.UPWARD;
            }
            i18 = WhenMappings.f12292a[this.f12287t.ordinal()];
            frameLayout2 = this.f12279l;
            frameLayout3 = this.f12278k;
            if (i18 != 1) {
                ViewGroup.LayoutParams layoutParams117 = frameLayout.getLayoutParams();
                AbstractC6405j.m14276d(layoutParams117, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                FrameLayout.LayoutParams layoutParams118 = (FrameLayout.LayoutParams) layoutParams117;
                layoutParams118.setMarginStart(dimensionPixelSize2);
                layoutParams118.topMargin = 0;
                layoutParams118.bottomMargin = dimensionPixelSize4;
                layoutParams118.height = i16;
                layoutParams118.gravity = 80;
                frameLayout.setLayoutParams(layoutParams118);
                ViewGroup.LayoutParams layoutParams119 = frameLayout3.getLayoutParams();
                AbstractC6405j.m14276d(layoutParams119, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                FrameLayout.LayoutParams layoutParams26 = (FrameLayout.LayoutParams) layoutParams119;
                layoutParams26.gravity = 8388691;
                frameLayout3.setLayoutParams(layoutParams26);
                ViewGroup.LayoutParams layoutParams27 = frameLayout2.getLayoutParams();
                AbstractC6405j.m14276d(layoutParams27, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                FrameLayout.LayoutParams layoutParams1110 = (FrameLayout.LayoutParams) layoutParams27;
                layoutParams1110.gravity = 8388693;
                frameLayout2.setLayoutParams(layoutParams1110);
                return;
            }
            if (i18 == 2) {
                throw new C0436e0(7);
            }
            ViewGroup.LayoutParams layoutParams1111 = frameLayout.getLayoutParams();
            AbstractC6405j.m14276d(layoutParams1111, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams1112 = (FrameLayout.LayoutParams) layoutParams1111;
            layoutParams1112.setMarginStart(dimensionPixelSize2);
            layoutParams1112.topMargin = i15;
            layoutParams1112.bottomMargin = 0;
            layoutParams1112.height = i16;
            layoutParams1112.gravity = 48;
            frameLayout.setLayoutParams(layoutParams1112);
            ViewGroup.LayoutParams layoutParams1113 = frameLayout3.getLayoutParams();
            AbstractC6405j.m14276d(layoutParams1113, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams1114 = (FrameLayout.LayoutParams) layoutParams1113;
            layoutParams1114.gravity = 8388659;
            frameLayout3.setLayoutParams(layoutParams1114);
            ViewGroup.LayoutParams layoutParams1115 = frameLayout2.getLayoutParams();
            AbstractC6405j.m14276d(layoutParams1115, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams1116 = (FrameLayout.LayoutParams) layoutParams1115;
            layoutParams1116.gravity = 8388661;
            frameLayout2.setLayoutParams(layoutParams1116);
        }
        this.f12287t = DialogGrowingDirection.DOWNWARD;
        i16 = dimensionPixelSize;
        i18 = WhenMappings.f12292a[this.f12287t.ordinal()];
        frameLayout2 = this.f12279l;
        frameLayout3 = this.f12278k;
        if (i18 != 1) {
            ViewGroup.LayoutParams layoutParams1117 = frameLayout.getLayoutParams();
            AbstractC6405j.m14276d(layoutParams1117, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams1118 = (FrameLayout.LayoutParams) layoutParams1117;
            layoutParams1118.setMarginStart(dimensionPixelSize2);
            layoutParams1118.topMargin = 0;
            layoutParams1118.bottomMargin = dimensionPixelSize4;
            layoutParams1118.height = i16;
            layoutParams1118.gravity = 80;
            frameLayout.setLayoutParams(layoutParams1118);
            ViewGroup.LayoutParams layoutParams1119 = frameLayout3.getLayoutParams();
            AbstractC6405j.m14276d(layoutParams1119, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams28 = (FrameLayout.LayoutParams) layoutParams1119;
            layoutParams28.gravity = 8388691;
            frameLayout3.setLayoutParams(layoutParams28);
            ViewGroup.LayoutParams layoutParams29 = frameLayout2.getLayoutParams();
            AbstractC6405j.m14276d(layoutParams29, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams11110 = (FrameLayout.LayoutParams) layoutParams29;
            layoutParams11110.gravity = 8388693;
            frameLayout2.setLayoutParams(layoutParams11110);
            return;
        }
        if (i18 == 2) {
            throw new C0436e0(7);
        }
        ViewGroup.LayoutParams layoutParams11111 = frameLayout.getLayoutParams();
        AbstractC6405j.m14276d(layoutParams11111, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams11112 = (FrameLayout.LayoutParams) layoutParams11111;
        layoutParams11112.setMarginStart(dimensionPixelSize2);
        layoutParams11112.topMargin = i15;
        layoutParams11112.bottomMargin = 0;
        layoutParams11112.height = i16;
        layoutParams11112.gravity = 48;
        frameLayout.setLayoutParams(layoutParams11112);
        ViewGroup.LayoutParams layoutParams11113 = frameLayout3.getLayoutParams();
        AbstractC6405j.m14276d(layoutParams11113, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams11114 = (FrameLayout.LayoutParams) layoutParams11113;
        layoutParams11114.gravity = 8388659;
        frameLayout3.setLayoutParams(layoutParams11114);
        ViewGroup.LayoutParams layoutParams11115 = frameLayout2.getLayoutParams();
        AbstractC6405j.m14276d(layoutParams11115, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams11116 = (FrameLayout.LayoutParams) layoutParams11115;
        layoutParams11116.gravity = 8388661;
        frameLayout2.setLayoutParams(layoutParams11116);
    }

    /* JADX INFO: renamed from: d */
    public final void m6052d(boolean z9) {
        String strM6705b;
        String strM6705b2;
        List<String> detectedLanguageList;
        List<String> detectedLanguageList2;
        LinearLayout linearLayout = this.f12273f;
        boolean z11 = (linearLayout.getVisibility() == 0) ^ z9;
        LottieAnimationView lottieAnimationView = this.f12282o;
        if (z11) {
            this.f12270c.mo6511c("resetView", new Object[0]);
            m6054f(DialogState.NO_DIALOG);
            Rune.f13043a.getClass();
            boolean z12 = Rune.f13005H;
            String str = "Auto";
            ImageOverlayHelperWrapper imageOverlayHelperWrapper = this.f12271d;
            if (z12) {
                Pair pairM6704a = LanguageUtil.m6704a(LanguageUtil.f13438a);
                String str2 = (String) pairM6704a.f28131a;
                String str3 = (String) pairM6704a.f28132b;
                this.f12288u = this.f12290w;
                this.f12290w = str2;
                this.f12289v = this.f12291x;
                this.f12291x = str3;
            } else {
                this.f12288u = this.f12290w;
                this.f12290w = "Auto";
                String strM6703a = imageOverlayHelperWrapper.m6703a();
                if (strM6703a == null) {
                    strM6703a = "en";
                }
                this.f12289v = this.f12291x;
                this.f12291x = strM6703a;
            }
            String str4 = this.f12290w;
            this.f12288u = str4;
            this.f12289v = this.f12291x;
            imageOverlayHelperWrapper.f13436a.ifPresent(new C2962a(7, new C1700b(str4, 16)));
            imageOverlayHelperWrapper.f13436a.ifPresent(new C2962a(6, new C1700b(this.f12291x, 15)));
            String str5 = this.f12290w;
            LanguageSelectDialogManager languageSelectDialogManager = this.f12283p;
            languageSelectDialogManager.getClass();
            AbstractC6405j.m14278f(str5, "<set-?>");
            languageSelectDialogManager.f10839h = str5;
            String str6 = this.f12291x;
            LanguageSelectDialogManager languageSelectDialogManager2 = this.f12284q;
            languageSelectDialogManager2.getClass();
            AbstractC6405j.m14278f(str6, "<set-?>");
            languageSelectDialogManager2.f10839h = str6;
            String langCode = this.f12290w;
            Context context = this.f12268a;
            AbstractC6405j.m14278f(context, "context");
            AbstractC6405j.m14278f(langCode, "langCode");
            LanguageUtil languageUtil = LanguageUtil.f13438a;
            languageUtil.getClass();
            boolean zM6706c = LanguageUtil.m6706c(langCode);
            List<String> list = C7339v.f30921a;
            if (zM6706c) {
                ImageOverlayHelper imageOverlayHelper = (ImageOverlayHelper) AbstractC10315y5.m19571a(imageOverlayHelperWrapper.f13436a);
                if (imageOverlayHelper == null || (detectedLanguageList2 = imageOverlayHelper.getDetectedLanguageList()) == null) {
                    detectedLanguageList2 = list;
                }
                strM6705b = LanguageUtil.m6705b(context, (detectedLanguageList2.isEmpty() || detectedLanguageList2.size() >= 2) ? "Auto" : (String) AbstractC7332o.m15720H(detectedLanguageList2));
            } else {
                strM6705b = LanguageUtil.m6705b(context, langCode);
            }
            this.f12280m.setText(strM6705b);
            this.f12275h.setContentDescription(AbstractC10177l0.m19442h(context.getResources().getString(R.string.lang_select_source_language), ": ", strM6705b));
            String langCode2 = this.f12291x;
            AbstractC6405j.m14278f(langCode2, "langCode");
            languageUtil.getClass();
            if (LanguageUtil.m6706c(langCode2)) {
                ImageOverlayHelper imageOverlayHelper2 = (ImageOverlayHelper) AbstractC10315y5.m19571a(imageOverlayHelperWrapper.f13436a);
                if (imageOverlayHelper2 != null && (detectedLanguageList = imageOverlayHelper2.getDetectedLanguageList()) != null) {
                    list = detectedLanguageList;
                }
                if (!list.isEmpty() && list.size() < 2) {
                    str = (String) AbstractC7332o.m15720H(list);
                }
                strM6705b2 = LanguageUtil.m6705b(context, str);
            } else {
                strM6705b2 = LanguageUtil.m6705b(context, langCode2);
            }
            this.f12281n.setText(strM6705b2);
            this.f12276i.setContentDescription(AbstractC10177l0.m19442h(context.getResources().getString(R.string.lang_select_target_language), ": ", strM6705b2));
            if (lottieAnimationView.f6763e.m20048i()) {
                lottieAnimationView.m3555a();
            }
        }
        if (linearLayout.getVisibility() != 0 && z9) {
            Rune.f13043a.getClass();
            if (!Rune.f13005H) {
                lottieAnimationView.m3558d();
            }
        }
        linearLayout.setVisibility(z9 ? 0 : 8);
    }

    /* JADX INFO: renamed from: e */
    public final void m6053e() {
        List<String> detectedLanguageList;
        this.f12270c.mo6511c("swapSourceAndTargetLanguage", new Object[0]);
        String str = this.f12290w;
        String str2 = this.f12291x;
        this.f12288u = str;
        this.f12290w = str2;
        LanguageSelectDialogManager languageSelectDialogManager = this.f12283p;
        languageSelectDialogManager.getClass();
        AbstractC6405j.m14278f(str2, "<set-?>");
        languageSelectDialogManager.f10839h = str2;
        LanguageUtil.f13438a.getClass();
        if (LanguageUtil.m6706c(str)) {
            ImageOverlayHelper imageOverlayHelper = (ImageOverlayHelper) AbstractC10315y5.m19571a(this.f12271d.f13436a);
            if (imageOverlayHelper == null || (detectedLanguageList = imageOverlayHelper.getDetectedLanguageList()) == null) {
                detectedLanguageList = C7339v.f30921a;
            }
            str = (String) AbstractC7332o.m15722J(detectedLanguageList);
            if (str == null) {
                str = "en";
            }
        }
        this.f12289v = this.f12291x;
        this.f12291x = str;
        LanguageSelectDialogManager languageSelectDialogManager2 = this.f12284q;
        languageSelectDialogManager2.getClass();
        languageSelectDialogManager2.f10839h = str;
        m6055g(false, false);
        m6056h(false, false);
        String currentSourceLang = this.f12290w;
        String currentTargetLang = this.f12291x;
        TranslateRecentlyUsedLanguageManager translateRecentlyUsedLanguageManager = this.f12285r;
        ArrayList arrayList = translateRecentlyUsedLanguageManager.f10858c;
        ArrayList arrayList2 = translateRecentlyUsedLanguageManager.f10857b;
        AbstractC6405j.m14278f(currentSourceLang, "currentSourceLang");
        AbstractC6405j.m14278f(currentTargetLang, "currentTargetLang");
        translateRecentlyUsedLanguageManager.f10856a.m6514d(AbstractC0073a.m162n("Update source language: ", currentSourceLang, ", target language: ", currentTargetLang), new Object[0]);
        if (!LanguageUtil.m6706c(currentSourceLang)) {
            arrayList2.remove(currentSourceLang);
            arrayList2.add(0, currentSourceLang);
        }
        arrayList.remove(currentTargetLang);
        arrayList.add(0, currentTargetLang);
        SharedPreferences.Editor editorEdit = translateRecentlyUsedLanguageManager.f10859d.edit();
        editorEdit.putString("RECENTLY_USED_SOURCE_LANGUAGES", AbstractC7332o.m15727O(arrayList2, ";", null, null, null, 62));
        editorEdit.putString("RECENTLY_USED_TARGET_LANGUAGES", AbstractC7332o.m15727O(arrayList, ";", null, null, null, 62));
        editorEdit.apply();
        m6050b();
        m6054f(DialogState.NO_DIALOG);
    }

    /* JADX INFO: renamed from: f */
    public final void m6054f(DialogState dialogState) {
        this.f12270c.mo6511c("updateDialogState " + dialogState, new Object[0]);
        if (this.f12286s == dialogState) {
            return;
        }
        this.f12286s = dialogState;
        int i11 = WhenMappings.f12293b[dialogState.ordinal()];
        FrameLayout frameLayout = this.f12279l;
        FrameLayout frameLayout2 = this.f12278k;
        if (i11 == 1) {
            frameLayout2.setVisibility(0);
            frameLayout.setVisibility(8);
        } else if (i11 == 2) {
            frameLayout2.setVisibility(8);
            frameLayout.setVisibility(0);
        } else {
            if (i11 != 3) {
                throw new C0436e0(7);
            }
            frameLayout2.setVisibility(8);
            frameLayout.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m6055g(boolean z9, boolean z11) {
        this.f12270c.mo6511c(AbstractC2834b.m8492i("updateSourceLanguage ", this.f12290w), new Object[0]);
        LottieAnimationView lottieAnimationView = this.f12282o;
        if (lottieAnimationView.f6763e.m20048i()) {
            lottieAnimationView.m3555a();
        }
        String str = this.f12290w;
        this.f12271d.f13436a.ifPresent(new C2962a(7, new C1700b(str, 16)));
        LanguageUtil languageUtil = LanguageUtil.f13438a;
        String str2 = this.f12290w;
        languageUtil.getClass();
        Context context = this.f12268a;
        String strM6705b = LanguageUtil.m6705b(context, str2);
        this.f12280m.setText(strM6705b);
        this.f12275h.setContentDescription(AbstractC10177l0.m19442h(context.getResources().getString(R.string.lang_select_source_language), ": ", strM6705b));
        if (z9) {
            String currentSourceLanguage = this.f12290w;
            TranslateRecentlyUsedLanguageManager translateRecentlyUsedLanguageManager = this.f12285r;
            ArrayList arrayList = translateRecentlyUsedLanguageManager.f10857b;
            AbstractC6405j.m14278f(currentSourceLanguage, "currentSourceLanguage");
            translateRecentlyUsedLanguageManager.f10856a.m6514d("Update source language: ".concat(currentSourceLanguage), new Object[0]);
            if (!LanguageUtil.m6706c(currentSourceLanguage)) {
                arrayList.remove(currentSourceLanguage);
                arrayList.add(0, currentSourceLanguage);
            }
            SharedPreferences.Editor editorEdit = translateRecentlyUsedLanguageManager.f10859d.edit();
            editorEdit.putString("RECENTLY_USED_SOURCE_LANGUAGES", AbstractC7332o.m15727O(arrayList, ";", null, null, null, 62));
            editorEdit.apply();
        }
        if (z11) {
            m6050b();
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m6056h(boolean z9, boolean z11) {
        this.f12270c.mo6511c(AbstractC2834b.m8492i("updateTargetLanguage ", this.f12291x), new Object[0]);
        LottieAnimationView lottieAnimationView = this.f12282o;
        if (lottieAnimationView.f6763e.m20048i()) {
            lottieAnimationView.m3555a();
        }
        String str = this.f12291x;
        this.f12271d.f13436a.ifPresent(new C2962a(6, new C1700b(str, 15)));
        LanguageUtil languageUtil = LanguageUtil.f13438a;
        String str2 = this.f12291x;
        languageUtil.getClass();
        Context context = this.f12268a;
        String strM6705b = LanguageUtil.m6705b(context, str2);
        this.f12281n.setText(strM6705b);
        this.f12276i.setContentDescription(AbstractC10177l0.m19442h(context.getResources().getString(R.string.lang_select_target_language), ": ", strM6705b));
        if (z9) {
            String currentTargetLanguage = this.f12291x;
            TranslateRecentlyUsedLanguageManager translateRecentlyUsedLanguageManager = this.f12285r;
            translateRecentlyUsedLanguageManager.getClass();
            AbstractC6405j.m14278f(currentTargetLanguage, "currentTargetLanguage");
            translateRecentlyUsedLanguageManager.f10856a.m6514d("Update target language: ".concat(currentTargetLanguage), new Object[0]);
            ArrayList arrayList = translateRecentlyUsedLanguageManager.f10858c;
            arrayList.remove(currentTargetLanguage);
            arrayList.add(0, currentTargetLanguage);
            SharedPreferences.Editor editorEdit = translateRecentlyUsedLanguageManager.f10859d.edit();
            editorEdit.putString("RECENTLY_USED_TARGET_LANGUAGES", AbstractC7332o.m15727O(arrayList, ";", null, null, null, 62));
            editorEdit.apply();
        }
        if (z11) {
            m6050b();
        }
    }
}
