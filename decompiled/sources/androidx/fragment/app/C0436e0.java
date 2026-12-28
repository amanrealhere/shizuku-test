package androidx.fragment.app;

import android.os.Parcel;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.Arrays;
import okhttp3.Response;
import p004a3.AbstractC0073a;
import r50.C8879o0;

/* JADX INFO: renamed from: androidx.fragment.app.e0 */
/* JADX INFO: loaded from: classes.dex */
public class C0436e0 extends RuntimeException {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1847a;

    public /* synthetic */ C0436e0(int i11) {
        this.f1847a = i11;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        switch (this.f1847a) {
            case 15:
                return "Chain of Causes for CompositeException In Order Received =>";
            default:
                return super.getMessage();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0436e0(int i11, String str, Throwable th2) {
        super(str, th2);
        this.f1847a = i11;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0436e0(String str, int i11) {
        super(str);
        this.f1847a = i11;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0436e0(Throwable th2, int i11) {
        super(th2);
        this.f1847a = i11;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0436e0(String str, Parcel parcel) {
        super(str + " Parcel: pos=" + parcel.dataPosition() + " size=" + parcel.dataSize());
        this.f1847a = 4;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0436e0(String str, String[] strArr, String[] strArr2) {
        this.f1847a = 9;
        StringBuilder sbM8501r = AbstractC2834b.m8501r("Could not find '", str, "'. Looked for: ");
        sbM8501r.append(Arrays.toString(strArr));
        sbM8501r.append(", but only found: ");
        super(AbstractC0073a.m167s(sbM8501r, Arrays.toString(strArr2), "."));
    }

    public C0436e0(C8879o0 c8879o0) {
        this.f1847a = 11;
        StringBuilder sb2 = new StringBuilder("HTTP ");
        Response response = c8879o0.f37021a;
        sb2.append(response.f32778d);
        sb2.append(" ");
        sb2.append(response.f32777c);
        super(sb2.toString());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0436e0() {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        this.f1847a = 14;
    }
}
