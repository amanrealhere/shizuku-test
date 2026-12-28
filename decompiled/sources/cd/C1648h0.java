package cd;

import com.samsung.android.ocr.AbstractC2834b;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.HashMap;
import p119ed.AbstractC4227c;
import p193hd.C5412a;
import p474u9.AbstractC10195m7;
import p610zc.C13114r;

/* JADX INFO: renamed from: cd.h0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1648h0 extends AbstractC1639e0 {

    /* JADX INFO: renamed from: e */
    public static final HashMap f6610e;

    /* JADX INFO: renamed from: b */
    public final Constructor f6611b;

    /* JADX INFO: renamed from: c */
    public final Object[] f6612c;

    /* JADX INFO: renamed from: d */
    public final HashMap f6613d;

    static {
        HashMap map = new HashMap();
        map.put(Byte.TYPE, (byte) 0);
        map.put(Short.TYPE, (short) 0);
        map.put(Integer.TYPE, 0);
        map.put(Long.TYPE, 0L);
        map.put(Float.TYPE, Float.valueOf(0.0f));
        map.put(Double.TYPE, Double.valueOf(0.0d));
        map.put(Character.TYPE, (char) 0);
        map.put(Boolean.TYPE, Boolean.FALSE);
        f6610e = map;
    }

    public C1648h0(Class cls, C1645g0 c1645g0, boolean z9) {
        super(c1645g0);
        this.f6613d = new HashMap();
        AbstractC10195m7 abstractC10195m7 = AbstractC4227c.f21357a;
        Constructor constructorMo11697b = abstractC10195m7.mo11697b(cls);
        this.f6611b = constructorMo11697b;
        if (z9) {
            C1651i0.m3486b(null, constructorMo11697b);
        } else {
            AbstractC4227c.m11705f(constructorMo11697b);
        }
        String[] strArrMo11698c = abstractC10195m7.mo11698c(cls);
        for (int i11 = 0; i11 < strArrMo11698c.length; i11++) {
            this.f6613d.put(strArrMo11698c[i11], Integer.valueOf(i11));
        }
        Class<?>[] parameterTypes = this.f6611b.getParameterTypes();
        this.f6612c = new Object[parameterTypes.length];
        for (int i12 = 0; i12 < parameterTypes.length; i12++) {
            this.f6612c[i12] = f6610e.get(parameterTypes[i12]);
        }
    }

    @Override // cd.AbstractC1639e0
    /* JADX INFO: renamed from: d */
    public final Object mo3482d() {
        return (Object[]) this.f6612c.clone();
    }

    @Override // cd.AbstractC1639e0
    /* JADX INFO: renamed from: e */
    public final Object mo3483e(Object obj) {
        Object[] objArr = (Object[]) obj;
        Constructor constructor = this.f6611b;
        try {
            return constructor.newInstance(objArr);
        } catch (IllegalAccessException e2) {
            AbstractC10195m7 abstractC10195m7 = AbstractC4227c.f21357a;
            throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.14.0). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e2);
        } catch (IllegalArgumentException | InstantiationException e11) {
            throw new RuntimeException("Failed to invoke constructor '" + AbstractC4227c.m11701b(constructor) + "' with args " + Arrays.toString(objArr), e11);
        } catch (InvocationTargetException e12) {
            throw new RuntimeException("Failed to invoke constructor '" + AbstractC4227c.m11701b(constructor) + "' with args " + Arrays.toString(objArr), e12.getCause());
        }
    }

    @Override // cd.AbstractC1639e0
    /* JADX INFO: renamed from: f */
    public final void mo3484f(Object obj, C5412a c5412a, C1636d0 c1636d0) {
        Object[] objArr = (Object[]) obj;
        String str = c1636d0.f6590c;
        Integer num = (Integer) this.f6613d.get(str);
        if (num == null) {
            throw new IllegalStateException("Could not find the index in the constructor '" + AbstractC4227c.m11701b(this.f6611b) + "' for field with name '" + str + "', unable to determine which argument in the constructor the field corresponds to. This is unexpected behavior, as we expect the RecordComponents to have the same names as the fields in the Java class, and that the order of the RecordComponents is the same as the order of the canonical constructor parameters.");
        }
        int iIntValue = num.intValue();
        Object objMo2771b = c1636d0.f6594g.mo2771b(c5412a);
        if (objMo2771b != null || !c1636d0.f6595h) {
            objArr[iIntValue] = objMo2771b;
        } else {
            StringBuilder sbM8501r = AbstractC2834b.m8501r("null is not allowed as value for record component '", str, "' of primitive type; at path ");
            sbM8501r.append(c5412a.mo3514s());
            throw new C13114r(sbM8501r.toString());
        }
    }
}
