package p474u9;

import p140f6.InterfaceC4622a;

/* JADX INFO: renamed from: u9.n8 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10207n8 {
    /* JADX INFO: renamed from: a */
    public static void m19474a(InterfaceC4622a interfaceC4622a, Object[] objArr) {
        if (objArr == null) {
            return;
        }
        int length = objArr.length;
        int i11 = 0;
        while (i11 < length) {
            Object obj = objArr[i11];
            i11++;
            if (obj == null) {
                interfaceC4622a.bindNull(i11);
            } else if (obj instanceof byte[]) {
                interfaceC4622a.bindBlob(i11, (byte[]) obj);
            } else if (obj instanceof Float) {
                interfaceC4622a.bindDouble(i11, ((Number) obj).floatValue());
            } else if (obj instanceof Double) {
                interfaceC4622a.bindDouble(i11, ((Number) obj).doubleValue());
            } else if (obj instanceof Long) {
                interfaceC4622a.bindLong(i11, ((Number) obj).longValue());
            } else if (obj instanceof Integer) {
                interfaceC4622a.bindLong(i11, ((Number) obj).intValue());
            } else if (obj instanceof Short) {
                interfaceC4622a.bindLong(i11, ((Number) obj).shortValue());
            } else if (obj instanceof Byte) {
                interfaceC4622a.bindLong(i11, ((Number) obj).byteValue());
            } else if (obj instanceof String) {
                interfaceC4622a.bindString(i11, (String) obj);
            } else {
                if (!(obj instanceof Boolean)) {
                    throw new IllegalArgumentException("Cannot bind " + obj + " at index " + i11 + " Supported types: Null, ByteArray, Float, Double, Long, Int, Short, Byte, String");
                }
                interfaceC4622a.bindLong(i11, ((Boolean) obj).booleanValue() ? 1L : 0L);
            }
        }
    }
}
