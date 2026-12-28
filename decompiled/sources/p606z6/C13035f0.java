package p606z6;

import androidx.lifecycle.C0533f0;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import kotlin.jvm.internal.C6417v;
import kotlin.reflect.KClass;
import p602z2.C12975k;

/* JADX INFO: renamed from: z6.f0 */
/* JADX INFO: loaded from: classes.dex */
public final class C13035f0 {

    /* JADX INFO: renamed from: b */
    public static final C13033e0 f48174b = new C13033e0();

    /* JADX INFO: renamed from: c */
    public static final C13031d0 f48175c = new C13031d0();

    /* JADX INFO: renamed from: a */
    public final Object f48176a;

    public C13035f0(C0533f0 c0533f0, C12975k c12975k) {
        this.f48176a = c12975k;
    }

    /* JADX INFO: renamed from: a */
    public void m22534a(HashMap values) {
        Object[] objArr;
        AbstractC6405j.m14278f(values, "values");
        for (Map.Entry entry : values.entrySet()) {
            String key = (String) entry.getKey();
            Object value = entry.getValue();
            AbstractC6405j.m14278f(key, "key");
            LinkedHashMap linkedHashMap = (LinkedHashMap) this.f48176a;
            if (value == null) {
                value = null;
            } else {
                Class<?> cls = value.getClass();
                C6417v c6417v = AbstractC6416u.f28156a;
                KClass kClassMo14287b = c6417v.mo14287b(cls);
                if (!kClassMo14287b.equals(c6417v.mo14287b(Boolean.TYPE)) && !kClassMo14287b.equals(c6417v.mo14287b(Byte.TYPE)) && !kClassMo14287b.equals(c6417v.mo14287b(Integer.TYPE)) && !kClassMo14287b.equals(c6417v.mo14287b(Long.TYPE)) && !kClassMo14287b.equals(c6417v.mo14287b(Float.TYPE)) && !kClassMo14287b.equals(c6417v.mo14287b(Double.TYPE)) && !kClassMo14287b.equals(c6417v.mo14287b(String.class)) && !kClassMo14287b.equals(c6417v.mo14287b(Boolean[].class)) && !kClassMo14287b.equals(c6417v.mo14287b(Byte[].class)) && !kClassMo14287b.equals(c6417v.mo14287b(Integer[].class)) && !kClassMo14287b.equals(c6417v.mo14287b(Long[].class)) && !kClassMo14287b.equals(c6417v.mo14287b(Float[].class)) && !kClassMo14287b.equals(c6417v.mo14287b(Double[].class)) && !kClassMo14287b.equals(c6417v.mo14287b(String[].class))) {
                    int i11 = 0;
                    if (kClassMo14287b.equals(c6417v.mo14287b(boolean[].class))) {
                        boolean[] zArr = (boolean[]) value;
                        String str = AbstractC13040i.f48187a;
                        int length = zArr.length;
                        objArr = new Boolean[length];
                        while (i11 < length) {
                            objArr[i11] = Boolean.valueOf(zArr[i11]);
                            i11++;
                        }
                    } else if (kClassMo14287b.equals(c6417v.mo14287b(byte[].class))) {
                        byte[] bArr = (byte[]) value;
                        String str2 = AbstractC13040i.f48187a;
                        int length2 = bArr.length;
                        objArr = new Byte[length2];
                        while (i11 < length2) {
                            objArr[i11] = Byte.valueOf(bArr[i11]);
                            i11++;
                        }
                    } else if (kClassMo14287b.equals(c6417v.mo14287b(int[].class))) {
                        int[] iArr = (int[]) value;
                        String str3 = AbstractC13040i.f48187a;
                        int length3 = iArr.length;
                        objArr = new Integer[length3];
                        while (i11 < length3) {
                            objArr[i11] = Integer.valueOf(iArr[i11]);
                            i11++;
                        }
                    } else if (kClassMo14287b.equals(c6417v.mo14287b(long[].class))) {
                        long[] jArr = (long[]) value;
                        String str4 = AbstractC13040i.f48187a;
                        int length4 = jArr.length;
                        objArr = new Long[length4];
                        while (i11 < length4) {
                            objArr[i11] = Long.valueOf(jArr[i11]);
                            i11++;
                        }
                    } else if (kClassMo14287b.equals(c6417v.mo14287b(float[].class))) {
                        float[] fArr = (float[]) value;
                        String str5 = AbstractC13040i.f48187a;
                        int length5 = fArr.length;
                        objArr = new Float[length5];
                        while (i11 < length5) {
                            objArr[i11] = Float.valueOf(fArr[i11]);
                            i11++;
                        }
                    } else {
                        if (!kClassMo14287b.equals(c6417v.mo14287b(double[].class))) {
                            throw new IllegalArgumentException("Key " + key + " has invalid type " + kClassMo14287b);
                        }
                        double[] dArr = (double[]) value;
                        String str6 = AbstractC13040i.f48187a;
                        int length6 = dArr.length;
                        objArr = new Double[length6];
                        while (i11 < length6) {
                            objArr[i11] = Double.valueOf(dArr[i11]);
                            i11++;
                        }
                    }
                    value = objArr;
                }
            }
            linkedHashMap.put(key, value);
        }
    }

    public C13035f0() {
        this.f48176a = new LinkedHashMap();
    }
}
