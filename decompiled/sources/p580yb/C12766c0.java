package p580yb;

import androidx.datastore.preferences.protobuf.C0374l;
import java.io.StringReader;
import p088d9.C3977g;
import p193hd.C5412a;
import p341ob.C7847k;
import p421rb.C8940a;
import sb.C9433d;

/* JADX INFO: renamed from: yb.c0 */
/* JADX INFO: loaded from: classes.dex */
public class C12766c0 extends C0374l {

    /* JADX INFO: renamed from: b */
    public final String f47215b;

    /* JADX INFO: renamed from: c */
    public final String f47216c;

    /* JADX INFO: renamed from: d */
    public final String f47217d;

    public C12766c0(String str, String str2, String str3) {
        str.getClass();
        this.f47215b = str;
        this.f47216c = str2;
        this.f47217d = str3;
    }

    /* JADX INFO: renamed from: a */
    public static C12766c0 m22273a(C7847k c7847k) {
        C3977g c3977g = AbstractC12764b0.f47207d;
        String str = c7847k.f32714b;
        c3977g.getClass();
        C8940a c8940a = (C8940a) new C9433d(c3977g, new C5412a(new StringReader(str))).m18244j();
        return new C12766c0((String) c8940a.get("error"), c8940a.containsKey("error_description") ? (String) c8940a.get("error_description") : null, c8940a.containsKey("error_uri") ? (String) c8940a.get("error_uri") : null);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        StringBuilder sb2 = new StringBuilder("Error code " + this.f47215b);
        String str = this.f47216c;
        if (str != null) {
            sb2.append(": ");
            sb2.append(str);
        }
        String str2 = this.f47217d;
        if (str2 != null) {
            sb2.append(" - ");
            sb2.append(str2);
        }
        return sb2.toString();
    }
}
