package zm;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.protobuf.C1832g6;
import no.AbstractBinderC7571b;
import no.C7570a;
import no.InterfaceC7572c;
import p359ow.C8055d;
import p474u9.AbstractC10217o7;

/* JADX INFO: renamed from: zm.a */
/* JADX INFO: loaded from: classes2.dex */
public final class ServiceConnectionC13144a implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C8055d f48369a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1832g6 f48370b;

    public ServiceConnectionC13144a(C1832g6 c1832g6, C8055d c8055d) {
        this.f48370b = c1832g6;
        this.f48369a = c8055d;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        InterfaceC7572c interfaceC7572c;
        C1832g6 c1832g6 = this.f48370b;
        try {
            int i11 = AbstractBinderC7571b.f31671g;
            if (iBinder == null) {
                interfaceC7572c = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.sec.android.diagmonagent.sa.IDMAInterface");
                if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC7572c)) {
                    C7570a c7570a = new C7570a();
                    c7570a.f31670g = iBinder;
                    interfaceC7572c = c7570a;
                } else {
                    interfaceC7572c = (InterfaceC7572c) iInterfaceQueryLocalInterface;
                }
            }
            c1832g6.f7592d = interfaceC7572c;
            C7570a c7570a2 = (C7570a) interfaceC7572c;
            c7570a2.getClass();
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.sec.android.diagmonagent.sa.IDMAInterface");
                c7570a2.f31670g.transact(1, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                String string = parcelObtain2.readString();
                parcelObtain2.recycle();
                parcelObtain.recycle();
                if (string == null) {
                    c1832g6.m4050r();
                    c1832g6.f7589a = true;
                    AbstractC10217o7.m19476b("DMABinder", "Token failed");
                } else {
                    c1832g6.f7589a = false;
                    this.f48369a.onResult(string);
                    AbstractC10217o7.m19476b("DMABinder", "DMA connected");
                }
            } catch (Throwable th2) {
                parcelObtain2.recycle();
                parcelObtain.recycle();
                throw th2;
            }
        } catch (Exception e2) {
            c1832g6.m4050r();
            c1832g6.f7589a = true;
            AbstractC10217o7.m19482h("failed to connect binder" + e2.getMessage());
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f48370b.f7592d = null;
    }
}
