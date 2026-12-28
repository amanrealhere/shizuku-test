package com.samsung.android.app.smartcapture.aiassist.setting;

import af.DialogInterfaceOnDismissListenerC0250h;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import bi.ViewOnClickListenerC1135b;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p005a4.C0099k;
import p228j.C5936f;
import p228j.DialogInterfaceC5952n;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/setting/FirstTimeUseAiSelectByPalmSwipeActivity;", "Lcom/samsung/android/app/smartcapture/aiassist/setting/FirstTimeUseAiSelectActivity;", "<init>", "()V", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class FirstTimeUseAiSelectByPalmSwipeActivity extends FirstTimeUseAiSelectActivity {

    /* JADX INFO: renamed from: w2 */
    public static final LoggerBase f12235w2;

    /* JADX INFO: renamed from: v2 */
    public final int f12236v2 = R.layout.ai_select_palm_swipe_ftu_dialog;

    @Metadata(m14255d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/setting/FirstTimeUseAiSelectByPalmSwipeActivity$Companion;", "", "<init>", "()V", "log", "Lcom/samsung/android/app/smartcapture/baseutil/log/Logger;", "PALM_SWIPE_ACTION_TYPE", "", "PALM_SWIPE_ACTION_AI_SELECT", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
        Logger.f13199a.getClass();
        f12235w2 = Logger.Companion.m6513b("FirstTimeUseAiSelectByPalmSwipeActivity");
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.setting.FirstTimeUseAiSelectActivity
    /* JADX INFO: renamed from: D, reason: from getter */
    public final int getF12236v2() {
        return this.f12236v2;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.setting.FirstTimeUseAiSelectActivity
    /* JADX INFO: renamed from: E */
    public final void mo6046E() {
        View viewInflate = getLayoutInflater().inflate(this.f12236v2, (ViewGroup) null);
        C0099k c0099k = new C0099k(this);
        ((C5936f) c0099k.f268c).f26609p = viewInflate;
        DialogInterfaceC5952n dialogInterfaceC5952nM322s = c0099k.m322s();
        dialogInterfaceC5952nM322s.show();
        dialogInterfaceC5952nM322s.setOnDismissListener(new DialogInterfaceOnDismissListenerC0250h(3, this));
        ImageView imageView = (ImageView) dialogInterfaceC5952nM322s.findViewById(R.id.ftu_close_button);
        if (imageView != null) {
            imageView.setOnClickListener(new ViewOnClickListenerC1135b(this));
        }
        TextView textView = (TextView) dialogInterfaceC5952nM322s.findViewById(R.id.tip_change_to_ai_select);
        if (textView != null) {
            textView.setOnClickListener(new ViewOnClickListenerC1135b(dialogInterfaceC5952nM322s, this));
        }
        Window window = dialogInterfaceC5952nM322s.getWindow();
        if (window != null) {
            AbstractC6405j.m14275c(viewInflate);
            int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.ftu_dialog_top_margin);
            int dimensionPixelSize2 = (getResources().getDisplayMetrics().heightPixels - dimensionPixelSize) - getResources().getDimensionPixelSize(R.dimen.ftu_dialog_bottom_margin);
            int dimensionPixelSize3 = getResources().getDimensionPixelSize(R.dimen.ftu_dialog_width);
            viewInflate.measure(View.MeasureSpec.makeMeasureSpec(dimensionPixelSize3, 1073741824), View.MeasureSpec.makeMeasureSpec(dimensionPixelSize2, Integer.MIN_VALUE));
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            layoutParams.copyFrom(window.getAttributes());
            layoutParams.width = dimensionPixelSize3;
            if (viewInflate.getMeasuredHeight() < dimensionPixelSize2) {
                layoutParams.gravity = 17;
                layoutParams.height = -2;
            } else {
                layoutParams.gravity = 49;
                layoutParams.y = dimensionPixelSize;
                layoutParams.height = dimensionPixelSize2;
            }
            window.setAttributes(layoutParams);
        }
        this.f12233s2 = dialogInterfaceC5952nM322s;
    }
}
