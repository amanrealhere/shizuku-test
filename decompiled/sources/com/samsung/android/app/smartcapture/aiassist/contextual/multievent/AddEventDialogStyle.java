package com.samsung.android.app.smartcapture.aiassist.contextual.multievent;

import android.content.res.Resources;
import android.util.TypedValue;
import android.view.Window;
import android.widget.Button;
import com.samsung.android.app.smartcapture.R;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import p228j.DialogInterfaceC5952n;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/contextual/multievent/AddEventDialogStyle;", "", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class AddEventDialogStyle {

    /* JADX INFO: renamed from: a */
    public static final AddEventDialogStyle f10265a = new AddEventDialogStyle();

    private AddEventDialogStyle() {
    }

    /* JADX INFO: renamed from: a */
    public static void m5562a(DialogInterfaceC5952n dialog) {
        AbstractC6405j.m14278f(dialog, "dialog");
        Resources resources = dialog.getContext().getResources();
        int iApplyDimension = (int) TypedValue.applyDimension(1, resources.getConfiguration().screenWidthDp, resources.getDisplayMetrics());
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.ai_select_add_event_dialog_max_window_width);
        Window window = dialog.getWindow();
        if (window != null) {
            window.setLayout(Math.min(iApplyDimension, dimensionPixelSize), -2);
        }
        Iterator it = AbstractC7333p.m15780j(-2, -1).iterator();
        while (it.hasNext()) {
            Button buttonM13641c = dialog.m13641c(((Number) it.next()).intValue());
            if (buttonM13641c != null) {
                buttonM13641c.setTextAppearance(R.style.ai_select_add_event_dialog_button);
            }
        }
    }
}
