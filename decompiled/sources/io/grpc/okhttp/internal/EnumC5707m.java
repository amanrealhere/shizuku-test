package io.grpc.okhttp.internal;

/* JADX INFO: renamed from: io.grpc.okhttp.internal.m */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC5707m {
    TLS_1_3("TLSv1.3"),
    TLS_1_2("TLSv1.2"),
    TLS_1_1("TLSv1.1"),
    TLS_1_0("TLSv1"),
    SSL_3_0("SSLv3");

    final String javaName;

    EnumC5707m(String str) {
        this.javaName = str;
    }
}
