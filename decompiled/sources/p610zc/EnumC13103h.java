package p610zc;

import java.lang.reflect.Field;
import java.util.Locale;

/* JADX WARN: Enum visitor error
java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.nodes.MethodNode.getBasicBlocks()" is null
	at jadx.core.dex.visitors.EnumVisitor.searchEnumSuperCtrInsn(EnumVisitor.java:495)
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:473)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: zc.h */
/* JADX INFO: loaded from: classes.dex */
public abstract class EnumC13103h {
    private static final /* synthetic */ EnumC13103h[] $VALUES;
    public static final EnumC13103h IDENTITY;
    public static final EnumC13103h LOWER_CASE_WITH_DASHES;
    public static final EnumC13103h LOWER_CASE_WITH_DOTS;
    public static final EnumC13103h LOWER_CASE_WITH_UNDERSCORES;
    public static final EnumC13103h UPPER_CAMEL_CASE;
    public static final EnumC13103h UPPER_CAMEL_CASE_WITH_SPACES;
    public static final EnumC13103h UPPER_CASE_WITH_UNDERSCORES;

    static {
        EnumC13103h enumC13103h = new EnumC13103h() { // from class: zc.a
            @Override // p610zc.EnumC13103h
            /* JADX INFO: renamed from: b */
            public final String mo22562b(Field field) {
                return field.getName();
            }
        };
        IDENTITY = enumC13103h;
        EnumC13103h enumC13103h2 = new EnumC13103h() { // from class: zc.b
            @Override // p610zc.EnumC13103h
            /* JADX INFO: renamed from: b */
            public final String mo22562b(Field field) {
                return EnumC13103h.m22567c(field.getName());
            }
        };
        UPPER_CAMEL_CASE = enumC13103h2;
        EnumC13103h enumC13103h3 = new EnumC13103h() { // from class: zc.c
            @Override // p610zc.EnumC13103h
            /* JADX INFO: renamed from: b */
            public final String mo22562b(Field field) {
                return EnumC13103h.m22567c(EnumC13103h.m22566a(field.getName(), ' '));
            }
        };
        UPPER_CAMEL_CASE_WITH_SPACES = enumC13103h3;
        EnumC13103h enumC13103h4 = new EnumC13103h() { // from class: zc.d
            @Override // p610zc.EnumC13103h
            /* JADX INFO: renamed from: b */
            public final String mo22562b(Field field) {
                return EnumC13103h.m22566a(field.getName(), '_').toUpperCase(Locale.ENGLISH);
            }
        };
        UPPER_CASE_WITH_UNDERSCORES = enumC13103h4;
        EnumC13103h enumC13103h5 = new EnumC13103h() { // from class: zc.e
            @Override // p610zc.EnumC13103h
            /* JADX INFO: renamed from: b */
            public final String mo22562b(Field field) {
                return EnumC13103h.m22566a(field.getName(), '_').toLowerCase(Locale.ENGLISH);
            }
        };
        LOWER_CASE_WITH_UNDERSCORES = enumC13103h5;
        EnumC13103h enumC13103h6 = new EnumC13103h() { // from class: zc.f
            @Override // p610zc.EnumC13103h
            /* JADX INFO: renamed from: b */
            public final String mo22562b(Field field) {
                return EnumC13103h.m22566a(field.getName(), '-').toLowerCase(Locale.ENGLISH);
            }
        };
        LOWER_CASE_WITH_DASHES = enumC13103h6;
        EnumC13103h enumC13103h7 = new EnumC13103h() { // from class: zc.g
            @Override // p610zc.EnumC13103h
            /* JADX INFO: renamed from: b */
            public final String mo22562b(Field field) {
                return EnumC13103h.m22566a(field.getName(), '.').toLowerCase(Locale.ENGLISH);
            }
        };
        LOWER_CASE_WITH_DOTS = enumC13103h7;
        $VALUES = new EnumC13103h[]{enumC13103h, enumC13103h2, enumC13103h3, enumC13103h4, enumC13103h5, enumC13103h6, enumC13103h7};
    }

    /* JADX INFO: renamed from: a */
    public static String m22566a(String str, char c11) {
        StringBuilder sb2 = new StringBuilder();
        int length = str.length();
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = str.charAt(i11);
            if (Character.isUpperCase(cCharAt) && sb2.length() != 0) {
                sb2.append(c11);
            }
            sb2.append(cCharAt);
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: c */
    public static String m22567c(String str) {
        int length = str.length();
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = str.charAt(i11);
            if (Character.isLetter(cCharAt)) {
                if (Character.isUpperCase(cCharAt)) {
                    break;
                }
                char upperCase = Character.toUpperCase(cCharAt);
                if (i11 == 0) {
                    return upperCase + str.substring(1);
                }
                return str.substring(0, i11) + upperCase + str.substring(i11 + 1);
            }
        }
        return str;
    }

    public static EnumC13103h valueOf(String str) {
        return (EnumC13103h) Enum.valueOf(EnumC13103h.class, str);
    }

    public static EnumC13103h[] values() {
        return (EnumC13103h[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: b */
    public abstract String mo22562b(Field field);
}
