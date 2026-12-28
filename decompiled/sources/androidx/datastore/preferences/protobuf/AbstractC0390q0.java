package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.q0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0390q0 {

    /* JADX INFO: renamed from: a */
    public static final C0387p0 f1709a;

    /* JADX INFO: renamed from: b */
    public static final C0387p0 f1710b;

    static {
        C0342a1 c0342a1 = C0342a1.f1611c;
        C0387p0 c0387p0 = null;
        try {
            c0387p0 = (C0387p0) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f1709a = c0387p0;
        f1710b = new C0387p0();
    }
}
