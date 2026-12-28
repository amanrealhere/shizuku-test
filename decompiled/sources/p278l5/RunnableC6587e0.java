package p278l5;

import android.widget.EditText;
import androidx.fragment.app.AbstractActivityC0464l0;
import androidx.picker.widget.C0581a;
import com.samsung.android.app.smartcapture.aiassist.controller.AiAssistSmartSelectActivity;
import com.samsung.android.app.smartcapture.aiassist.controller.livescroll.LiveScrollWindow;
import com.samsung.android.app.smartcapture.aiassist.controller.livescroll.ScreenStabilizer;
import kotlin.jvm.internal.AbstractC6405j;
import p526wg.C11453e;

/* JADX INFO: renamed from: l5.e0 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC6587e0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f28769a = 1;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f28770b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f28771c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f28772d;

    public /* synthetic */ RunnableC6587e0(AiAssistSmartSelectActivity aiAssistSmartSelectActivity, int i11, boolean z9) {
        this.f28772d = aiAssistSmartSelectActivity;
        this.f28770b = i11;
        this.f28771c = z9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f28769a) {
            case 0:
                C6589f0 c6589f0 = (C6589f0) this.f28772d;
                boolean z9 = this.f28771c;
                int i11 = this.f28770b;
                C0581a c0581a = c6589f0.f28776a;
                if (z9) {
                    c0581a.f2477f.selectAll();
                    return;
                } else {
                    EditText editText = c0581a.f2477f;
                    editText.setSelection(Math.min(i11, editText.length()));
                    return;
                }
            default:
                AiAssistSmartSelectActivity aiAssistSmartSelectActivity = (AiAssistSmartSelectActivity) this.f28772d;
                int i12 = this.f28770b;
                boolean z11 = this.f28771c;
                if (aiAssistSmartSelectActivity.isFinishing() || aiAssistSmartSelectActivity.isDestroyed() || i12 != aiAssistSmartSelectActivity.f10349P2) {
                    return;
                }
                LiveScrollWindow liveScrollWindow = aiAssistSmartSelectActivity.f10335I2;
                if (liveScrollWindow != null) {
                    AbstractActivityC0464l0 abstractActivityC0464l0 = liveScrollWindow.f11430a;
                    if (liveScrollWindow.m5843m() && !abstractActivityC0464l0.isFinishing() && !abstractActivityC0464l0.isDestroyed()) {
                        liveScrollWindow.m5850t(true);
                    }
                }
                aiAssistSmartSelectActivity.f10347O2 = true;
                int i13 = aiAssistSmartSelectActivity.f10349P2;
                if (!z11 && !aiAssistSmartSelectActivity.f10351Q2 && aiAssistSmartSelectActivity.f10383g3 != null) {
                    aiAssistSmartSelectActivity.f10412x2.mo6511c("live scroll cancelled without moving, keeping the previous capture", new Object[0]);
                    aiAssistSmartSelectActivity.m5607Y(false);
                    aiAssistSmartSelectActivity.m5606X();
                    aiAssistSmartSelectActivity.m5588E(i13);
                    return;
                }
                ScreenStabilizer screenStabilizer = aiAssistSmartSelectActivity.f10345N2;
                if (screenStabilizer != null) {
                    screenStabilizer.m5858b(aiAssistSmartSelectActivity.getApplicationContext(), new C11453e(i13, aiAssistSmartSelectActivity), new C11453e(aiAssistSmartSelectActivity, i13, 1));
                    return;
                } else {
                    AbstractC6405j.m14283k("screenStabilizer");
                    throw null;
                }
        }
    }

    public /* synthetic */ RunnableC6587e0(C6589f0 c6589f0, boolean z9, int i11) {
        this.f28772d = c6589f0;
        this.f28771c = z9;
        this.f28770b = i11;
    }
}
