package p606z6;

import com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.BasicCapsuleCreator;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.dialog.BarcodeDialogListener;
import java.time.LocalTime;
import p602z2.C12972h;
import p602z2.InterfaceC12973i;

/* JADX INFO: renamed from: z6.s */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C13060s implements InterfaceC12973i, BarcodeDialogListener {
    @Override // p602z2.InterfaceC12973i
    /* JADX INFO: renamed from: c */
    public Object mo2799c(C12972h c12972h) {
        c12972h.m22515b(new IllegalStateException("Expedited WorkRequests require a ListenableWorker to provide an implementation for`getForegroundInfoAsync()`"));
        return "default failing getForegroundInfoAsync";
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.dialog.BarcodeDialogListener
    public void onDismiss() {
        LocalTime localTime = BasicCapsuleCreator.f10918l;
    }
}
