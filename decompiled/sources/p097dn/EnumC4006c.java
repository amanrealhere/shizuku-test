package p097dn;

/* JADX INFO: renamed from: dn.c */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC4006c {
    DELETE_APP_DATA("com.sec.android.diagmonagent.sa.terms.DELETE_APP_DATA"),
    DELETE_SENSITIVE_APP_DATA("com.sec.android.diagmonagent.sa.terms.DELETE_SENSITIVE_APP_DATA"),
    SEND_PREVIOUS_REGISTRATION_INFO("None");

    private final String action;

    EnumC4006c(String str) {
        this.action = str;
    }

    /* JADX INFO: renamed from: a */
    public final String m11446a() {
        return this.action;
    }
}
