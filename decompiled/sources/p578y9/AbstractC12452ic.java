package p578y9;

import io.ktor.client.engine.cio.C5719g;
import io.ktor.utils.p222io.C5743c0;
import java.io.IOException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.ArrayList;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import p010a9.C0179d;
import p077ct.C3542c;
import p508vs.C10794i;
import p508vs.InterfaceC10798m;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9529c;
import ws.C11482j0;
import ws.C11484k0;

/* JADX INFO: renamed from: y9.ic */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12452ic {
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: a */
    public static final Object m21964a(C10794i c10794i, CoroutineContext coroutineContext, C0179d c0179d, AbstractC9529c abstractC9529c) throws IOException {
        C11482j0 c11482j0;
        if (abstractC9529c instanceof C11482j0) {
            c11482j0 = (C11482j0) abstractC9529c;
            int i11 = c11482j0.f44474s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c11482j0.f44474s = i11 - Integer.MIN_VALUE;
            } else {
                c11482j0 = new C11482j0(abstractC9529c);
            }
        } else {
            c11482j0 = new C11482j0(abstractC9529c);
        }
        C11482j0 c11482j1 = c11482j0;
        Object objM21948a = c11482j1.f44473f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c11482j1.f44474s;
        try {
            if (i12 == 0) {
                AbstractC11267qe.m20542b(objM21948a);
                InterfaceC10798m interfaceC10798m = c10794i.f43085a;
                C5743c0 c5743c0 = c10794i.f43086b;
                C5743c0 c5743c1 = c10794i.f43087c;
                c11482j1.f44472e = c10794i;
                c11482j1.f44474s = 1;
                objM21948a = AbstractC12434hc.m21948a(interfaceC10798m, c5743c0, c5743c1, c0179d, coroutineContext, c11482j1);
                if (objM21948a == enumC9174a) {
                    return enumC9174a;
                }
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c10794i = c11482j1.f44472e;
                AbstractC11267qe.m20542b(objM21948a);
            }
            return (InterfaceC10798m) objM21948a;
        } catch (Throwable th2) {
            c10794i.f43086b.mo13305b(th2);
            c10794i.f43087c.mo13305b(th2);
            c10794i.f43085a.close();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final Object m21965b(C10794i c10794i, CoroutineContext coroutineContext, C3542c c3542c, C5719g c5719g) throws NoSuchAlgorithmException, KeyStoreException {
        C11484k0 c11484k0 = new C11484k0();
        c3542c.invoke(c11484k0);
        SecureRandom secureRandom = new SecureRandom();
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        AbstractC6405j.m14275c(trustManagerFactory);
        trustManagerFactory.init((KeyStore) null);
        TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
        AbstractC6405j.m14275c(trustManagers);
        ArrayList arrayList = new ArrayList();
        for (TrustManager trustManager : trustManagers) {
            if (trustManager instanceof X509TrustManager) {
                arrayList.add(trustManager);
            }
        }
        return m21964a(c10794i, coroutineContext, new C0179d(secureRandom, c11484k0.f44480a, (X509TrustManager) AbstractC7332o.m15720H(arrayList), c11484k0.f44481b, c11484k0.f44482c), c5719g);
    }
}
