package com.samsung.android.app.smartcapture.aiassist.setting;

import af.DialogInterfaceOnDismissListenerC0250h;
import af.ViewOnClickListenerC0248f;
import android.os.Bundle;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import com.samsung.android.app.smartcapture.R;
import kotlin.Metadata;
import p005a4.C0099k;
import p228j.AbstractActivityC5956p;
import p228j.C5936f;
import p228j.DialogInterfaceC5952n;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/setting/FirstTimeUseAiSelectActivity;", "Lj/p;", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public class FirstTimeUseAiSelectActivity extends AbstractActivityC5956p {

    /* JADX INFO: renamed from: u2 */
    public static final /* synthetic */ int f12232u2 = 0;

    /* JADX INFO: renamed from: s2 */
    public DialogInterfaceC5952n f12233s2;

    /* JADX INFO: renamed from: t2 */
    public final int f12234t2 = R.layout.ai_select_ftu_dialog;

    /* JADX INFO: renamed from: D, reason: from getter */
    public int getF12234t2() {
        return this.f12234t2;
    }

    /* JADX INFO: renamed from: E */
    public void mo6046E() {
        C0099k c0099k = new C0099k(this);
        ((C5936f) c0099k.f268c).f26609p = getLayoutInflater().inflate(getF12234t2(), (ViewGroup) null);
        DialogInterfaceC5952n dialogInterfaceC5952nM322s = c0099k.m322s();
        dialogInterfaceC5952nM322s.show();
        dialogInterfaceC5952nM322s.setOnDismissListener(new DialogInterfaceOnDismissListenerC0250h(2, this));
        ImageView imageView = (ImageView) dialogInterfaceC5952nM322s.findViewById(R.id.ftu_close_button);
        if (imageView != null) {
            imageView.setOnClickListener(new ViewOnClickListenerC0248f(3, this));
        }
        Window window = dialogInterfaceC5952nM322s.getWindow();
        if (window != null) {
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            layoutParams.copyFrom(window.getAttributes());
            layoutParams.gravity = 17;
            layoutParams.width = getResources().getDimensionPixelSize(R.dimen.ftu_dialog_width);
            layoutParams.height = -2;
            window.setAttributes(layoutParams);
        }
        this.f12233s2 = dialogInterfaceC5952nM322s;
    }

    @Override // androidx.fragment.app.AbstractActivityC0464l0, p039c.AbstractActivityC1250l, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setFlags(512, 512);
        mo6046E();
    }

    @Override // p228j.AbstractActivityC5956p, androidx.fragment.app.AbstractActivityC0464l0, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        DialogInterfaceC5952n dialogInterfaceC5952n = this.f12233s2;
        if (dialogInterfaceC5952n != null) {
            dialogInterfaceC5952n.dismiss();
        }
    }

    @Override // p228j.AbstractActivityC5956p, androidx.fragment.app.AbstractActivityC0464l0, android.app.Activity
    public final void onStop() {
        super.onStop();
        DialogInterfaceC5952n dialogInterfaceC5952n = this.f12233s2;
        if (dialogInterfaceC5952n != null) {
            dialogInterfaceC5952n.dismiss();
        }
    }
}
