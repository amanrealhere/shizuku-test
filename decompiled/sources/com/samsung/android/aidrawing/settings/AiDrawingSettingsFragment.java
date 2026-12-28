package com.samsung.android.aidrawing.settings;

import af.C0252j;
import af.C0254l;
import af.RunnableC0253k;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.SeslSwitchBar;
import androidx.appcompat.widget.Toolbar;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.AbstractActivityC0464l0;
import androidx.preference.Preference;
import androidx.preference.PreferenceCategory;
import androidx.preference.PreferenceScreen;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.oneui.floatingactioncontainer.FloatingToolbarLayout;
import com.samsung.android.aidrawing.base.p054sa.AiDrawingSamsungAnalyticsUtils;
import com.samsung.android.aidrawing.base.p054sa.Event;
import com.samsung.android.aidrawing.base.p054sa.SaEvent;
import com.samsung.android.aidrawing.common.utils.DeviceUtils;
import com.samsung.android.aidrawing.common.utils.DisplayUtils;
import com.samsung.android.aidrawing.settings.AiDrawingSettingsFragment;
import com.samsung.android.aidrawing.settings.utils.SettingUtils;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.honeyboard.settings.common.search.HighlightablePreferenceGroupAdapter;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p083d4.AbstractC3880h0;
import p083d4.AbstractC3898n0;
import p228j.AbstractActivityC5956p;
import p303m5.AbstractC7191v;
import p303m5.C7165c0;
import p303m5.InterfaceC7184o;
import p359ow.C8055d;
import p491v.C10524f2;
import p522w9.AbstractC11094hb;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/aidrawing/settings/AiDrawingSettingsFragment;", "Lm5/v;", "Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;", "<init>", "()V", "Companion", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class AiDrawingSettingsFragment extends AbstractC7191v implements SharedPreferences.OnSharedPreferenceChangeListener {

    /* JADX INFO: renamed from: D2 */
    public static final /* synthetic */ int f9466D2 = 0;

    /* JADX INFO: renamed from: A2 */
    public int f9467A2;

    /* JADX INFO: renamed from: B2 */
    public RecyclerView f9468B2;

    /* JADX INFO: renamed from: q2 */
    public AiDrawingSettingsProvider f9470q2;

    /* JADX INFO: renamed from: r2 */
    public SeslSwitchBar f9471r2;

    /* JADX INFO: renamed from: s2 */
    public View f9472s2;

    /* JADX INFO: renamed from: t2 */
    public CollapsingToolbarLayout f9473t2;

    /* JADX INFO: renamed from: u2 */
    public AbstractActivityC5956p f9474u2;

    /* JADX INFO: renamed from: v2 */
    public AbstractC11094hb f9475v2;

    /* JADX INFO: renamed from: w2 */
    public FrameLayout f9476w2;

    /* JADX INFO: renamed from: x2 */
    public HighlightablePreferenceGroupAdapter f9477x2;

    /* JADX INFO: renamed from: z2 */
    public Preference f9479z2;

    /* JADX INFO: renamed from: y2 */
    public String f9478y2 = "";

    /* JADX INFO: renamed from: C2 */
    public final C0252j f9469C2 = new C0252j(this, 0);

    @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m14256d2 = {"Lcom/samsung/android/aidrawing/settings/AiDrawingSettingsFragment$Companion;", "", "<init>", "()V", "BOTTOM_SPACE_OF_PREFERENCE", "", "EXTRA_FRAGMENT_ARG_KEY", "ABOUT_AI_DRAWING_ACTION", "ABOUT_AI_DRAWING_CATEGORY", "ACTION_START_USEFUL_FEATURE_MAIN_ACTIVITY", "APP_NAME_CHANGE_REQUEST", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
    }

    @Override // p303m5.AbstractC7191v
    /* JADX INFO: renamed from: g */
    public final RecyclerView.Adapter mo5029g(PreferenceScreen preferenceScreen) {
        AbstractC6405j.m14278f(preferenceScreen, "preferenceScreen");
        HighlightablePreferenceGroupAdapter highlightablePreferenceGroupAdapter = new HighlightablePreferenceGroupAdapter(preferenceScreen, this.f9478y2, false);
        this.f9477x2 = highlightablePreferenceGroupAdapter;
        return highlightablePreferenceGroupAdapter;
    }

    @Override // p303m5.AbstractC7191v
    /* JADX INFO: renamed from: i */
    public final void mo5030i(String str) {
        C7165c0 c7165c0 = this.f30530b;
        if (c7165c0 == null) {
            throw new RuntimeException("This should be called after super.onCreate.");
        }
        String strM5040a = null;
        PreferenceScreen preferenceScreenM15505c = c7165c0.m15505c(requireContext(), R.xml.settings_ai_drawing, null);
        PreferenceScreen preferenceScreen = preferenceScreenM15505c;
        if (str != null) {
            Preference preferenceM1659H = preferenceScreenM15505c.m1659H(str);
            boolean z9 = preferenceM1659H instanceof PreferenceScreen;
            preferenceScreen = preferenceM1659H;
            if (!z9) {
                throw new IllegalArgumentException(AbstractC2834b.m8493j("Preference object with key ", str, " is not a PreferenceScreen"));
            }
        }
        m15515k(preferenceScreen);
        Preference preferenceM15513f = m15513f("ai_drawing_menu_about_ai_drawing");
        this.f9479z2 = preferenceM15513f;
        if (preferenceM15513f != null) {
            Context context = getContext();
            if (context != null) {
                SettingUtils.f9484a.getClass();
                strM5040a = SettingUtils.m5040a(context);
            }
            preferenceM15513f.m1639C(strM5040a);
        }
        Preference preference = this.f9479z2;
        if (preference != null) {
            final int i11 = 0;
            preference.f2570f = new InterfaceC7184o(this) { // from class: af.i

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ AiDrawingSettingsFragment f748b;

                {
                    this.f748b = this;
                }

                @Override // p303m5.InterfaceC7184o
                /* JADX INFO: renamed from: b */
                public final void mo568b(Preference preference2) {
                    int i12 = i11;
                    AiDrawingSettingsFragment aiDrawingSettingsFragment = this.f748b;
                    switch (i12) {
                        case 0:
                            int i13 = AiDrawingSettingsFragment.f9466D2;
                            AiDrawingSamsungAnalyticsUtils.f8400a.getClass();
                            Event.f8423a.getClass();
                            SaEvent saEvent = Event.f8417O;
                            AiDrawingSamsungAnalyticsUtils.m4794d(AiDrawingSamsungAnalyticsUtils.m4792b(saEvent.f8449a, saEvent.f8450b));
                            Intent intent = new Intent();
                            intent.setAction("com.samsung.android.app.START_ABOUT_CAPTURE");
                            intent.addCategory("android.intent.category.DEFAULT");
                            intent.putExtra("APP_NAME_CHANGE_REQUEST", true);
                            aiDrawingSettingsFragment.startActivity(intent);
                            break;
                        default:
                            int i14 = AiDrawingSettingsFragment.f9466D2;
                            AiDrawingSamsungAnalyticsUtils.f8400a.getClass();
                            Event.f8423a.getClass();
                            SaEvent saEvent2 = Event.f8418P;
                            AiDrawingSamsungAnalyticsUtils.m4794d(AiDrawingSamsungAnalyticsUtils.m4792b(saEvent2.f8449a, saEvent2.f8450b));
                            Bundle bundle = new Bundle();
                            bundle.putString(":settings:fragment_args_key", "intelligence_service");
                            Intent intent2 = new Intent("com.samsung.android.settings.action.INTELLIGENCE_SERVICE_GLOBAL_SETTINGS");
                            intent2.addFlags(268468224);
                            intent2.putExtra(":settings:show_fragment_args", bundle);
                            aiDrawingSettingsFragment.startActivity(intent2);
                            break;
                    }
                }
            };
        }
        Preference preferenceM15513f2 = m15513f("ai_drawing_menu_more_advanced_intelligence_features");
        if (preferenceM15513f2 != null) {
            final int i12 = 1;
            preferenceM15513f2.f2570f = new InterfaceC7184o(this) { // from class: af.i

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ AiDrawingSettingsFragment f748b;

                {
                    this.f748b = this;
                }

                @Override // p303m5.InterfaceC7184o
                /* JADX INFO: renamed from: b */
                public final void mo568b(Preference preference2) {
                    int i13 = i12;
                    AiDrawingSettingsFragment aiDrawingSettingsFragment = this.f748b;
                    switch (i13) {
                        case 0:
                            int i14 = AiDrawingSettingsFragment.f9466D2;
                            AiDrawingSamsungAnalyticsUtils.f8400a.getClass();
                            Event.f8423a.getClass();
                            SaEvent saEvent = Event.f8417O;
                            AiDrawingSamsungAnalyticsUtils.m4794d(AiDrawingSamsungAnalyticsUtils.m4792b(saEvent.f8449a, saEvent.f8450b));
                            Intent intent = new Intent();
                            intent.setAction("com.samsung.android.app.START_ABOUT_CAPTURE");
                            intent.addCategory("android.intent.category.DEFAULT");
                            intent.putExtra("APP_NAME_CHANGE_REQUEST", true);
                            aiDrawingSettingsFragment.startActivity(intent);
                            break;
                        default:
                            int i15 = AiDrawingSettingsFragment.f9466D2;
                            AiDrawingSamsungAnalyticsUtils.f8400a.getClass();
                            Event.f8423a.getClass();
                            SaEvent saEvent2 = Event.f8418P;
                            AiDrawingSamsungAnalyticsUtils.m4794d(AiDrawingSamsungAnalyticsUtils.m4792b(saEvent2.f8449a, saEvent2.f8450b));
                            Bundle bundle = new Bundle();
                            bundle.putString(":settings:fragment_args_key", "intelligence_service");
                            Intent intent2 = new Intent("com.samsung.android.settings.action.INTELLIGENCE_SERVICE_GLOBAL_SETTINGS");
                            intent2.addFlags(268468224);
                            intent2.putExtra(":settings:show_fragment_args", bundle);
                            aiDrawingSettingsFragment.startActivity(intent2);
                            break;
                    }
                }
            };
        }
    }

    /* JADX INFO: renamed from: l */
    public final AiDrawingSettingsProvider m5031l() {
        AiDrawingSettingsProvider aiDrawingSettingsProvider = this.f9470q2;
        if (aiDrawingSettingsProvider != null) {
            return aiDrawingSettingsProvider;
        }
        AbstractC6405j.m14283k("settingsProvider");
        throw null;
    }

    /* JADX INFO: renamed from: m */
    public final void m5032m() {
        View view = this.f9472s2;
        if (view != null) {
            Toolbar toolbar = (Toolbar) view.findViewById(R.id.toolbar);
            AbstractActivityC5956p abstractActivityC5956p = (AbstractActivityC5956p) getActivity();
            this.f9474u2 = abstractActivityC5956p;
            if (abstractActivityC5956p != null) {
                abstractActivityC5956p.m13645C(toolbar);
                this.f9475v2 = abstractActivityC5956p.m13647z();
            }
            if (toolbar != null) {
                int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.setting_ai_drawing_actionbar_title_left_padding);
                toolbar.m714e();
                C10524f2 c10524f2 = toolbar.f1210o2;
                c10524f2.f42056h = false;
                if (dimensionPixelSize != Integer.MIN_VALUE) {
                    c10524f2.f42053e = dimensionPixelSize;
                    c10524f2.f42049a = dimensionPixelSize;
                }
                c10524f2.f42054f = 0;
                c10524f2.f42050b = 0;
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m5033n(Context context) {
        AbstractActivityC0464l0 activity = getActivity();
        Window window = activity != null ? activity.getWindow() : null;
        DeviceUtils.f8709a.getClass();
        if (DeviceUtils.m4885d(context) && ((!DeviceUtils.m4882a() || DeviceUtils.m4884c()) && !DeviceUtils.m4887f())) {
            if (window != null) {
                window.setFlags(SpenSettingSelectionInfo.FIND_TYPE_FORMULA, SpenSettingSelectionInfo.FIND_TYPE_FORMULA);
            }
        } else {
            if (window != null) {
                window.clearFlags(SpenSettingSelectionInfo.FIND_TYPE_FORMULA);
            }
            if (window != null) {
                window.setFlags(512, 512);
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m5034o() {
        LinearLayout linearLayout;
        Resources.Theme theme;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        View view = getView();
        if (view != null) {
            SeslSwitchBar seslSwitchBar = (SeslSwitchBar) view.findViewById(R.id.primary_switch_bar);
            this.f9471r2 = seslSwitchBar;
            if (seslSwitchBar != null) {
                int dimensionPixelSize = seslSwitchBar.getResources().getDimensionPixelSize(R.dimen.setting_ai_drawing_primary_switch_horizontal_padding) + this.f9467A2;
                seslSwitchBar.setPadding(dimensionPixelSize, 0, dimensionPixelSize, 0);
                seslSwitchBar.setChecked(m5031l().m5035a());
            }
        }
        if (this.f9472s2 == null || this.f9476w2 == null || getContext() == null) {
            return;
        }
        DisplayUtils displayUtils = DisplayUtils.f8715a;
        Context contextRequireContext = requireContext();
        AbstractC6405j.m14277e(contextRequireContext, "requireContext(...)");
        displayUtils.getClass();
        int iM4892d = DisplayUtils.m4892d(contextRequireContext);
        View view2 = this.f9472s2;
        if (view2 == null || (linearLayout = (LinearLayout) view2.findViewById(android.R.id.list_container)) == null) {
            return;
        }
        linearLayout.getLayoutParams().width = iM4892d - (this.f9467A2 * 2);
        View view3 = this.f9472s2;
        View viewFindViewById = view3 != null ? view3.findViewById(R.id.left_space) : null;
        if (viewFindViewById != null && (layoutParams2 = viewFindViewById.getLayoutParams()) != null) {
            layoutParams2.width = this.f9467A2;
        }
        View view4 = this.f9472s2;
        View viewFindViewById2 = view4 != null ? view4.findViewById(R.id.right_space) : null;
        if (viewFindViewById2 != null && (layoutParams = viewFindViewById2.getLayoutParams()) != null) {
            layoutParams.width = this.f9467A2;
        }
        TypedValue typedValue = new TypedValue();
        AbstractActivityC0464l0 activity = getActivity();
        if (activity != null && (theme = activity.getTheme()) != null) {
            theme.resolveAttribute(R.attr.roundedCornerColor, typedValue, true);
        }
        if (typedValue.resourceId > 0) {
            int color = requireContext().getResources().getColor(typedValue.resourceId, null);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setBackgroundColor(color);
            }
            if (viewFindViewById != null) {
                viewFindViewById.setBackgroundColor(color);
            }
            View view5 = this.f9472s2;
            if (view5 != null) {
                view5.semSetRoundedCornerColor(12, color);
            }
        }
    }

    @Override // p303m5.AbstractC7191v, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        AbstractC6405j.m14278f(newConfig, "newConfig");
        Context context = getContext();
        if (context != null) {
            this.f9467A2 = SettingUtils.m5041b(context);
            m5033n(context);
        }
        m5034o();
        super.onConfigurationChanged(newConfig);
    }

    @Override // p303m5.AbstractC7191v, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        AbstractC6405j.m14278f(inflater, "inflater");
        this.f9472s2 = super.onCreateView(inflater, viewGroup, bundle);
        this.f9474u2 = (AbstractActivityC5956p) getActivity();
        View view = this.f9472s2;
        if (view != null) {
            this.f9473t2 = (CollapsingToolbarLayout) view.findViewById(R.id.collapsing_toolbar);
            this.f9476w2 = (FrameLayout) view.findViewById(R.id.base_content_frame_layout);
            NestedScrollView nestedScrollView = (NestedScrollView) view.findViewById(R.id.nested_scroll_view_main_switch_layout);
            if (nestedScrollView != null) {
                nestedScrollView.postDelayed(new RunnableC0253k(nestedScrollView, 0), 50L);
            }
        }
        Context context = getContext();
        if (context != null) {
            this.f9470q2 = new AiDrawingSettingsProvider(context);
            this.f9467A2 = SettingUtils.m5041b(context);
            m5033n(context);
        }
        m5032m();
        View view2 = this.f9472s2;
        AppBarLayout appBarLayout = view2 != null ? (AppBarLayout) view2.findViewById(R.id.app_bar) : null;
        if (appBarLayout != null) {
            appBarLayout.setExpanded(false);
        }
        Context context2 = getContext();
        Resources resources = context2 != null ? context2.getResources() : null;
        AbstractC6405j.m14275c(resources);
        String string = resources.getString(R.string.settings_ai_drawing_title);
        AbstractC6405j.m14277e(string, "getString(...)");
        if (this.f9475v2 == null) {
            m5032m();
        }
        AbstractC11094hb abstractC11094hb = this.f9475v2;
        if (abstractC11094hb != null) {
            abstractC11094hb.mo13637p(string);
            abstractC11094hb.mo13634m(true);
        }
        CollapsingToolbarLayout collapsingToolbarLayout = this.f9473t2;
        if (collapsingToolbarLayout != null) {
            collapsingToolbarLayout.setTitle(string);
        }
        m5034o();
        AbstractActivityC5956p abstractActivityC5956p = this.f9474u2;
        Intent intent = abstractActivityC5956p != null ? abstractActivityC5956p.getIntent() : null;
        if (intent != null) {
            this.f9478y2 = intent.getStringExtra(":settings:fragment_args_key");
        }
        FrameLayout frameLayout = this.f9476w2;
        if (frameLayout != null) {
            frameLayout.setBackgroundColor(getResources().getColor(R.color.ai_drawing_preference_bg_color, null));
        }
        View view3 = this.f9472s2;
        if (view3 != null) {
            C0254l c0254l = new C0254l(0, view3);
            WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
            AbstractC3880h0.m11279i(view3, c0254l);
        }
        View view4 = this.f9472s2;
        if (view4 != null) {
            View childAt = ((LinearLayout) view4.findViewById(android.R.id.list_container)).getChildAt(0);
            AbstractC6405j.m14276d(childAt, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
            this.f9468B2 = (RecyclerView) childAt;
            NestedScrollView nestedScrollView2 = (NestedScrollView) view4.findViewById(R.id.nested_scroll_view_main_switch_layout);
            FloatingToolbarLayout floatingToolbarLayout = (FloatingToolbarLayout) view4.findViewById(R.id.sesl_floating_toolbar_layout);
            if (nestedScrollView2 != null) {
                nestedScrollView2.seslSetFadingEdgeEnabled(true);
            }
            if (floatingToolbarLayout != null) {
                AbstractC6405j.m14275c(nestedScrollView2);
                floatingToolbarLayout.setNestedScrollView(nestedScrollView2);
            }
        }
        View view5 = this.f9472s2;
        if (view5 != null) {
            view5.setBackgroundColor(getResources().getColor(R.color.ai_drawing_background_color, null));
        }
        AiDrawingSamsungAnalyticsUtils aiDrawingSamsungAnalyticsUtils = AiDrawingSamsungAnalyticsUtils.f8400a;
        long j11 = m5031l().m5035a() ? 1L : 0L;
        aiDrawingSamsungAnalyticsUtils.getClass();
        Event.f8423a.getClass();
        SaEvent saEvent = Event.f8422T;
        String str = saEvent.f8449a;
        String str2 = saEvent.f8450b;
        AiDrawingSamsungAnalyticsUtils.f8401b.m4853d(AbstractC0073a.m157i(j11, " }", AbstractC8471a.m17555p("makeEventLogWithValue - { eventId : ", str, ", screenId : ", str2, ", eventValue : ")), new Object[0]);
        C8055d c8055d = new C8055d(12);
        c8055d.m17129O(str);
        c8055d.m17130P(str2);
        c8055d.m17128N("ev", String.valueOf(j11));
        HashMap mapM17138j = c8055d.m17138j();
        AbstractC6405j.m14277e(mapM17138j, "build(...)");
        AiDrawingSamsungAnalyticsUtils.m4794d(mapM17138j);
        View view6 = this.f9472s2;
        AbstractC6405j.m14276d(view6, "null cannot be cast to non-null type android.view.View");
        return view6;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        SeslSwitchBar seslSwitchBar = this.f9471r2;
        if (seslSwitchBar != null) {
            ArrayList arrayList = seslSwitchBar.f1104a;
            C0252j c0252j = this.f9469C2;
            if (!arrayList.contains(c0252j)) {
                throw new IllegalStateException("Cannot remove OnSwitchChangeListener");
            }
            arrayList.remove(c0252j);
        }
        m5031l().f9482c.unregisterOnSharedPreferenceChangeListener(this);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        HighlightablePreferenceGroupAdapter highlightablePreferenceGroupAdapter;
        super.onResume();
        m5034o();
        SeslSwitchBar seslSwitchBar = this.f9471r2;
        if (seslSwitchBar != null) {
            seslSwitchBar.m695c(this.f9469C2);
        }
        m5031l().f9482c.registerOnSharedPreferenceChangeListener(this);
        PreferenceScreen preferenceScreen = this.f30530b.f30460g;
        if (this.f30531c != null && preferenceScreen != null) {
            Preference preferenceM1659H = preferenceScreen.m1659H("bottom_space_of_preference");
            if (preferenceM1659H != null) {
                preferenceScreen.m1661J(preferenceM1659H);
            }
            Context context = getContext();
            if (context != null) {
                preferenceM1659H = new PreferenceCategory(context, null);
            }
            PreferenceCategory preferenceCategory = (PreferenceCategory) preferenceM1659H;
            if (preferenceCategory != null) {
                preferenceCategory.m1639C("");
                preferenceCategory.f2563Y = "bottom_space_of_preference";
                if (preferenceCategory.f2574k2 && TextUtils.isEmpty("bottom_space_of_preference")) {
                    if (TextUtils.isEmpty(preferenceCategory.f2563Y)) {
                        throw new IllegalStateException("Preference does not have a key assigned.");
                    }
                    preferenceCategory.f2574k2 = true;
                }
                preferenceScreen.m1658G(preferenceCategory);
            }
            this.f30531c.f2808m4 = false;
        }
        if (isAdded() && (highlightablePreferenceGroupAdapter = this.f9477x2) != null) {
            View viewRequireView = requireView();
            AbstractC6405j.m14277e(viewRequireView, "requireView(...)");
            highlightablePreferenceGroupAdapter.requestHighlight(viewRequireView, this.f30531c, false);
        }
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        SeslSwitchBar seslSwitchBar;
        if (!AbstractC6405j.m14274b(str, "PREF_KEY_AI_DRAWING_ENABLED") || (seslSwitchBar = this.f9471r2) == null) {
            return;
        }
        seslSwitchBar.setChecked(m5031l().m5035a());
    }

    @Override // p303m5.AbstractC7191v, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        AbstractC6405j.m14278f(view, "view");
        super.onViewCreated(view, bundle);
        RecyclerView recyclerView = this.f9468B2;
        if (recyclerView != null) {
            int paddingLeft = recyclerView.getPaddingLeft();
            int paddingRight = recyclerView.getPaddingRight();
            DisplayUtils displayUtils = DisplayUtils.f8715a;
            Context context = getContext();
            AbstractC6405j.m14275c(context);
            displayUtils.getClass();
            int identifier = context.getResources().getIdentifier("navigation_bar_height", "dimen", "android");
            m15514j(paddingLeft, 0, paddingRight, identifier > 0 ? context.getResources().getDimensionPixelSize(identifier) : 0);
        }
    }
}
