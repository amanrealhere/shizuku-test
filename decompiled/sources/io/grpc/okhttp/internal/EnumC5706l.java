package io.grpc.okhttp.internal;

import java.io.IOException;

/* JADX INFO: renamed from: io.grpc.okhttp.internal.l */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC5706l {
    HTTP_1_0("http/1.0"),
    HTTP_1_1("http/1.1"),
    SPDY_3("spdy/3.1"),
    HTTP_2("h2");

    private final String protocol;

    EnumC5706l(String str) {
        this.protocol = str;
    }

    /* JADX INFO: renamed from: a */
    public static EnumC5706l m13251a(String str) throws IOException {
        EnumC5706l enumC5706l = HTTP_1_0;
        if (str.equals(enumC5706l.protocol)) {
            return enumC5706l;
        }
        EnumC5706l enumC5706l2 = HTTP_1_1;
        if (str.equals(enumC5706l2.protocol)) {
            return enumC5706l2;
        }
        EnumC5706l enumC5706l3 = HTTP_2;
        if (str.equals(enumC5706l3.protocol)) {
            return enumC5706l3;
        }
        EnumC5706l enumC5706l4 = SPDY_3;
        if (str.equals(enumC5706l4.protocol)) {
            return enumC5706l4;
        }
        throw new IOException("Unexpected protocol: ".concat(str));
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.protocol;
    }
}
