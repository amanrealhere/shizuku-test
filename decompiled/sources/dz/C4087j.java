package dz;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import p513vy.EnumC10856c0;
import p566xx.AbstractC12172v;

/* JADX INFO: renamed from: dz.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C4087j extends C4090m {

    /* JADX INFO: renamed from: c */
    public static final boolean f20983c;

    static {
        String property = System.getProperty("java.specification.version");
        Integer numM21695p = property != null ? AbstractC12172v.m21695p(property) : null;
        boolean z9 = false;
        if (numM21695p == null) {
            try {
                SSLSocket.class.getMethod("getApplicationProtocol", null);
                z9 = true;
            } catch (NoSuchMethodException unused) {
            }
        } else if (numM21695p.intValue() >= 9) {
            z9 = true;
        }
        f20983c = z9;
    }

    @Override // dz.C4090m
    /* JADX INFO: renamed from: d */
    public final void mo11520d(SSLSocket sSLSocket, String str, List protocols) {
        AbstractC6405j.m14278f(protocols, "protocols");
        SSLParameters sSLParameters = sSLSocket.getSSLParameters();
        ArrayList arrayList = new ArrayList();
        for (Object obj : protocols) {
            if (((EnumC10856c0) obj) != EnumC10856c0.HTTP_1_0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((EnumC10856c0) it.next()).toString());
        }
        sSLParameters.setApplicationProtocols((String[]) arrayList2.toArray(new String[0]));
        sSLSocket.setSSLParameters(sSLParameters);
    }

    @Override // dz.C4090m
    /* JADX INFO: renamed from: e */
    public final String mo11521e(SSLSocket sSLSocket) {
        try {
            String applicationProtocol = sSLSocket.getApplicationProtocol();
            if (applicationProtocol == null ? true : applicationProtocol.equals("")) {
                return null;
            }
            return applicationProtocol;
        } catch (UnsupportedOperationException unused) {
            return null;
        }
    }
}
