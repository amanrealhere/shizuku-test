package com.samsung.android.aidrawing.view.viewmodel;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.TextView;
import com.samsung.android.aidrawing.base.p054sa.AiDrawingSamsungAnalyticsUtils;
import com.samsung.android.aidrawing.common.flow.FlowFactory;
import com.samsung.android.aidrawing.common.flow.share.FlowEvent;
import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.common.utils.RtlUtils;
import com.samsung.android.aidrawing.settings.AiDrawingSettingsProvider;
import com.samsung.android.app.smartcapture.R;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import p210i4.C5632f;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/aidrawing/view/viewmodel/StylePopupViewModel;", "", "Companion", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class StylePopupViewModel {

    /* JADX INFO: renamed from: d */
    public static final Companion f9866d = new Companion(0);

    /* JADX INFO: renamed from: e */
    public static final LoggerBase f9867e;

    /* JADX INFO: renamed from: f */
    public static int f9868f;

    /* JADX INFO: renamed from: a */
    public final AiDrawingSettingsProvider f9869a;

    /* JADX INFO: renamed from: b */
    public final C5632f f9870b;

    /* JADX INFO: renamed from: c */
    public final C5632f f9871c;

    @Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0016\u0010\n\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m14256d2 = {"Lcom/samsung/android/aidrawing/view/viewmodel/StylePopupViewModel$Companion;", "", "<init>", "()V", "Lcom/samsung/android/aidrawing/common/logging/Logger;", "log", "Lcom/samsung/android/aidrawing/common/logging/Logger;", "", "NO_TEXT_WIDTH", "I", "textViewWidth", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        Logger.f8663a.getClass();
        f9867e = Logger.Companion.m4849a("StylePopupViewModel");
        f9868f = 0;
    }

    public StylePopupViewModel(Context context) {
        Context applicationContext = context.getApplicationContext();
        AbstractC6405j.m14277e(applicationContext, "getApplicationContext(...)");
        AiDrawingSettingsProvider aiDrawingSettingsProvider = new AiDrawingSettingsProvider(applicationContext);
        this.f9869a = aiDrawingSettingsProvider;
        this.f9870b = new C5632f(aiDrawingSettingsProvider.m5037c());
        this.f9871c = new C5632f(0);
    }

    /* JADX INFO: renamed from: b */
    public static final void m5168b(TextView view, int i11) throws IOException {
        Object objValueOf;
        f9866d.getClass();
        AbstractC6405j.m14278f(view, "view");
        try {
            objValueOf = Integer.valueOf(Math.subtractExact(Integer.parseInt(view.getTag().toString()), 1));
        } catch (Exception e2) {
            f9867e.m4852c(AbstractC10177l0.m19440f(e2, "Fail to get current index, "), new Object[0]);
            objValueOf = Unit.f28134a;
        }
        if (!objValueOf.equals(Integer.valueOf(i11))) {
            view.setTextColor(view.getContext().getColor(R.color.ai_drawing_unselected_item_color));
            view.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            return;
        }
        view.setTextColor(view.getContext().getColor(R.color.ai_drawing_selected_item_color));
        RtlUtils rtlUtils = RtlUtils.f8739a;
        Context context = view.getContext();
        AbstractC6405j.m14277e(context, "getContext(...)");
        rtlUtils.getClass();
        if (RtlUtils.m4900a(context)) {
            view.setCompoundDrawablesWithIntrinsicBounds(view.getContext().getDrawable(R.drawable.ai_drawing_dropdown_ic_check), (Drawable) null, (Drawable) null, (Drawable) null);
        } else {
            view.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, view.getContext().getDrawable(R.drawable.ai_drawing_dropdown_ic_check), (Drawable) null);
        }
        view.setCompoundDrawableTintList(view.getContext().getColorStateList(R.color.ai_drawing_selected_item_color));
        view.getFontFeatureSettings();
    }

    /* JADX INFO: renamed from: a */
    public final void m5169a(View view) throws Throwable {
        AbstractC6405j.m14278f(view, "view");
        LoggerBase loggerBase = f9867e;
        loggerBase.m4853d("StylePopup item clicked", new Object[0]);
        try {
            int i11 = Integer.parseInt(view.getTag().toString());
            int iSubtractExact = Math.subtractExact(i11, 1);
            this.f9870b.m13151d(iSubtractExact);
            AiDrawingSamsungAnalyticsUtils.f8400a.getClass();
            AiDrawingSamsungAnalyticsUtils.m4797g(i11);
            FlowFactory.f8474a.getClass();
            FlowFactory.f8476c.f8552d.m4809a(FlowEvent.HideStylePopup.f8494a, "");
            this.f9869a.f9482c.edit().putInt("PREF_KEY_IMAGE_STYLE", iSubtractExact).apply();
        } catch (Exception e2) {
            loggerBase.m4852c(AbstractC10177l0.m19440f(e2, "Fail to get current index, "), new Object[0]);
        }
    }
}
