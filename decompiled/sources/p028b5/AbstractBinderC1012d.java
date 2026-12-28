package p028b5;

import ac.AbstractC0220f;
import ac.C0216b;
import ac.C0218d;
import ac.C0231q;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import co.AbstractC1708a;
import java.util.Arrays;
import p084d5.AbstractC3933g;

/* JADX INFO: renamed from: b5.d */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC1012d extends Binder {
    static {
        if (AbstractC3933g.f20530a >= 30) {
            IBinder.getSuggestedMaxIpcSizeBytes();
        }
    }

    /* JADX INFO: renamed from: a */
    public static C0231q m2578a(IBinder iBinder) {
        int i11;
        if (iBinder instanceof AbstractBinderC1012d) {
            throw new ClassCastException();
        }
        C0216b c0216b = AbstractC0220f.f671b;
        AbstractC1708a.m3538b(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        int i12 = 0;
        int i13 = 0;
        int i14 = 1;
        while (i14 != 0) {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInt(i12);
                try {
                    iBinder.transact(1, parcelObtain, parcelObtain2, 0);
                    while (true) {
                        i11 = parcelObtain2.readInt();
                        if (i11 == 1) {
                            Bundle bundle = parcelObtain2.readBundle();
                            bundle.getClass();
                            int i15 = i13 + 1;
                            int iM512d = C0218d.m512d(objArrCopyOf.length, i15);
                            if (iM512d > objArrCopyOf.length) {
                                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iM512d);
                            }
                            objArrCopyOf[i13] = bundle;
                            i12++;
                            i13 = i15;
                        }
                    }
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    i14 = i11;
                } catch (RemoteException e2) {
                    throw new RuntimeException(e2);
                }
            } catch (Throwable th2) {
                parcelObtain2.recycle();
                parcelObtain.recycle();
                throw th2;
            }
        }
        return AbstractC0220f.m520q(i13, objArrCopyOf);
    }
}
