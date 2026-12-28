package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.i0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0366i0 {

    /* JADX INFO: renamed from: a */
    public static final C0363h0 f1668a;

    /* JADX INFO: renamed from: b */
    public static final C0363h0 f1669b;

    static {
        C0342a1 c0342a1 = C0342a1.f1611c;
        C0363h0 c0363h0 = null;
        try {
            c0363h0 = (C0363h0) Class.forName("androidx.datastore.preferences.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f1668a = c0363h0;
        f1669b = new C0363h0();
    }
}
