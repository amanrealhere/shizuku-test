package p459tb;

import p421rb.C8940a;
import p475ub.C10358s;
import p475ub.InterfaceC10359t;

/* JADX INFO: renamed from: tb.c */
/* JADX INFO: loaded from: classes.dex */
public final class C9785c extends C8940a {

    @InterfaceC10359t("aud")
    private Object audience;

    @InterfaceC10359t("exp")
    private Long expirationTimeSeconds;

    @InterfaceC10359t("iat")
    private Long issuedAtTimeSeconds;

    @InterfaceC10359t("iss")
    private String issuer;

    @InterfaceC10359t("jti")
    private String jwtId;

    @InterfaceC10359t("nbf")
    private Long notBeforeTimeSeconds;

    @InterfaceC10359t("sub")
    private String subject;

    @InterfaceC10359t("typ")
    private String type;

    @Override // p421rb.C8940a, p475ub.C10358s
    /* JADX INFO: renamed from: a */
    public final C10358s clone() {
        return (C9785c) super.clone();
    }

    @Override // p421rb.C8940a, p475ub.C10358s
    /* JADX INFO: renamed from: c */
    public final void mo18237c(String str, Object obj) {
        super.mo18237c(obj, str);
    }

    @Override // p421rb.C8940a, p475ub.C10358s, java.util.AbstractMap
    public final Object clone() {
        return (C9785c) super.clone();
    }

    @Override // p421rb.C8940a
    /* JADX INFO: renamed from: d */
    public final C8940a clone() {
        return (C9785c) super.clone();
    }

    @Override // p421rb.C8940a
    /* JADX INFO: renamed from: e */
    public final C8940a mo18237c(Object obj, String str) {
        super.mo18237c(obj, str);
        return this;
    }

    /* JADX INFO: renamed from: f */
    public final Long m19022f() {
        return this.expirationTimeSeconds;
    }

    /* JADX INFO: renamed from: g */
    public final void m19023g(Object obj) {
        this.audience = obj;
    }

    /* JADX INFO: renamed from: i */
    public final void m19024i(Long l11) {
        this.expirationTimeSeconds = l11;
    }

    /* JADX INFO: renamed from: k */
    public final void m19025k(Long l11) {
        this.issuedAtTimeSeconds = l11;
    }

    /* JADX INFO: renamed from: m */
    public final void m19026m(String str) {
        this.issuer = str;
    }

    /* JADX INFO: renamed from: n */
    public final void m19027n(String str) {
        this.subject = str;
    }
}
