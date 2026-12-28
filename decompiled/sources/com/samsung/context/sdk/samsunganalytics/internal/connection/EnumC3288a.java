package com.samsung.context.sdk.samsunganalytics.internal.connection;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'DATA_DELETE' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: com.samsung.context.sdk.samsunganalytics.internal.connection.a */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC3288a {
    private static final /* synthetic */ EnumC3288a[] $VALUES;
    public static final EnumC3288a DATA_DELETE;
    public static final EnumC3288a GET_POLICY;
    public static final EnumC3288a SEND_BUFFERED_LOG;
    public static final EnumC3288a SEND_LOG;
    EnumC3289b directory;
    EnumC3290c domain;
    EnumC3291d method;

    static {
        EnumC3290c enumC3290c = EnumC3290c.REGISTRATION;
        EnumC3289b enumC3289b = EnumC3289b.DATA_DELETE;
        EnumC3291d enumC3291d = EnumC3291d.POST;
        EnumC3288a enumC3288a = new EnumC3288a("DATA_DELETE", 0, enumC3290c, enumC3289b, enumC3291d);
        DATA_DELETE = enumC3288a;
        EnumC3288a enumC3288a2 = new EnumC3288a("GET_POLICY", 1, EnumC3290c.POLICY, EnumC3289b.DEVICE_CONTROLLER_DIR, EnumC3291d.GET);
        GET_POLICY = enumC3288a2;
        EnumC3290c enumC3290c2 = EnumC3290c.DLS;
        EnumC3288a enumC3288a3 = new EnumC3288a("SEND_LOG", 2, enumC3290c2, EnumC3289b.DLS_DIR, enumC3291d);
        SEND_LOG = enumC3288a3;
        EnumC3288a enumC3288a4 = new EnumC3288a("SEND_BUFFERED_LOG", 3, enumC3290c2, EnumC3289b.DLS_DIR_BAT, enumC3291d);
        SEND_BUFFERED_LOG = enumC3288a4;
        $VALUES = new EnumC3288a[]{enumC3288a, enumC3288a2, enumC3288a3, enumC3288a4};
    }

    public EnumC3288a(String str, int i11, EnumC3290c enumC3290c, EnumC3289b enumC3289b, EnumC3291d enumC3291d) {
        super(str, i11);
        this.domain = enumC3290c;
        this.directory = enumC3289b;
        this.method = enumC3291d;
    }

    public static EnumC3288a valueOf(String str) {
        return (EnumC3288a) Enum.valueOf(EnumC3288a.class, str);
    }

    public static EnumC3288a[] values() {
        return (EnumC3288a[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final String m9999a() {
        return this.method.method;
    }

    /* JADX INFO: renamed from: b */
    public final String m10000b() {
        return this.domain.domain + this.directory.directory;
    }
}
