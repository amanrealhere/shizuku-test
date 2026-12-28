package com.samsung.android.app.smartcapture.aiassist.controller.capsule;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.view.ListSeparatorUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/LanguageItemView;", "Landroid/widget/FrameLayout;", "", "languageNameText", "", "setLanguageLabel", "(Ljava/lang/String;)V", "", "isSelected", "setLanguageItemSelected", "(Z)V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class LanguageItemView extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public final TextView f10829a;

    /* JADX INFO: renamed from: b */
    public final ImageView f10830b;

    public LanguageItemView(Context context) {
        super(context);
        setId(View.generateViewId());
        LayoutInflater.from(getContext()).inflate(R.layout.ai_select_translate_language_item, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.language_item_text);
        AbstractC6405j.m14277e(viewFindViewById, "findViewById(...)");
        this.f10829a = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.language_item_selected_icon);
        AbstractC6405j.m14277e(viewFindViewById2, "findViewById(...)");
        this.f10830b = (ImageView) viewFindViewById2;
        setLanguageItemSelected(false);
    }

    public final void setLanguageItemSelected(boolean isSelected) {
        ImageView imageView = this.f10830b;
        TextView textView = this.f10829a;
        if (isSelected) {
            textView.setTextAppearance(R.style.ai_select_translate_language_selected_item_style);
            imageView.setVisibility(0);
        } else {
            textView.setTextAppearance(R.style.ai_select_translate_language_item_style);
            imageView.setVisibility(8);
        }
        String string = textView.getText().toString();
        if (isSelected) {
            string = AbstractC10177l0.m19442h(string, ListSeparatorUtil.m6734a(ListSeparatorUtil.f13462a), getContext().getResources().getString(R.string.acc_opt_selected));
        }
        setContentDescription(string);
    }

    public final void setLanguageLabel(String languageNameText) {
        AbstractC6405j.m14278f(languageNameText, "languageNameText");
        this.f10829a.setText(languageNameText);
        if (this.f10830b.getVisibility() == 0) {
            languageNameText = AbstractC10177l0.m19442h(languageNameText, ListSeparatorUtil.m6734a(ListSeparatorUtil.f13462a), getContext().getResources().getString(R.string.acc_opt_selected));
        }
        setContentDescription(languageNameText);
    }
}
