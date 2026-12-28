package az;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.Random;
import p081d2.C3799t0;
import p535wy.AbstractC11571b;
import p545x9.AbstractC11960z6;

/* JADX INFO: renamed from: az.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C0948c extends ThreadLocal {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4007a;

    public /* synthetic */ C0948c(int i11) {
        this.f4007a = i11;
    }

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        switch (this.f4007a) {
            case 0:
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
                simpleDateFormat.setLenient(false);
                simpleDateFormat.setTimeZone(AbstractC11571b.f44694e);
                return simpleDateFormat;
            case 1:
                Choreographer choreographer = Choreographer.getInstance();
                Looper looperMyLooper = Looper.myLooper();
                if (looperMyLooper == null) {
                    throw new IllegalStateException("no Looper on this thread");
                }
                C3799t0 c3799t0 = new C3799t0(choreographer, Handler.createAsync(looperMyLooper));
                return AbstractC11960z6.m21366c(c3799t0.f20273X, c3799t0);
            case 2:
                return new Random();
            case 3:
                return new PathMeasure();
            case 4:
                return new Path();
            case 5:
                return new Path();
            case 6:
                return new float[4];
            case 7:
                return 0L;
            default:
                return new char[SpenSettingSelectionInfo.FIND_TYPE_FORMULA];
        }
    }
}
