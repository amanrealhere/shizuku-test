package b50;

import java.security.PrivilegedAction;
import java.security.Security;

/* JADX INFO: renamed from: b50.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C1067g implements PrivilegedAction {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4805a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f4806b;

    public /* synthetic */ C1067g(String str, int i11) {
        this.f4805a = i11;
        this.f4806b = str;
    }

    @Override // java.security.PrivilegedAction
    public final Object run() {
        switch (this.f4805a) {
            case 0:
                return Security.getProperty(this.f4806b);
            case 1:
                return System.getProperty(this.f4806b);
            default:
                try {
                    return Class.forName(this.f4806b);
                } catch (Exception unused) {
                    return null;
                }
        }
    }
}
