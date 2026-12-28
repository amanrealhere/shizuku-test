package com.samsung.android.app.smartcapture.aiassist.setting;

import af.ViewOnClickListenerC0248f;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.toolbar.view.SystemBarsPaddingLayout;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sesl.token.SeslTokenTypography;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import p028b5.C1029k;
import p083d4.AbstractC3880h0;
import p083d4.AbstractC3898n0;
import p228j.AbstractActivityC5956p;
import p522w9.AbstractC11094hb;
import p566xx.AbstractC12165o;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/setting/AiSelectIntelligentSettingsActivity;", "Lj/p;", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class AiSelectIntelligentSettingsActivity extends AbstractActivityC5956p {

    /* JADX INFO: renamed from: s2 */
    public static final /* synthetic */ int f12208s2 = 0;

    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v9 */
    @Override // androidx.fragment.app.AbstractActivityC0464l0, p039c.AbstractActivityC1250l, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Drawable drawableMutate;
        super.onCreate(bundle);
        setContentView(R.layout.ai_select_intelligent_settings_activity);
        getWindow().setFlags(512, 512);
        int color = getColor(R.color.ai_select_intelligent_settings_activity_app_bar_title_text_color);
        ColorStateList colorStateList = getColorStateList(R.color.ai_select_intelligent_settings_activity_app_bar_title_text_color);
        AbstractC6405j.m14277e(colorStateList, "getColorStateList(...)");
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        if (toolbar != null) {
            m13645C(toolbar);
            toolbar.setTitleTextColor(color);
            AbstractC11094hb abstractC11094hbM13647z = m13647z();
            if (abstractC11094hbM13647z != null) {
                abstractC11094hbM13647z.mo13634m(true);
            }
            AbstractC11094hb abstractC11094hbM13647z2 = m13647z();
            if (abstractC11094hbM13647z2 != null) {
                abstractC11094hbM13647z2.mo13636o();
            }
            Drawable navigationIcon = toolbar.getNavigationIcon();
            if (navigationIcon != null && (drawableMutate = navigationIcon.mutate()) != null) {
                drawableMutate.setTint(color);
            }
        }
        AppBarLayout appBarLayout = (AppBarLayout) findViewById(R.id.app_bar);
        ?? r5 = 0;
        if (appBarLayout != null) {
            appBarLayout.setExpanded(false);
        }
        CollapsingToolbarLayout collapsingToolbarLayout = (CollapsingToolbarLayout) findViewById(R.id.collapsing_toolbar);
        if (collapsingToolbarLayout != null) {
            collapsingToolbarLayout.setTitle(getString(R.string.ai_select));
            collapsingToolbarLayout.setExpandedTitleTextColor(colorStateList);
            collapsingToolbarLayout.setCollapsedTitleTextColor(colorStateList);
        }
        TextView textView = (TextView) findViewById(R.id.desc_02_1);
        if (textView != null) {
            textView.setText("- " + ((Object) textView.getText()));
        }
        TextView textView2 = (TextView) findViewById(R.id.desc_02_2);
        if (textView2 != null) {
            textView2.setText("- " + ((Object) textView2.getText()));
        }
        TextView textView3 = (TextView) findViewById(R.id.desc_02_3);
        if (textView3 != null) {
            textView3.setText("- " + ((Object) textView3.getText()));
        }
        TextView textView4 = (TextView) findViewById(R.id.desc_02_4);
        if (textView4 != null) {
            textView4.setText("- " + ((Object) textView4.getText()));
        }
        TextView textView5 = (TextView) findViewById(R.id.desc_02_5);
        if (textView5 != null) {
            textView5.setText("- " + ((Object) textView5.getText()));
        }
        TextView textView6 = (TextView) findViewById(R.id.desc_02_6);
        if (textView6 != null) {
            textView6.setText("- " + ((Object) textView6.getText()));
        }
        String string = getString(R.string.ai_select_settings_terms_and_conditions);
        AbstractC6405j.m14277e(string, "getString(...)");
        String strM21664S = AbstractC12165o.m21664S(string, "%1$s", string);
        ArrayList arrayListM15771a = AbstractC7333p.m15771a(AbstractC12165o.m21666U(strM21664S, "%2$s", strM21664S));
        ArrayList arrayListM15771a2 = AbstractC7333p.m15771a(new ClickableSpan() { // from class: com.samsung.android.app.smartcapture.aiassist.setting.AiSelectIntelligentSettingsActivity$initLinkifyText$termsAndConditionsSpan$1
            @Override // android.text.style.ClickableSpan
            public final void onClick(View widget) {
                AbstractC6405j.m14278f(widget, "widget");
                Intent intent = new Intent();
                intent.setAction("android.intent.action.VIEW");
                AiSelectSettingUtils.f12230a.getClass();
                AiSelectIntelligentSettingsActivity aiSelectIntelligentSettingsActivity = this;
                String strM8494k = AbstractC2834b.m8494k("https://policies.account.samsung.com/terms?appKey=lfgffucau8", "&applicationRegion=".concat(AiSelectSettingUtils.m6044a(aiSelectIntelligentSettingsActivity)), AbstractC2834b.m8492i("&language=", Locale.getDefault().getISO3Language()), "&region=".concat(AiSelectSettingUtils.m6044a(aiSelectIntelligentSettingsActivity)), "&type=".concat("TC"));
                AiSelectSettingUtils.f12231b.m6514d(AbstractC2834b.m8492i("getSamsungAccountURI = ", strM8494k), new Object[0]);
                intent.setData(Uri.parse(strM8494k));
                intent.addFlags(268435456);
                this.f12209a.startActivity(intent);
            }
        });
        AiSelectSettingUtils aiSelectSettingUtils = AiSelectSettingUtils.f12230a;
        View viewFindViewById = findViewById(R.id.terms_and_conditions);
        AbstractC6405j.m14277e(viewFindViewById, "findViewById(...)");
        TextView textView7 = (TextView) viewFindViewById;
        String str = String.format(string, Arrays.copyOf(new Object[]{"", ""}, 2));
        aiSelectSettingUtils.getClass();
        int style = Typeface.create(null, SeslTokenTypography.FontWeight.basic_token_sys_font_weight_600_semibold, false).getStyle();
        SpannableString spannableString = new SpannableString(str);
        Iterator it = arrayListM15771a.iterator();
        int i11 = 0;
        while (true) {
            if (!it.hasNext()) {
                Log.m6501a("wooryong", String.valueOf(spannableString));
                textView7.setText(spannableString);
                textView7.setMovementMethod(LinkMovementMethod.getInstance());
                break;
            }
            Object next = it.next();
            int i12 = i11 + 1;
            if (i11 < 0) {
                AbstractC7333p.m15785o();
                throw null;
            }
            String str2 = (String) next;
            int iM21646A = AbstractC12165o.m21646A(spannableString, str2, r5, r5, 6);
            int length = str2.length() + iM21646A;
            if (iM21646A < 0 || length > spannableString.length()) {
                textView7.setText(str);
                break;
            }
            spannableString.setSpan(arrayListM15771a2.get(i11), iM21646A, length, 33);
            spannableString.setSpan(new StyleSpan(style), iM21646A, length, 33);
            spannableString.setSpan(new ForegroundColorSpan(textView7.getContext().getColor(R.color.ai_select_intelligent_settings_activity_highlight_color)), iM21646A, length, 33);
            i11 = i12;
            r5 = 0;
        }
        Button button = (Button) findViewById(R.id.more_intelligent_button);
        if (button != null) {
            Rune.f13043a.getClass();
            if (Rune.f13058f && getIntent().hasExtra("from_settings")) {
                button.setVisibility(8);
            } else {
                button.setOnClickListener(new ViewOnClickListenerC0248f(2, this));
            }
        }
        SystemBarsPaddingLayout systemBarsPaddingLayout = (SystemBarsPaddingLayout) findViewById(R.id.system_bars_padding);
        if (systemBarsPaddingLayout == null) {
            return;
        }
        systemBarsPaddingLayout.setSystemBarColor(getColor(R.color.ai_select_intelligent_settings_activity_bg));
        C1029k c1029k = new C1029k(17);
        WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
        AbstractC3880h0.m11279i(systemBarsPaddingLayout, c1029k);
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem item) {
        AbstractC6405j.m14278f(item, "item");
        if (item.getItemId() == 16908332) {
            finish();
        }
        return super.onOptionsItemSelected(item);
    }
}
