package p116e9;

import com.google.android.gms.common.api.Status;

/* JADX INFO: renamed from: e9.d */
/* JADX INFO: loaded from: classes.dex */
public class C4212d extends Exception {

    /* JADX INFO: renamed from: a */
    public final Status f21326a;

    /* JADX WARN: Illegal instructions before constructor call */
    public C4212d(Status status) {
        int i11 = status.f6823a;
        String str = status.f6824b;
        super(i11 + ": " + (str == null ? "" : str));
        this.f21326a = status;
    }
}
