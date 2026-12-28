package com.sec.spac.core.data.local;

import cd.C1660l0;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import com.sec.spac.core.infra.transparency.inclusion.model.DsseConfig;
import com.sec.spac.core.infra.transparency.inclusion.model.DsseKey;
import com.sec.spac.core.infra.transparency.inclusion.model.RekorConfig;
import com.sec.spac.core.infra.transparency.inclusion.model.RekorKey;
import java.lang.reflect.Type;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import p099dq.AbstractC4012c;
import p115e8.C4208e;
import p578y9.AbstractC12362dc;
import p578y9.AbstractC12524md;
import p578y9.AbstractC12719xa;
import p610zc.C13109m;
import p610zc.C13112p;
import p610zc.C13113q;
import p610zc.C13114r;
import p610zc.C13115s;
import p610zc.InterfaceC13110n;
import p610zc.InterfaceC13116t;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0003\b\t\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004¨\u0006\u000b"}, m14256d2 = {"com/sec/spac/core/data/local/TufLocalDataSource$Companion", "", "", "TAG", "Ljava/lang/String;", "SDK_STORAGE_DIR", "TUF_STORAGE_DIR", "CONFIGURATION_FILE", "InstantTypeAdapter", "RekorConfigTypeAdapter", "DsseConfigTypeAdapter", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class TufLocalDataSource$Companion {

    @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m14256d2 = {"Lcom/sec/spac/core/data/local/TufLocalDataSource$Companion$DsseConfigTypeAdapter;", "Lzc/t;", "Lcom/sec/spac/core/infra/transparency/inclusion/model/DsseConfig;", "Lzc/n;", "<init>", "()V", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class DsseConfigTypeAdapter implements InterfaceC13116t, InterfaceC13110n {
        public static final DsseConfigTypeAdapter INSTANCE = new DsseConfigTypeAdapter();

        private DsseConfigTypeAdapter() {
        }

        @Override // p610zc.InterfaceC13116t
        /* JADX INFO: renamed from: a */
        public final JsonElement mo10034a(Object obj, Type typeOfSrc, C4208e context) {
            DsseConfig src = (DsseConfig) obj;
            AbstractC6405j.m14278f(src, "src");
            AbstractC6405j.m14278f(typeOfSrc, "typeOfSrc");
            AbstractC6405j.m14278f(context, "context");
            C13113q c13113q = new C13113q();
            C13109m c13109m = new C13109m();
            for (DsseKey dsseKey : src.getKeys()) {
                C13113q c13113q2 = new C13113q();
                c13113q2.m22593y("publicKey", dsseKey.getPublicKey());
                c13113q2.m22593y("algorithm", dsseKey.getAlgorithm());
                Instant validFrom = dsseKey.getValidFrom();
                if (validFrom != null) {
                    c13113q2.m22590v("validFrom", ((C1660l0) context.f21324b).f6645c.m22580m(validFrom));
                }
                c13109m.m22584v(c13113q2);
            }
            c13113q.m22590v("keys", c13109m);
            return c13113q;
        }

        @Override // p610zc.InterfaceC13110n
        public final Object deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) {
            C13113q c13113qM3825q;
            String strM21886a;
            String strM21886a2;
            Instant instant;
            AbstractC6405j.m14278f(json, "json");
            AbstractC6405j.m14278f(typeOfT, "typeOfT");
            AbstractC6405j.m14278f(context, "context");
            C13113q c13113qM3825q2 = json.m3825q();
            JsonElement jsonElementM22587A = c13113qM3825q2.m22587A("keys");
            Instant instant2 = null;
            if (jsonElementM22587A != null && (jsonElementM22587A instanceof C13109m)) {
                ArrayList arrayList = new ArrayList();
                Iterator it = jsonElementM22587A.m3824m().f48316a.iterator();
                AbstractC6405j.m14277e(it, "iterator(...)");
                while (it.hasNext()) {
                    JsonElement jsonElement = (JsonElement) it.next();
                    jsonElement.getClass();
                    if ((jsonElement instanceof C13113q) && (strM21886a = AbstractC12362dc.m21886a((c13113qM3825q = jsonElement.m3825q()), "publicKey")) != null && (strM21886a2 = AbstractC12362dc.m21886a(c13113qM3825q, "algorithm")) != null) {
                        JsonElement jsonElementM22587A2 = c13113qM3825q.m22587A("validFrom");
                        if (jsonElementM22587A2 == null || (jsonElementM22587A2 instanceof C13112p)) {
                            jsonElementM22587A2 = null;
                        }
                        if (jsonElementM22587A2 != null) {
                            try {
                                instant = (Instant) context.mo3817k(jsonElementM22587A2, Instant.class);
                            } catch (Exception unused) {
                            }
                        } else {
                            instant = null;
                        }
                        arrayList.add(new DsseKey(strM21886a, strM21886a2, instant));
                    }
                }
                if (!arrayList.isEmpty()) {
                    return new DsseConfig(arrayList);
                }
            }
            String strM21886a3 = AbstractC12362dc.m21886a(c13113qM3825q2, "dssePublicKey");
            if (strM21886a3 == null) {
                throw new C13114r("DsseConfig missing keys or dssePublicKey");
            }
            String strM21886a4 = AbstractC12362dc.m21886a(c13113qM3825q2, "dssePublicKeyAlgo");
            if (strM21886a4 == null) {
                throw new C13114r("DsseConfig missing keys or dssePublicKeyAlgo");
            }
            JsonElement jsonElementM22587A3 = c13113qM3825q2.m22587A("validFrom");
            if (jsonElementM22587A3 != null) {
                if (jsonElementM22587A3 instanceof C13112p) {
                    jsonElementM22587A3 = null;
                }
                if (jsonElementM22587A3 != null) {
                    instant2 = (Instant) context.mo3817k(jsonElementM22587A3, Instant.class);
                }
            }
            return new DsseConfig(AbstractC7333p.m15779i(new DsseKey(strM21886a3, strM21886a4, instant2)));
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m14256d2 = {"Lcom/sec/spac/core/data/local/TufLocalDataSource$Companion$InstantTypeAdapter;", "Lzc/t;", "Ljava/time/Instant;", "Lzc/n;", "<init>", "()V", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class InstantTypeAdapter implements InterfaceC13116t, InterfaceC13110n {
        public static final InstantTypeAdapter INSTANCE = new InstantTypeAdapter();

        private InstantTypeAdapter() {
        }

        @Override // p610zc.InterfaceC13116t
        /* JADX INFO: renamed from: a */
        public final JsonElement mo10034a(Object obj, Type typeOfSrc, C4208e context) {
            Instant src = (Instant) obj;
            AbstractC6405j.m14278f(src, "src");
            AbstractC6405j.m14278f(typeOfSrc, "typeOfSrc");
            AbstractC6405j.m14278f(context, "context");
            return new C13115s(src.toString());
        }

        @Override // p610zc.InterfaceC13110n
        public final Object deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) {
            AbstractC6405j.m14278f(json, "json");
            AbstractC6405j.m14278f(typeOfT, "typeOfT");
            AbstractC6405j.m14278f(context, "context");
            Instant instant = Instant.parse(json.mo3828t());
            AbstractC6405j.m14277e(instant, "parse(...)");
            return instant;
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m14256d2 = {"Lcom/sec/spac/core/data/local/TufLocalDataSource$Companion$RekorConfigTypeAdapter;", "Lzc/t;", "Lcom/sec/spac/core/infra/transparency/inclusion/model/RekorConfig;", "Lzc/n;", "<init>", "()V", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class RekorConfigTypeAdapter implements InterfaceC13116t, InterfaceC13110n {
        public static final RekorConfigTypeAdapter INSTANCE = new RekorConfigTypeAdapter();

        private RekorConfigTypeAdapter() {
        }

        /* JADX INFO: renamed from: b */
        public static void m10035b(String str) {
            for (int i11 = 0; i11 < str.length(); i11++) {
                char cCharAt = str.charAt(i11);
                if (cCharAt == '+' || AbstractC12524md.m22042c(cCharAt) || Character.isISOControl(cCharAt)) {
                    throw new C13114r("RekorConfig origin must not contain whitespace, control characters, or '+'");
                }
            }
        }

        @Override // p610zc.InterfaceC13116t
        /* JADX INFO: renamed from: a */
        public final JsonElement mo10034a(Object obj, Type typeOfSrc, C4208e context) {
            RekorConfig src = (RekorConfig) obj;
            AbstractC6405j.m14278f(src, "src");
            AbstractC6405j.m14278f(typeOfSrc, "typeOfSrc");
            AbstractC6405j.m14278f(context, "context");
            C13113q c13113q = new C13113q();
            C13109m c13109m = new C13109m();
            for (RekorKey rekorKey : src.getKeys()) {
                C13113q c13113q2 = new C13113q();
                c13113q2.m22593y("rekorVk", rekorKey.getRekorVk());
                c13113q2.m22593y("rekorVkAlgo", rekorKey.getRekorVkAlgo());
                c13113q2.m22593y("origin", rekorKey.getOrigin());
                Instant validFrom = rekorKey.getValidFrom();
                if (validFrom != null) {
                    c13113q2.m22590v("validFrom", ((C1660l0) context.f21324b).f6645c.m22580m(validFrom));
                }
                c13109m.m22584v(c13113q2);
            }
            c13113q.m22590v("keys", c13109m);
            return c13113q;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0078  */
        @Override // p610zc.InterfaceC13110n
        public final Object deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) {
            Instant instant;
            AbstractC6405j.m14278f(json, "json");
            AbstractC6405j.m14278f(typeOfT, "typeOfT");
            AbstractC6405j.m14278f(context, "context");
            C13113q c13113qM3825q = json.m3825q();
            Instant instant2 = null;
            if (!c13113qM3825q.f48318a.containsKey("keys")) {
                String strM21886a = AbstractC12362dc.m21886a(c13113qM3825q, "rekorVk");
                if (strM21886a == null) {
                    throw new C13114r("RekorConfig missing keys or rekorVk");
                }
                String strM21886a2 = AbstractC12362dc.m21886a(c13113qM3825q, "rekorVkAlgo");
                if (strM21886a2 == null) {
                    throw new C13114r("RekorConfig missing keys or rekorVkAlgo");
                }
                String strM21886a3 = AbstractC12362dc.m21886a(c13113qM3825q, "origin");
                String strM21886a4 = AbstractC12362dc.m21886a(c13113qM3825q, "rekorUrl");
                if (strM21886a3 == null && strM21886a4 == null) {
                    AbstractC4012c.m11454f("TufLocalDataSource", "Persisted RekorConfig missing origin; using rekor-server", null);
                }
                try {
                    String strM22232b = AbstractC12719xa.m22232b(strM21886a3, strM21886a4);
                    m10035b(strM22232b);
                    JsonElement jsonElementM22587A = c13113qM3825q.m22587A("validFrom");
                    if (jsonElementM22587A != null) {
                        if (jsonElementM22587A instanceof C13112p) {
                            jsonElementM22587A = null;
                        }
                        if (jsonElementM22587A != null) {
                            instant2 = (Instant) context.mo3817k(jsonElementM22587A, Instant.class);
                        }
                    }
                    return new RekorConfig(AbstractC7333p.m15779i(new RekorKey(strM21886a, strM21886a2, strM22232b, instant2)));
                } catch (Exception e2) {
                    throw new C13114r("RekorConfig invalid legacy rekorUrl", e2);
                }
            }
            C13109m c13109mM22588B = c13113qM3825q.m22588B("keys");
            ArrayList arrayList = new ArrayList();
            Iterator it = c13109mM22588B.f48316a.iterator();
            AbstractC6405j.m14277e(it, "iterator(...)");
            while (it.hasNext()) {
                C13113q c13113qM3825q2 = ((JsonElement) it.next()).m3825q();
                String strM21886a5 = AbstractC12362dc.m21886a(c13113qM3825q2, "rekorVk");
                if (strM21886a5 == null) {
                    throw new C13114r("RekorConfig missing rekorVk");
                }
                String strM21886a6 = AbstractC12362dc.m21886a(c13113qM3825q2, "rekorVkAlgo");
                if (strM21886a6 == null) {
                    throw new C13114r("RekorConfig missing rekorVkAlgo");
                }
                String strM21886a7 = AbstractC12362dc.m21886a(c13113qM3825q2, "origin");
                if (strM21886a7 == null) {
                    strM21886a7 = RekorConfig.DEFAULT_ORIGIN;
                }
                m10035b(strM21886a7);
                JsonElement jsonElementM22587A2 = c13113qM3825q2.m22587A("validFrom");
                if (jsonElementM22587A2 == null) {
                    instant = null;
                } else {
                    if (jsonElementM22587A2 instanceof C13112p) {
                        jsonElementM22587A2 = null;
                    }
                    if (jsonElementM22587A2 != null) {
                        instant = (Instant) context.mo3817k(jsonElementM22587A2, Instant.class);
                    } else {
                        instant = null;
                    }
                }
                arrayList.add(new RekorKey(strM21886a5, strM21886a6, strM21886a7, instant));
            }
            if (arrayList.isEmpty()) {
                throw new C13114r("RekorConfig keys array must not be empty");
            }
            return new RekorConfig(arrayList);
        }
    }
}
