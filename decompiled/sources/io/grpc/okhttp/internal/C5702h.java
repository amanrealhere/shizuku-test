package io.grpc.okhttp.internal;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.Provider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;

/* JADX INFO: renamed from: io.grpc.okhttp.internal.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C5702h extends C5705k {

    /* JADX INFO: renamed from: e */
    public final Method f25877e;

    /* JADX INFO: renamed from: f */
    public final Method f25878f;

    public C5702h(Provider provider, Method method, Method method2) {
        super(provider);
        this.f25877e = method;
        this.f25878f = method2;
    }

    @Override // io.grpc.okhttp.internal.C5705k
    /* JADX INFO: renamed from: c */
    public final void mo13247c(SSLSocket sSLSocket, String str, List list) {
        SSLParameters sSLParameters = sSLSocket.getSSLParameters();
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            EnumC5706l enumC5706l = (EnumC5706l) it.next();
            if (enumC5706l != EnumC5706l.HTTP_1_0) {
                arrayList.add(enumC5706l.toString());
            }
        }
        try {
            this.f25877e.invoke(sSLParameters, arrayList.toArray(new String[arrayList.size()]));
            sSLSocket.setSSLParameters(sSLParameters);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException(e2);
        } catch (InvocationTargetException e11) {
            throw new RuntimeException(e11);
        }
    }

    @Override // io.grpc.okhttp.internal.C5705k
    /* JADX INFO: renamed from: d */
    public final String mo13248d(SSLSocket sSLSocket) {
        try {
            return (String) this.f25878f.invoke(sSLSocket, null);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException(e2);
        } catch (InvocationTargetException e11) {
            throw new RuntimeException(e11);
        }
    }

    @Override // io.grpc.okhttp.internal.C5705k
    /* JADX INFO: renamed from: e */
    public final EnumC5704j mo13249e() {
        return EnumC5704j.ALPN_AND_NPN;
    }
}
