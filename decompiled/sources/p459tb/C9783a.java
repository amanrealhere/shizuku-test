package p459tb;

import java.util.ArrayList;
import java.util.List;
import p421rb.C8940a;
import p475ub.C10358s;
import p475ub.InterfaceC10359t;

/* JADX INFO: renamed from: tb.a */
/* JADX INFO: loaded from: classes.dex */
public final class C9783a extends AbstractC9784b {

    @InterfaceC10359t("alg")
    private String algorithm;

    @InterfaceC10359t("crit")
    private List<String> critical;

    @InterfaceC10359t("jwk")
    private String jwk;

    @InterfaceC10359t("jku")
    private String jwkUrl;

    @InterfaceC10359t("kid")
    private String keyId;

    @InterfaceC10359t("x5c")
    private ArrayList<String> x509Certificates;

    @InterfaceC10359t("x5t")
    private String x509Thumbprint;

    @InterfaceC10359t("x5u")
    private String x509Url;

    @Override // p421rb.C8940a, p475ub.C10358s
    /* JADX INFO: renamed from: a */
    public final C10358s clone() {
        return (C9783a) m19019f();
    }

    @Override // p421rb.C8940a, p475ub.C10358s
    /* JADX INFO: renamed from: c */
    public final void mo18237c(String str, Object obj) {
        m19020g(obj, str);
    }

    @Override // p421rb.C8940a, p475ub.C10358s, java.util.AbstractMap
    public final Object clone() {
        return (C9783a) m19019f();
    }

    @Override // p421rb.C8940a
    /* JADX INFO: renamed from: d */
    public final C8940a clone() {
        return (C9783a) m19019f();
    }

    @Override // p421rb.C8940a
    /* JADX INFO: renamed from: e */
    public final C8940a mo18237c(Object obj, String str) {
        m19020g(obj, str);
        return this;
    }

    /* JADX INFO: renamed from: k */
    public final void m19017k() {
        this.algorithm = "RS256";
    }

    /* JADX INFO: renamed from: m */
    public final void m19018m(String str) {
        this.keyId = str;
    }
}
