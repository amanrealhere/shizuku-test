package p113e6;

/* JADX INFO: renamed from: e6.a */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC4197a extends AutoCloseable {
    /* JADX INFO: renamed from: H */
    String mo2055H(int i11);

    void bindBlob(int i11, byte[] bArr);

    void bindDouble(int i11, double d11);

    void bindLong(int i11, long j11);

    void bindNull(int i11);

    void clearBindings();

    byte[] getBlob(int i11);

    int getColumnCount();

    String getColumnName(int i11);

    long getLong(int i11);

    boolean isNull(int i11);

    void reset();

    boolean step();

    /* JADX INFO: renamed from: u */
    void mo2056u(int i11, String str);

    /* JADX INFO: renamed from: w */
    default boolean mo2057w() {
        return getLong(0) != 0;
    }
}
