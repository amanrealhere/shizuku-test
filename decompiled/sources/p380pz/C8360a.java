package p380pz;

import com.samsung.android.lvmmanager.p065ai.direct.C2824b;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Set;
import p324nn.C7567e;

/* JADX INFO: renamed from: pz.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C8360a {

    /* JADX INFO: renamed from: c */
    public static final ThreadLocal f35411c = ThreadLocal.withInitial(new C7567e(2));

    /* JADX INFO: renamed from: a */
    public final int f35412a = 37;

    /* JADX INFO: renamed from: b */
    public int f35413b = 17;

    /* JADX INFO: renamed from: b */
    public static void m17482b(Object obj, Class cls, C8360a c8360a, String[] strArr) {
        ThreadLocal threadLocal = f35411c;
        Set set = (Set) threadLocal.get();
        if (set == null || !set.contains(new C8362c(obj))) {
            try {
                ((Set) threadLocal.get()).add(new C8362c(obj));
                Field[] declaredFields = cls.getDeclaredFields();
                Comparator comparatorComparing = Comparator.comparing(new C2824b(17));
                if (declaredFields != null) {
                    Arrays.sort(declaredFields, comparatorComparing);
                }
                AccessibleObject.setAccessible(declaredFields, true);
                for (Field field : declaredFields) {
                    String name = field.getName();
                    int iMax = Math.max(0, 0);
                    if (name != null) {
                        while (true) {
                            if (iMax >= strArr.length) {
                                iMax = -1;
                                break;
                            } else if (name.equals(strArr[iMax])) {
                                break;
                            } else {
                                iMax++;
                            }
                        }
                    } else {
                        while (true) {
                            if (iMax >= strArr.length) {
                                iMax = -1;
                                break;
                            } else if (strArr[iMax] == null) {
                                break;
                            } else {
                                iMax++;
                            }
                        }
                    }
                    if (!(iMax != -1) && !field.getName().contains("$") && !Modifier.isTransient(field.getModifiers()) && !Modifier.isStatic(field.getModifiers()) && !field.isAnnotationPresent(InterfaceC8361b.class)) {
                        try {
                            c8360a.m17483a(field.get(obj));
                        } catch (IllegalAccessException e2) {
                            throw new IllegalArgumentException(e2);
                        }
                    }
                }
                Set set2 = (Set) threadLocal.get();
                set2.remove(new C8362c(obj));
                if (set2.isEmpty()) {
                    threadLocal.remove();
                }
            } catch (Throwable th2) {
                Set set3 = (Set) threadLocal.get();
                set3.remove(new C8362c(obj));
                if (set3.isEmpty()) {
                    threadLocal.remove();
                }
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m17483a(Object obj) {
        int i11 = this.f35412a;
        if (obj == null) {
            this.f35413b *= i11;
            return;
        }
        if (!obj.getClass().isArray()) {
            this.f35413b = obj.hashCode() + (this.f35413b * i11);
            return;
        }
        int i12 = 0;
        if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            int length = jArr.length;
            while (i12 < length) {
                long j11 = jArr[i12];
                this.f35413b = (this.f35413b * i11) + ((int) (j11 ^ (j11 >> 32)));
                i12++;
            }
            return;
        }
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            int length2 = iArr.length;
            while (i12 < length2) {
                this.f35413b = (this.f35413b * i11) + iArr[i12];
                i12++;
            }
            return;
        }
        if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            int length3 = sArr.length;
            while (i12 < length3) {
                this.f35413b = (this.f35413b * i11) + sArr[i12];
                i12++;
            }
            return;
        }
        if (obj instanceof char[]) {
            char[] cArr = (char[]) obj;
            int length4 = cArr.length;
            while (i12 < length4) {
                this.f35413b = (this.f35413b * i11) + cArr[i12];
                i12++;
            }
            return;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            int length5 = bArr.length;
            while (i12 < length5) {
                this.f35413b = (this.f35413b * i11) + bArr[i12];
                i12++;
            }
            return;
        }
        if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            int length6 = dArr.length;
            while (i12 < length6) {
                long jDoubleToLongBits = Double.doubleToLongBits(dArr[i12]);
                this.f35413b = (this.f35413b * i11) + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >> 32)));
                i12++;
            }
            return;
        }
        if (obj instanceof float[]) {
            float[] fArr = (float[]) obj;
            int length7 = fArr.length;
            while (i12 < length7) {
                this.f35413b = Float.floatToIntBits(fArr[i12]) + (this.f35413b * i11);
                i12++;
            }
            return;
        }
        if (!(obj instanceof boolean[])) {
            Object[] objArr = (Object[]) obj;
            int length8 = objArr.length;
            while (i12 < length8) {
                m17483a(objArr[i12]);
                i12++;
            }
            return;
        }
        boolean[] zArr = (boolean[]) obj;
        int length9 = zArr.length;
        while (i12 < length9) {
            this.f35413b = (this.f35413b * i11) + (!zArr[i12] ? 1 : 0);
            i12++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8360a) && this.f35413b == ((C8360a) obj).f35413b;
    }

    public final int hashCode() {
        return this.f35413b;
    }
}
