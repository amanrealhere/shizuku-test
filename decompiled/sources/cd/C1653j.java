package cd;

import ad.InterfaceC0241b;
import java.io.IOException;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.HashMap;
import p193hd.C5412a;
import p193hd.C5414c;
import p193hd.EnumC5413b;
import p610zc.AbstractC13102g0;

/* JADX INFO: renamed from: cd.j */
/* JADX INFO: loaded from: classes.dex */
public final class C1653j extends AbstractC13102g0 {

    /* JADX INFO: renamed from: d */
    public static final C1650i f6623d = new C1650i();

    /* JADX INFO: renamed from: a */
    public final HashMap f6624a;

    /* JADX INFO: renamed from: b */
    public final HashMap f6625b;

    /* JADX INFO: renamed from: c */
    public final HashMap f6626c;

    public C1653j(Class cls) {
        try {
            Field[] declaredFields = cls.getDeclaredFields();
            int i11 = 0;
            for (Field field : declaredFields) {
                if (field.isEnumConstant()) {
                    declaredFields[i11] = field;
                    i11++;
                }
            }
            Field[] fieldArr = (Field[]) Arrays.copyOf(declaredFields, i11);
            int iCeil = (int) Math.ceil(i11 / 0.75f);
            this.f6624a = new HashMap(iCeil);
            this.f6625b = new HashMap(iCeil);
            this.f6626c = new HashMap(iCeil);
            AccessibleObject.setAccessible(fieldArr, true);
            for (Field field2 : fieldArr) {
                Enum r5 = (Enum) field2.get(null);
                String strName = r5.name();
                String string = r5.toString();
                InterfaceC0241b interfaceC0241b = (InterfaceC0241b) field2.getAnnotation(InterfaceC0241b.class);
                if (interfaceC0241b != null) {
                    strName = interfaceC0241b.value();
                    for (String str : interfaceC0241b.alternate()) {
                        this.f6624a.put(str, r5);
                    }
                }
                this.f6624a.put(strName, r5);
                this.f6625b.put(string, r5);
                this.f6626c.put(r5, strName);
            }
        } catch (IllegalAccessException e2) {
            throw new AssertionError(e2);
        }
    }

    @Override // p610zc.AbstractC13102g0
    /* JADX INFO: renamed from: b */
    public final Object mo2771b(C5412a c5412a) throws IOException {
        if (c5412a.mo3509g0() == EnumC5413b.NULL) {
            c5412a.mo3505W();
            return null;
        }
        String strMo3507a0 = c5412a.mo3507a0();
        Enum r1 = (Enum) this.f6624a.get(strMo3507a0);
        return r1 == null ? (Enum) this.f6625b.get(strMo3507a0) : r1;
    }

    @Override // p610zc.AbstractC13102g0
    /* JADX INFO: renamed from: c */
    public final void mo2772c(C5414c c5414c, Object obj) throws IOException {
        Enum r5 = (Enum) obj;
        c5414c.mo3527T(r5 == null ? null : (String) this.f6626c.get(r5));
    }
}
