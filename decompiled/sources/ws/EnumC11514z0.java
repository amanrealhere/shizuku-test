package ws;

import com.arcsoft.libarccommon.parameters.ASVLOFFSCREEN;

/* JADX INFO: renamed from: ws.z0 */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC11514z0 {
    SSL3(768),
    TLS10(ASVLOFFSCREEN.ASVL_PAF_RGB32_B8G8R8),
    TLS11(ASVLOFFSCREEN.ASVL_PAF_RGB32_B8G8R8A8),
    TLS12(ASVLOFFSCREEN.ASVL_PAF_RGB32_R8G8B8);

    private final int code;
    public static final C11512y0 Companion = new C11512y0();
    private static final EnumC11514z0[] byOrdinal = values();

    EnumC11514z0(int i11) {
        this.code = i11;
    }

    /* JADX INFO: renamed from: b */
    public final int m20731b() {
        return this.code;
    }
}
