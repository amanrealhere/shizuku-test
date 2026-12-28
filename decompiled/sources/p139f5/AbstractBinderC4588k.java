package p139f5;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: renamed from: f5.k */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC4588k extends Binder implements InterfaceC4590l {
    /* JADX INFO: renamed from: m */
    public static InterfaceC4590l m12024m(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("androidx.media3.session.IMediaSessionService");
        if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC4590l)) {
            return (InterfaceC4590l) iInterfaceQueryLocalInterface;
        }
        C4586j c4586j = new C4586j();
        c4586j.f22574g = iBinder;
        return c4586j;
    }
}
