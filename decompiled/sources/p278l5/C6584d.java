package p278l5;

import android.os.Message;
import android.util.SparseArray;
import androidx.picker.widget.SeslDatePicker;
import java.util.Calendar;
import p006a5.HandlerC0111a;
import p368p6.InterfaceC8179e;

/* JADX INFO: renamed from: l5.d */
/* JADX INFO: loaded from: classes.dex */
public final class C6584d implements InterfaceC8179e {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SeslDatePicker f28763a;

    public C6584d(SeslDatePicker seslDatePicker) {
        this.f28763a = seslDatePicker;
    }

    @Override // p368p6.InterfaceC8179e
    /* JADX INFO: renamed from: a */
    public final void mo14193a(float f11, int i11) {
    }

    @Override // p368p6.InterfaceC8179e
    /* JADX INFO: renamed from: b */
    public final void mo14194b(int i11) {
    }

    @Override // p368p6.InterfaceC8179e
    /* JADX INFO: renamed from: c */
    public final void mo14195c(int i11) {
        SeslDatePicker seslDatePicker = this.f28763a;
        HandlerC0111a handlerC0111a = seslDatePicker.f2359i3;
        Calendar calendar = seslDatePicker.f2360j2;
        if (seslDatePicker.f2319H) {
            seslDatePicker.f2351e = false;
        }
        seslDatePicker.f2316E2 = i11;
        int minMonth = seslDatePicker.getMinMonth() + i11;
        int minYear = seslDatePicker.getMinYear() + (minMonth / 12);
        int i12 = minMonth % 12;
        int actualMaximum = seslDatePicker.f2337V1.get(5);
        boolean z9 = minYear != calendar.get(1);
        calendar.set(1, minYear);
        calendar.set(2, i12);
        calendar.set(5, 1);
        if (actualMaximum > calendar.getActualMaximum(5)) {
            actualMaximum = calendar.getActualMaximum(5);
        }
        calendar.set(5, actualMaximum);
        Message messageObtainMessage = handlerC0111a.obtainMessage();
        messageObtainMessage.what = 1000;
        messageObtainMessage.obj = Boolean.valueOf(z9);
        handlerC0111a.sendMessage(messageObtainMessage);
        Message messageObtainMessage2 = handlerC0111a.obtainMessage();
        messageObtainMessage2.what = 1001;
        handlerC0111a.sendMessage(messageObtainMessage2);
        SparseArray sparseArray = seslDatePicker.f2322J2.f28765c;
        if (sparseArray.get(i11) != null) {
            ((C6595i0) sparseArray.get(i11)).m14654a();
            ((C6595i0) sparseArray.get(i11)).setImportantForAccessibility(1);
        }
        if (i11 != 0) {
            int i13 = i11 - 1;
            if (sparseArray.get(i13) != null) {
                ((C6595i0) sparseArray.get(i13)).m14654a();
                ((C6595i0) sparseArray.get(i13)).setImportantForAccessibility(2);
            }
        }
        if (i11 != seslDatePicker.f2317F2 - 1) {
            int i14 = i11 + 1;
            if (sparseArray.get(i14) != null) {
                ((C6595i0) sparseArray.get(i14)).m14654a();
                ((C6595i0) sparseArray.get(i14)).setImportantForAccessibility(2);
            }
        }
    }
}
