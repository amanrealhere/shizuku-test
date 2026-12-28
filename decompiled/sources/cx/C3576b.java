package cx;

import p489uw.C10469b;
import p489uw.C10470c;

/* JADX INFO: renamed from: cx.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C3576b {

    /* JADX INFO: renamed from: a */
    public final String f19405a;

    public C3576b(String str) {
        if (str != null) {
            this.f19405a = str;
        } else {
            m10788a(7);
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000c  */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m10788a(int i11) {
        String str;
        int i12;
        if (i11 != 3 && i11 != 5) {
            switch (i11) {
                case 8:
                case 9:
                case 10:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i11 != 3 && i11 != 5) {
            switch (i11) {
                case 8:
                case 9:
                case 10:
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
            case 2:
                objArr[0] = "classId";
                break;
            case 3:
            case 5:
            case 8:
            case 9:
            case 10:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmClassName";
                break;
            case 4:
            case 6:
                objArr[0] = "fqName";
                break;
            case 7:
            default:
                objArr[0] = "internalName";
                break;
        }
        if (i11 == 3) {
            objArr[1] = "internalNameByClassId";
        } else if (i11 != 5) {
            switch (i11) {
                case 8:
                    objArr[1] = "getFqNameForClassNameWithoutDollars";
                    break;
                case 9:
                    objArr[1] = "getPackageFqName";
                    break;
                case 10:
                    objArr[1] = "getInternalName";
                    break;
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmClassName";
                    break;
            }
        } else {
            objArr[1] = "byFqNameWithoutInnerClasses";
        }
        switch (i11) {
            case 1:
                objArr[2] = "byClassId";
                break;
            case 2:
                objArr[2] = "internalNameByClassId";
                break;
            case 3:
            case 5:
            case 8:
            case 9:
            case 10:
                break;
            case 4:
            case 6:
                objArr[2] = "byFqNameWithoutInnerClasses";
                break;
            case 7:
                objArr[2] = "<init>";
                break;
            default:
                objArr[2] = "byInternalName";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i11 != 3 && i11 != 5) {
            switch (i11) {
                case 8:
                case 9:
                case 10:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: b */
    public static C3576b m10789b(C10470c c10470c) {
        if (c10470c != null) {
            return new C3576b(c10470c.f41884a.f41887a.replace('.', '/'));
        }
        m10788a(4);
        throw null;
    }

    /* JADX INFO: renamed from: c */
    public static C3576b m10790c(String str) {
        if (str != null) {
            return new C3576b(str);
        }
        m10788a(0);
        throw null;
    }

    /* JADX INFO: renamed from: e */
    public static String m10791e(C10469b c10469b) {
        C10470c c10470c = c10469b.f41880a;
        String strReplace = c10469b.f41881b.f41884a.f41887a.replace('.', '$');
        if (!c10470c.f41884a.m19765c()) {
            strReplace = c10470c.f41884a.f41887a.replace('.', '/') + "/" + strReplace;
        }
        if (strReplace != null) {
            return strReplace;
        }
        m10788a(3);
        throw null;
    }

    /* JADX INFO: renamed from: d */
    public final String m10792d() {
        String str = this.f19405a;
        if (str != null) {
            return str;
        }
        m10788a(10);
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C3576b.class != obj.getClass()) {
            return false;
        }
        return this.f19405a.equals(((C3576b) obj).f19405a);
    }

    public final int hashCode() {
        return this.f19405a.hashCode();
    }

    public final String toString() {
        return this.f19405a;
    }
}
