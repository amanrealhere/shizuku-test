package com.samsung.android.app.smartcapture.screenshot.lib;

import android.app.Notification;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public interface IScreenshotService extends IInterface {

    public static abstract class Stub extends Binder implements IScreenshotService {
        public Stub() {
            attachInterface(this, "com.samsung.android.app.smartcapture.screenshot.lib.IScreenshotService");
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public final boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) {
            if (i11 >= 1 && i11 <= 16777215) {
                parcel.enforceInterface("com.samsung.android.app.smartcapture.screenshot.lib.IScreenshotService");
            }
            switch (i11) {
                case 1:
                    boolean zMo7359n = mo7359n(parcel.readStrongBinder());
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo7359n ? 1 : 0);
                    return true;
                case 2:
                    boolean zMo7357d = mo7357d();
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo7357d ? 1 : 0);
                    return true;
                case 3:
                    mo7356E((Bundle) (parcel.readInt() != 0 ? Bundle.CREATOR.createFromParcel(parcel) : null), parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(1);
                    return true;
                case 4:
                    mo7358l(parcel.readLong(), parcel.readString(), (Bundle) (parcel.readInt() != 0 ? Bundle.CREATOR.createFromParcel(parcel) : null));
                    parcel2.writeNoException();
                    parcel2.writeInt(1);
                    return true;
                case 5:
                    mo7355D(parcel.readLong(), parcel.readString(), (Bundle) (parcel.readInt() != 0 ? Bundle.CREATOR.createFromParcel(parcel) : null));
                    parcel2.writeNoException();
                    parcel2.writeInt(1);
                    return true;
                case 6:
                    mo7361r(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(1);
                    return true;
                case 7:
                    mo7360o(parcel.readInt(), (Notification) (parcel.readInt() != 0 ? Notification.CREATOR.createFromParcel(parcel) : null));
                    parcel2.writeNoException();
                    parcel2.writeInt(1);
                    return true;
                case 8:
                    mo7362y(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(1);
                    return true;
                default:
                    return super.onTransact(i11, parcel, parcel2, i12);
            }
        }
    }

    /* JADX INFO: renamed from: D */
    void mo7355D(long j11, String str, Bundle bundle);

    /* JADX INFO: renamed from: E */
    void mo7356E(Bundle bundle, String str);

    /* JADX INFO: renamed from: d */
    boolean mo7357d();

    /* JADX INFO: renamed from: l */
    void mo7358l(long j11, String str, Bundle bundle);

    /* JADX INFO: renamed from: n */
    boolean mo7359n(IBinder iBinder);

    /* JADX INFO: renamed from: o */
    void mo7360o(int i11, Notification notification);

    /* JADX INFO: renamed from: r */
    void mo7361r(String str);

    /* JADX INFO: renamed from: y */
    void mo7362y(int i11);
}
