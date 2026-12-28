package com.samsung.android.app.smartcapture.aiassist.contextual.multievent;

import android.app.Activity;
import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.inputmethod.InputMethodManager;
import kotlin.Metadata;
import p228j.DialogInterfaceC5952n;
import p261kb.RunnableC6343c;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"com/samsung/android/app/smartcapture/aiassist/contextual/multievent/EditEventDialog$show$dialog$1", "Lj/n;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class EditEventDialog$show$dialog$1 extends DialogInterfaceC5952n {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ EditEventDialog f10291H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ InputMethodManager f10292L;

    /* JADX INFO: renamed from: s */
    public boolean f10293s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditEventDialog$show$dialog$1(EditEventDialog editEventDialog, InputMethodManager inputMethodManager, ContextThemeWrapper contextThemeWrapper) {
        super(contextThemeWrapper, 0);
        this.f10291H = editEventDialog;
        this.f10292L = inputMethodManager;
    }

    /* JADX INFO: renamed from: f */
    public static void m5571f(Activity activity, EditEventDialog$show$dialog$1 editEventDialog$show$dialog$1) {
        if (activity.isDestroyed()) {
            return;
        }
        super.dismiss();
    }

    @Override // p228j.AbstractDialogC5941h0, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        WindowInsets rootWindowInsets;
        if (this.f10293s) {
            return;
        }
        Window window = getWindow();
        View decorView = window != null ? window.getDecorView() : null;
        Context context = this.f10291H.f10269a;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null || activity.isFinishing() || activity.isChangingConfigurations() || decorView == null || (rootWindowInsets = decorView.getRootWindowInsets()) == null || !rootWindowInsets.isVisible(WindowInsets.Type.ime())) {
            super.dismiss();
            return;
        }
        this.f10293s = true;
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setDimAmount(0.0f);
        }
        decorView.setAlpha(0.0f);
        this.f10292L.hideSoftInputFromWindow(decorView.getWindowToken(), 0);
        decorView.post(new RunnableC6343c(27, activity, this));
    }
}
