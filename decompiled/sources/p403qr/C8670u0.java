package p403qr;

import io.grpc.okhttp.OkHttpChannelProvider;
import java.util.Comparator;

/* JADX INFO: renamed from: qr.u0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8670u0 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i11;
        AbstractC8667t0 abstractC8667t0 = (AbstractC8667t0) obj2;
        ((OkHttpChannelProvider) ((AbstractC8667t0) obj)).getClass();
        int i12 = 3;
        try {
            Class.forName("android.app.Application", false, OkHttpChannelProvider.class.getClassLoader());
            i11 = 8;
        } catch (Exception unused) {
            i11 = 3;
        }
        ((OkHttpChannelProvider) abstractC8667t0).getClass();
        try {
            Class.forName("android.app.Application", false, OkHttpChannelProvider.class.getClassLoader());
            i12 = 8;
        } catch (Exception unused2) {
        }
        return i11 - i12;
    }
}
