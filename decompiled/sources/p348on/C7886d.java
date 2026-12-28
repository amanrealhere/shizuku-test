package p348on;

import ad.InterfaceC0241b;
import com.samsung.android.scloud.lib.platform.api.ScpmApiContract;
import java.util.Locale;

/* JADX INFO: renamed from: on.d */
/* JADX INFO: loaded from: classes2.dex */
public class C7886d extends Exception {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f32798c = 0;

    /* JADX INFO: renamed from: a */
    @InterfaceC0241b(ScpmApiContract.Key.RCODE)
    public int f32799a;

    /* JADX INFO: renamed from: b */
    @InterfaceC0241b(ScpmApiContract.Key.RMSG)
    public String f32800b;

    public C7886d(int i11, String str, Throwable th2) {
        super(str, th2);
        this.f32799a = i11;
        this.f32800b = str;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        Locale locale = Locale.US;
        return "[rcode] " + this.f32799a + ", [rmsg]: " + this.f32800b;
    }

    public C7886d(int i11, String str) {
        super(str);
        this.f32799a = i11;
        this.f32800b = str;
    }
}
