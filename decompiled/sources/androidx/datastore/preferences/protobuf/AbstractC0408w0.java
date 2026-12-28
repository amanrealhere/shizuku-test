package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.w0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0408w0 {

    /* JADX INFO: renamed from: a */
    public static final C0405v0 f1750a;

    /* JADX INFO: renamed from: b */
    public static final C0405v0 f1751b;

    static {
        C0342a1 c0342a1 = C0342a1.f1611c;
        C0405v0 c0405v0 = null;
        try {
            c0405v0 = (C0405v0) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f1750a = c0405v0;
        f1751b = new C0405v0();
    }
}
