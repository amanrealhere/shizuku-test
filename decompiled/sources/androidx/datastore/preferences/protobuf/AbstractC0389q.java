package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.q */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0389q {

    /* JADX INFO: renamed from: a */
    public static final C0386p f1707a = new C0386p();

    /* JADX INFO: renamed from: b */
    public static final C0386p f1708b;

    static {
        C0342a1 c0342a1 = C0342a1.f1611c;
        C0386p c0386p = null;
        try {
            c0386p = (C0386p) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f1708b = c0386p;
    }
}
