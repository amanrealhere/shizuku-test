package com.samsung.android.spen.pen.setting;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.TextView;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p015ak.C0270e;
import p522w9.AbstractC11248pe;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\f\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t¨\u0006\u0010"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/SpenPopupLayout;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "titleView", "Landroid/widget/TextView;", "getTitleView", "()Landroid/widget/TextView;", "titleView$delegate", "Lkotlin/Lazy;", "setTitleText", "text", "", "ViewListener", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public class SpenPopupLayout extends FrameLayout {

    /* JADX INFO: renamed from: titleView$delegate, reason: from kotlin metadata */
    private final Lazy titleView;

    @Metadata(m14255d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/SpenPopupLayout$ViewListener;", "", "onVisibilityChanged", "", "visibility", "", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public interface ViewListener {
        void onVisibilityChanged(int visibility);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpenPopupLayout(Context context) {
        super(context);
        AbstractC6405j.m14278f(context, "context");
        this.titleView = AbstractC11248pe.m20529b(new C0270e(5, context, this));
    }

    private final TextView getTitleView() {
        return (TextView) this.titleView.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextView titleView_delegate$lambda$1(Context context, SpenPopupLayout spenPopupLayout) {
        TextView textView = new TextView(context);
        spenPopupLayout.addView(textView);
        return textView;
    }

    public TextView setTitleText(CharSequence text) {
        getTitleView().setText(text);
        return getTitleView();
    }
}
