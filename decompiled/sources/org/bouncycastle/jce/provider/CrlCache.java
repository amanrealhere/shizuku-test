package org.bouncycastle.jce.provider;

import b50.AbstractC1068h;
import b50.InterfaceC1069i;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.net.URI;
import java.net.URLConnection;
import java.security.cert.CRL;
import java.security.cert.CRLException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509CRL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import javax.naming.NamingException;
import javax.naming.directory.InitialDirContext;
import y10.InterfaceC12235h;

/* JADX INFO: loaded from: classes2.dex */
class CrlCache {

    /* JADX INFO: renamed from: a */
    public static final Map f33750a = Collections.synchronizedMap(new WeakHashMap());

    public static final class CacheEntry {

        /* JADX INFO: renamed from: a */
        public final WeakReference f33751a;

        /* JADX INFO: renamed from: b */
        public final long f33752b = System.currentTimeMillis();

        public CacheEntry(InterfaceC12235h interfaceC12235h) {
            this.f33751a = new WeakReference(interfaceC12235h);
        }
    }

    public static class LocalCRLStore<T extends CRL> implements InterfaceC12235h, Iterable {

        /* JADX INFO: renamed from: a */
        public ArrayList f33753a;

        /* JADX INFO: renamed from: e */
        public final ArrayList m16957e(InterfaceC1069i interfaceC1069i) {
            ArrayList<CRL> arrayList = this.f33753a;
            if (interfaceC1069i == null) {
                return new ArrayList(arrayList);
            }
            ArrayList arrayList2 = new ArrayList();
            for (CRL crl : arrayList) {
                if (interfaceC1069i.mo2672y(crl)) {
                    arrayList2.add(crl);
                }
            }
            return arrayList2;
        }

        @Override // java.lang.Iterable
        public final Iterator iterator() {
            return m16957e(null).iterator();
        }
    }

    /* JADX INFO: renamed from: a */
    public static synchronized InterfaceC12235h m16955a(CertificateFactory certificateFactory, Date date, URI uri) {
        Collection<? extends CRL> collectionGenerateCRLs;
        try {
            CacheEntry cacheEntry = (CacheEntry) f33750a.get(uri);
            InterfaceC12235h interfaceC12235h = cacheEntry != null ? (InterfaceC12235h) cacheEntry.f33751a.get() : null;
            if (interfaceC12235h != null) {
                boolean z9 = false;
                int iM2667a = AbstractC1068h.m2667a(0, "org.bouncycastle.x509.crl_cache_ttl");
                boolean z11 = true;
                if (iM2667a > 0 && System.currentTimeMillis() - cacheEntry.f33752b > ((long) iM2667a) * 1000) {
                    z9 = true;
                }
                if (!z9) {
                    Iterator it = ((LocalCRLStore) interfaceC12235h).m16957e(null).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z11 = z9;
                            break;
                        }
                        Date nextUpdate = ((X509CRL) it.next()).getNextUpdate();
                        if (nextUpdate != null && nextUpdate.before(date)) {
                            break;
                        }
                    }
                } else {
                    z11 = z9;
                    break;
                }
                if (!z11) {
                    return interfaceC12235h;
                }
                f33750a.remove(uri);
            }
            if (uri.getScheme().equals("ldap")) {
                collectionGenerateCRLs = m16956b(certificateFactory, uri);
            } else {
                URLConnection uRLConnectionOpenConnection = uri.toURL().openConnection();
                uRLConnectionOpenConnection.setConnectTimeout(15000);
                uRLConnectionOpenConnection.setReadTimeout(15000);
                InputStream inputStream = uRLConnectionOpenConnection.getInputStream();
                collectionGenerateCRLs = certificateFactory.generateCRLs(inputStream);
                inputStream.close();
            }
            ArrayList arrayList = new ArrayList(collectionGenerateCRLs);
            LocalCRLStore localCRLStore = new LocalCRLStore();
            localCRLStore.f33753a = new ArrayList(new ArrayList(arrayList));
            f33750a.put(uri, new CacheEntry(localCRLStore));
            return localCRLStore;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public static Collection m16956b(CertificateFactory certificateFactory, URI uri) throws CRLException {
        Hashtable hashtable = new Hashtable();
        hashtable.put("java.naming.factory.initial", "com.sun.jndi.ldap.LdapCtxFactory");
        hashtable.put("java.naming.provider.url", uri.toString());
        try {
            byte[] bArr = (byte[]) new InitialDirContext(hashtable).getAttributes("").get("certificateRevocationList;binary").get();
            if (bArr != null && bArr.length != 0) {
                return certificateFactory.generateCRLs(new ByteArrayInputStream(bArr));
            }
            throw new CRLException("no CRL returned from: " + uri);
        } catch (NamingException e2) {
            throw new CRLException("issue connecting to: " + uri.toString(), e2);
        }
    }
}
