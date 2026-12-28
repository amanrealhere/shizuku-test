package io.grpc.internal;

import p403qr.AbstractC8641k1;

/* JADX INFO: loaded from: classes2.dex */
public final class DnsNameResolverProvider extends AbstractC8641k1 {

    /* JADX INFO: renamed from: a */
    public static final boolean f25850a;

    static {
        boolean z9 = false;
        try {
            Class.forName("android.app.Application", false, DnsNameResolverProvider.class.getClassLoader());
            z9 = true;
        } catch (Exception unused) {
        }
        f25850a = z9;
    }
}
