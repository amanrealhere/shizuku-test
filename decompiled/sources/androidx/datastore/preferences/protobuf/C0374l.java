package androidx.datastore.preferences.protobuf;

import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.scs.p071ai.downloader.ModelDownloader;
import java.io.File;
import java.io.IOException;
import java.util.Locale;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.l */
/* JADX INFO: loaded from: classes.dex */
public class C0374l extends IOException {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f1686a = 0;

    public /* synthetic */ C0374l(IndexOutOfBoundsException indexOutOfBoundsException) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.", indexOutOfBoundsException);
    }

    public C0374l(File file, File file2, String str) {
        StringBuilder sb2 = new StringBuilder(file.toString());
        if (file2 != null) {
            sb2.append(" -> " + file2);
        }
        sb2.append(": ".concat(str));
        String string = sb2.toString();
        AbstractC6405j.m14277e(string, "toString(...)");
        super(string);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0374l(String message, int i11) {
        super(message, null);
        AbstractC6405j.m14278f(message, "message");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0374l(String str, Long l11) {
        StringBuilder sbM8501r = AbstractC2834b.m8501r("Request timeout has expired [url=", str, ", request_timeout=");
        sbM8501r.append(l11 == null ? ModelDownloader.MODEL_FEATURE_UNKNOWN : l11);
        sbM8501r.append(" ms]");
        super(sbM8501r.toString());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0374l(int i11, int i12, int i13, IndexOutOfBoundsException indexOutOfBoundsException) {
        Locale locale = Locale.US;
        StringBuilder sbM169u = AbstractC0073a.m169u(i11, "Pos: ", ", limit: ");
        sbM169u.append(i12);
        sbM169u.append(", len: ");
        sbM169u.append(i13);
        super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(sbM169u.toString()), indexOutOfBoundsException);
    }

    public C0374l(String str, IndexOutOfBoundsException indexOutOfBoundsException) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(str), indexOutOfBoundsException);
    }
}
