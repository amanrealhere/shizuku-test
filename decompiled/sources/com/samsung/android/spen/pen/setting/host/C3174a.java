package com.samsung.android.spen.pen.setting.host;

import android.view.ViewGroup;
import android.widget.CompoundButton;

/* JADX INFO: renamed from: com.samsung.android.spen.pen.setting.host.a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3174a implements CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18634a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ViewGroup f18635b;

    public /* synthetic */ C3174a(ViewGroup viewGroup, int i11) {
        this.f18634a = i11;
        this.f18635b = viewGroup;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z9) {
        int i11 = this.f18634a;
        ViewGroup viewGroup = this.f18635b;
        switch (i11) {
            case 0:
                HostCheckBoxOverlayView.addBackend$lambda$1((HostCheckBoxOverlayView) viewGroup, compoundButton, z9);
                break;
            default:
                HostSwitchRowView._init_$lambda$8((HostSwitchRowView) viewGroup, compoundButton, z9);
                break;
        }
    }
}
