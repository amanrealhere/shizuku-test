package p293lq;

/* JADX INFO: renamed from: lq.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C6833a {
    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof C6833a);
    }

    public final int hashCode() {
        return Short.hashCode((short) 1) + ((Short.hashCode((short) 1) + ((Short.hashCode((short) 16) + (Byte.hashCode((byte) 0) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "HpkeKeyConfig(mode=0, kemId=16, kdfId=1, aeadId=1)";
    }
}
