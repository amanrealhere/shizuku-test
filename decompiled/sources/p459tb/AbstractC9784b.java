package p459tb;

import p421rb.C8940a;
import p475ub.InterfaceC10359t;

/* JADX INFO: renamed from: tb.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9784b extends C8940a {

    @InterfaceC10359t("cty")
    private String contentType;

    @InterfaceC10359t("typ")
    private String type;

    /* JADX INFO: renamed from: f */
    public final AbstractC9784b m19019f() {
        return (AbstractC9784b) super.clone();
    }

    /* JADX INFO: renamed from: g */
    public final void m19020g(Object obj, String str) {
        super.mo18237c(obj, str);
    }

    /* JADX INFO: renamed from: i */
    public final void m19021i() {
        this.type = "JWT";
    }
}
