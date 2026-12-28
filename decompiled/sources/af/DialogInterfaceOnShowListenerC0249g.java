package af;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import bh.ViewOnClickListenerC1132b;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.settings.AiDrawingFtuDialog;
import com.samsung.android.aidrawing.settings.AiDrawingFtuDialogActivity;
import com.samsung.android.aidrawing.settings.AiDrawingSettingsProvider;
import com.samsung.android.app.smartcapture.aiassist.contextual.multievent.EditEventDialog;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.reflections.MultiWindowManagerReflection;
import com.samsung.android.app.smartcapture.screenrecorder.ScreenRecorderController;
import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: af.g */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DialogInterfaceOnShowListenerC0249g implements DialogInterface.OnShowListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f742a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f743b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f744c;

    public /* synthetic */ DialogInterfaceOnShowListenerC0249g(int i11, Object obj, Object obj2) {
        this.f742a = i11;
        this.f743b = obj;
        this.f744c = obj2;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        int i11 = this.f742a;
        Object obj = this.f744c;
        Object obj2 = this.f743b;
        switch (i11) {
            case 0:
                AiDrawingFtuDialog aiDrawingFtuDialog = (AiDrawingFtuDialog) obj2;
                LoggerBase loggerBase = aiDrawingFtuDialog.f9456b;
                AiDrawingFtuDialogActivity aiDrawingFtuDialogActivity = aiDrawingFtuDialog.f9455a;
                loggerBase.m4853d(AbstractC0073a.m164p("disableButtonByKnox : ", new AiDrawingSettingsProvider(aiDrawingFtuDialogActivity).f9482c.getBoolean("PREF_KEY_GRAY_OUT_DRAWING_ASSIST_BY_KNOX", false)), new Object[0]);
                Button button = ((AlertDialog) obj).getButton(-1);
                if (button != null) {
                    button.setEnabled(!new AiDrawingSettingsProvider(aiDrawingFtuDialogActivity).f9482c.getBoolean("PREF_KEY_GRAY_OUT_DRAWING_ASSIST_BY_KNOX", false));
                }
                break;
            case 1:
                ScreenRecorderController screenRecorderController = (ScreenRecorderController) obj2;
                SmartCaptureSamsungAnalyticsUtils.m6200f("500");
                screenRecorderController.f13886C2.m13641c(-1).setOnClickListener(new ViewOnClickListenerC1132b(6, screenRecorderController, (MultiWindowManagerReflection) obj));
                screenRecorderController.f13886C2.m13641c(-2).setOnClickListener(new ViewOnClickListenerC0248f(18, screenRecorderController));
                break;
            default:
                EditText editText = (EditText) obj2;
                int i12 = EditEventDialog.f10268o;
                editText.requestFocus();
                editText.setSelection(editText.getText().length());
                ((InputMethodManager) obj).showSoftInput(editText, 1);
                break;
        }
    }
}
