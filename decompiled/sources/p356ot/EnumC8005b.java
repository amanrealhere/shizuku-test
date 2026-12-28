package p356ot;

import java.util.LinkedHashMap;
import java.util.Map;
import mu.AbstractC7315c0;

/* JADX INFO: renamed from: ot.b */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC8005b {
    NORMAL(1000),
    GOING_AWAY(1001),
    PROTOCOL_ERROR(1002),
    CANNOT_ACCEPT(1003),
    CLOSED_ABNORMALLY(1006),
    NOT_CONSISTENT(1007),
    VIOLATED_POLICY(1008),
    TOO_BIG(1009),
    NO_EXTENSION(1010),
    INTERNAL_ERROR(1011),
    SERVICE_RESTART(1012),
    TRY_AGAIN_LATER(1013);

    public static final C8003a Companion = new C8003a();
    public static final EnumC8005b UNEXPECTED_CONDITION;
    private static final Map<Short, EnumC8005b> byCodeMap;
    private final short code;

    static {
        EnumC8005b[] enumC8005bArrValues = values();
        int iM15647a = AbstractC7315c0.m15647a(enumC8005bArrValues.length);
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM15647a < 16 ? 16 : iM15647a);
        for (EnumC8005b enumC8005b : enumC8005bArrValues) {
            linkedHashMap.put(Short.valueOf(enumC8005b.code), enumC8005b);
        }
        byCodeMap = linkedHashMap;
        UNEXPECTED_CONDITION = INTERNAL_ERROR;
    }

    EnumC8005b(short s5) {
        this.code = s5;
    }

    /* JADX INFO: renamed from: b */
    public final short m17057b() {
        return this.code;
    }
}
