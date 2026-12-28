package cx;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import p004a3.AbstractC0073a;
import p358ov.EnumC8042l;
import p489uw.C10470c;

/* JADX INFO: renamed from: cx.c */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC3577c {
    BOOLEAN(EnumC8042l.BOOLEAN, "boolean", "Z", "java.lang.Boolean"),
    CHAR(EnumC8042l.CHAR, "char", "C", "java.lang.Character"),
    BYTE(EnumC8042l.BYTE, "byte", "B", "java.lang.Byte"),
    SHORT(EnumC8042l.SHORT, "short", "S", "java.lang.Short"),
    INT(EnumC8042l.INT, "int", "I", "java.lang.Integer"),
    FLOAT(EnumC8042l.FLOAT, "float", "F", "java.lang.Float"),
    LONG(EnumC8042l.LONG, "long", "J", "java.lang.Long"),
    DOUBLE(EnumC8042l.DOUBLE, "double", "D", "java.lang.Double");

    private final String desc;
    private final String name;
    private final EnumC8042l primitiveType;
    private final C10470c wrapperFqName;
    private static final Map<String, EnumC3577c> TYPE_BY_NAME = new HashMap();
    private static final Map<EnumC8042l, EnumC3577c> TYPE_BY_PRIMITIVE_TYPE = new EnumMap(EnumC8042l.class);
    private static final Map<String, EnumC3577c> TYPE_BY_DESC = new HashMap();
    private static final Set<String> WRAPPER_CLASS_INTERNAL_NAMES = new HashSet();
    private static final Map<String, String> OWNER_TO_BOXING_METHOD_DESCRIPTOR = new HashMap();

    static {
        for (EnumC3577c enumC3577c : values()) {
            TYPE_BY_NAME.put(enumC3577c.m10797e(), enumC3577c);
            TYPE_BY_PRIMITIVE_TYPE.put(enumC3577c.m10798f(), enumC3577c);
            TYPE_BY_DESC.put(enumC3577c.m10796d(), enumC3577c);
            String strReplace = enumC3577c.wrapperFqName.f41884a.f41887a.replace('.', '/');
            WRAPPER_CLASS_INTERNAL_NAMES.add(strReplace);
            OWNER_TO_BOXING_METHOD_DESCRIPTOR.put(strReplace, AbstractC0073a.m168t(new StringBuilder("("), enumC3577c.desc, ")L", strReplace, ";"));
        }
    }

    EnumC3577c(EnumC8042l enumC8042l, String str, String str2, String str3) {
        if (enumC8042l == null) {
            m10793a(8);
            throw null;
        }
        this.primitiveType = enumC8042l;
        this.name = str;
        this.desc = str2;
        this.wrapperFqName = new C10470c(str3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000c  */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m10793a(int i11) {
        String str;
        int i12;
        if (i11 != 4 && i11 != 6) {
            switch (i11) {
                case 12:
                case 13:
                case 14:
                case 15:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i11 != 4 && i11 != 6) {
            switch (i11) {
                case 12:
                case 13:
                case 14:
                case 15:
                    i12 = 2;
                    break;
                default:
                    i12 = 3;
                    break;
            }
        } else {
            i12 = 2;
        }
        Object[] objArr = new Object[i12];
        switch (i11) {
            case 1:
                objArr[0] = "owner";
                break;
            case 2:
                objArr[0] = "methodDescriptor";
                break;
            case 3:
            case 9:
                objArr[0] = "name";
                break;
            case 4:
            case 6:
            case 12:
            case 13:
            case 14:
            case 15:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType";
                break;
            case 5:
                objArr[0] = "type";
                break;
            case 7:
            case 10:
                objArr[0] = "desc";
                break;
            case 8:
                objArr[0] = "primitiveType";
                break;
            case 11:
                objArr[0] = "wrapperClassName";
                break;
            default:
                objArr[0] = "internalName";
                break;
        }
        if (i11 != 4 && i11 != 6) {
            switch (i11) {
                case 12:
                    objArr[1] = "getPrimitiveType";
                    break;
                case 13:
                    objArr[1] = "getJavaKeywordName";
                    break;
                case 14:
                    objArr[1] = "getDesc";
                    break;
                case 15:
                    objArr[1] = "getWrapperFqName";
                    break;
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType";
                    break;
            }
        } else {
            objArr[1] = "get";
        }
        switch (i11) {
            case 1:
            case 2:
                objArr[2] = "isBoxingMethodDescriptor";
                break;
            case 3:
            case 5:
                objArr[2] = "get";
                break;
            case 4:
            case 6:
            case 12:
            case 13:
            case 14:
            case 15:
                break;
            case 7:
                objArr[2] = "getByDesc";
                break;
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[2] = "<init>";
                break;
            default:
                objArr[2] = "isWrapperClassInternalName";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i11 != 4 && i11 != 6) {
            switch (i11) {
                case 12:
                case 13:
                case 14:
                case 15:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: b */
    public static EnumC3577c m10794b(String str) {
        EnumC3577c enumC3577c = TYPE_BY_NAME.get(str);
        if (enumC3577c != null) {
            return enumC3577c;
        }
        throw new AssertionError("Non-primitive type name passed: ".concat(str));
    }

    /* JADX INFO: renamed from: c */
    public static EnumC3577c m10795c(EnumC8042l enumC8042l) {
        EnumC3577c enumC3577c = TYPE_BY_PRIMITIVE_TYPE.get(enumC8042l);
        if (enumC3577c != null) {
            return enumC3577c;
        }
        m10793a(6);
        throw null;
    }

    /* JADX INFO: renamed from: d */
    public final String m10796d() {
        String str = this.desc;
        if (str != null) {
            return str;
        }
        m10793a(14);
        throw null;
    }

    /* JADX INFO: renamed from: e */
    public final String m10797e() {
        String str = this.name;
        if (str != null) {
            return str;
        }
        m10793a(13);
        throw null;
    }

    /* JADX INFO: renamed from: f */
    public final EnumC8042l m10798f() {
        EnumC8042l enumC8042l = this.primitiveType;
        if (enumC8042l != null) {
            return enumC8042l;
        }
        m10793a(12);
        throw null;
    }

    /* JADX INFO: renamed from: g */
    public final C10470c m10799g() {
        C10470c c10470c = this.wrapperFqName;
        if (c10470c != null) {
            return c10470c;
        }
        m10793a(15);
        throw null;
    }
}
