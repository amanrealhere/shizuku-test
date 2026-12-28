package cd;

import ad.InterfaceC0240a;
import ad.InterfaceC0241b;
import bd.AbstractC1112h;
import bd.AbstractC1122r;
import bd.C1108d;
import com.samsung.android.ocr.AbstractC2834b;
import gd.C5130a;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import p004a3.AbstractC0073a;
import p016an.C0275a;
import p119ed.AbstractC4227c;
import p474u9.AbstractC10177l0;
import p474u9.AbstractC10195m7;
import p610zc.AbstractC13102g0;
import p610zc.C13107k;
import p610zc.C13111o;
import p610zc.EnumC13103h;
import p610zc.EnumC13121y;
import p610zc.InterfaceC13104h0;

/* JADX INFO: renamed from: cd.i0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1651i0 implements InterfaceC13104h0 {

    /* JADX INFO: renamed from: a */
    public final C0275a f6617a;

    /* JADX INFO: renamed from: b */
    public final EnumC13103h f6618b;

    /* JADX INFO: renamed from: c */
    public final C1108d f6619c;

    /* JADX INFO: renamed from: d */
    public final C1671p f6620d;

    /* JADX INFO: renamed from: e */
    public final List f6621e;

    public C1651i0(C0275a c0275a, EnumC13103h enumC13103h, C1108d c1108d, C1671p c1671p, List list) {
        this.f6617a = c0275a;
        this.f6618b = enumC13103h;
        this.f6619c = c1108d;
        this.f6620d = c1671p;
        this.f6621e = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static void m3486b(Object obj, AccessibleObject accessibleObject) {
        if (Modifier.isStatic(((Member) accessibleObject).getModifiers())) {
            obj = null;
        }
        if (!AbstractC1122r.f4982a.mo2796a(obj, accessibleObject)) {
            throw new C13111o(AbstractC10177l0.m19441g(AbstractC4227c.m11703d(accessibleObject, true), " is not accessible and ReflectionAccessFilter does not permit making it accessible. Register a TypeAdapter for the declaring type, adjust the access filter or increase the visibility of the element and its declaring type."));
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m3487c(Class cls, String str, Field field, Field field2) {
        throw new IllegalArgumentException("Class " + cls.getName() + " declares multiple JSON fields named '" + str + "'; conflict is caused by fields " + AbstractC4227c.m11702c(field) + " and " + AbstractC4227c.m11702c(field2) + "\nSee " + "https://github.com/google/gson/blob/main/Troubleshooting.md#".concat("duplicate-fields"));
    }

    @Override // p610zc.InterfaceC13104h0
    /* JADX INFO: renamed from: a */
    public final AbstractC13102g0 mo2773a(C13107k c13107k, C5130a c5130a) {
        Class rawType = c5130a.getRawType();
        if (!Object.class.isAssignableFrom(rawType)) {
            return null;
        }
        AbstractC10195m7 abstractC10195m7 = AbstractC4227c.f21357a;
        if (!Modifier.isStatic(rawType.getModifiers()) && (rawType.isAnonymousClass() || rawType.isLocalClass())) {
            return new C1633c0();
        }
        EnumC13121y enumC13121yM2779e = AbstractC1112h.m2779e(this.f6621e);
        if (enumC13121yM2779e == EnumC13121y.BLOCK_ALL) {
            throw new C13111o(AbstractC0073a.m161m("ReflectionAccessFilter does not permit using reflection for ", rawType, ". Register a TypeAdapter for this type or adjust the access filter."));
        }
        boolean z9 = enumC13121yM2779e == EnumC13121y.BLOCK_INACCESSIBLE;
        return AbstractC4227c.f21357a.mo11699d(rawType) ? new C1648h0(rawType, m3488d(c13107k, c5130a, rawType, z9, true), z9) : new C1642f0(this.f6617a.m586i(c5130a, true), m3488d(c13107k, c5130a, rawType, z9, false));
    }

    /* JADX WARN: Code duplicated, block: B:108:0x01bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:? A[LOOP:2: B:88:0x01a8->B:115:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:52:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:55:0x0102  */
    /* JADX WARN: Code duplicated, block: B:56:0x010a  */
    /* JADX WARN: Code duplicated, block: B:62:0x0139  */
    /* JADX WARN: Code duplicated, block: B:68:0x014e  */
    /* JADX WARN: Code duplicated, block: B:71:0x015b  */
    /* JADX WARN: Code duplicated, block: B:72:0x016c  */
    /* JADX WARN: Code duplicated, block: B:74:0x0176  */
    /* JADX WARN: Code duplicated, block: B:75:0x0179  */
    /* JADX WARN: Code duplicated, block: B:77:0x017c  */
    /* JADX WARN: Code duplicated, block: B:79:0x0182 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x0184  */
    /* JADX WARN: Code duplicated, block: B:81:0x0186  */
    /* JADX WARN: Code duplicated, block: B:84:0x0194  */
    /* JADX WARN: Code duplicated, block: B:87:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:90:0x01ae  */
    /* JADX INFO: renamed from: d */
    public final C1645g0 m3488d(C13107k c13107k, C5130a c5130a, Class cls, boolean z9, boolean z11) {
        boolean z12;
        Method method;
        InterfaceC0241b interfaceC0241b;
        List listAsList;
        String strMo22562b;
        List<String> listSingletonList;
        C5130a<?> c5130a2;
        Class<? super Object> rawType;
        boolean z13;
        int modifiers;
        boolean z14;
        InterfaceC0240a interfaceC0240a;
        C13107k c13107k2;
        int i11;
        AbstractC13102g0 abstractC13102g0M22573f;
        boolean z15;
        AbstractC13102g0 abstractC13102g0;
        int i12;
        C1636d0 c1636d0;
        C1636d0 c1636d1;
        C1636d0 c1636d2;
        AbstractC13102g0 c1662m;
        if (cls.isInterface()) {
            return C1645g0.f6601c;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        C5130a c5130a3 = c5130a;
        boolean z16 = z9;
        Class rawType2 = cls;
        while (rawType2 != Object.class) {
            Field[] declaredFields = rawType2.getDeclaredFields();
            boolean z17 = true;
            if (rawType2 != cls && declaredFields.length > 0) {
                EnumC13121y enumC13121yM2779e = AbstractC1112h.m2779e(this.f6621e);
                if (enumC13121yM2779e == EnumC13121y.BLOCK_ALL) {
                    throw new C13111o("ReflectionAccessFilter does not permit using reflection for " + rawType2 + " (supertype of " + cls + "). Register a TypeAdapter for this type or adjust the access filter.");
                }
                z16 = enumC13121yM2779e == EnumC13121y.BLOCK_INACCESSIBLE;
            }
            boolean z18 = z16;
            int length = declaredFields.length;
            int i13 = 0;
            while (i13 < length) {
                Field field = declaredFields[i13];
                boolean zM3489e = m3489e(field, z17);
                boolean zM3489e2 = m3489e(field, false);
                if (zM3489e || zM3489e2) {
                    if (z11) {
                        if (Modifier.isStatic(field.getModifiers())) {
                            z12 = false;
                        } else {
                            Method methodMo11696a = AbstractC4227c.f21357a.mo11696a(rawType2, field);
                            if (!z18) {
                                AbstractC4227c.m11705f(methodMo11696a);
                            }
                            if (methodMo11696a.getAnnotation(InterfaceC0241b.class) != null && field.getAnnotation(InterfaceC0241b.class) == null) {
                                throw new C13111o(AbstractC2834b.m8493j("@SerializedName on ", AbstractC4227c.m11703d(methodMo11696a, false), " is not supported"));
                            }
                            z12 = zM3489e2;
                            method = methodMo11696a;
                        }
                        if (!z18 && method == null) {
                            AbstractC4227c.m11705f(field);
                        }
                        Type typeM2785k = AbstractC1112h.m2785k(c5130a3.getType(), rawType2, field.getGenericType(), new HashMap());
                        interfaceC0241b = (InterfaceC0241b) field.getAnnotation(InterfaceC0241b.class);
                        if (interfaceC0241b == null) {
                            strMo22562b = this.f6618b.mo22562b(field);
                            listAsList = Collections.EMPTY_LIST;
                        } else {
                            String strValue = interfaceC0241b.value();
                            listAsList = Arrays.asList(interfaceC0241b.alternate());
                            strMo22562b = strValue;
                        }
                        if (listAsList.isEmpty()) {
                            listSingletonList = Collections.singletonList(strMo22562b);
                        } else {
                            ArrayList arrayList = new ArrayList(listAsList.size() + 1);
                            arrayList.add(strMo22562b);
                            arrayList.addAll(listAsList);
                            listSingletonList = arrayList;
                        }
                        String str = (String) listSingletonList.get(0);
                        c5130a2 = C5130a.get(typeM2785k);
                        rawType = c5130a2.getRawType();
                        if (rawType == null && rawType.isPrimitive()) {
                            z13 = z17;
                        } else {
                            z13 = false;
                        }
                        modifiers = field.getModifiers();
                        if (Modifier.isStatic(modifiers) || !Modifier.isFinal(modifiers)) {
                            z14 = false;
                        } else {
                            z14 = z17;
                        }
                        interfaceC0240a = (InterfaceC0240a) field.getAnnotation(InterfaceC0240a.class);
                        if (interfaceC0240a != null) {
                            i11 = i13;
                            c13107k2 = c13107k;
                            abstractC13102g0M22573f = this.f6620d.m3493b(this.f6617a, c13107k2, c5130a2, interfaceC0240a, false);
                        } else {
                            c13107k2 = c13107k;
                            i11 = i13;
                            abstractC13102g0M22573f = null;
                        }
                        if (abstractC13102g0M22573f != null) {
                            z15 = z17;
                        } else {
                            z15 = false;
                        }
                        if (abstractC13102g0M22573f == null) {
                            abstractC13102g0M22573f = c13107k2.m22573f(c5130a2);
                        }
                        if (zM3489e) {
                            if (z15) {
                                c1662m = abstractC13102g0M22573f;
                            } else {
                                c1662m = new C1662m(c13107k2, abstractC13102g0M22573f, c5130a2.getType(), 2);
                            }
                            abstractC13102g0 = c1662m;
                        } else {
                            abstractC13102g0 = abstractC13102g0M22573f;
                        }
                        i12 = length;
                        c1636d0 = new C1636d0(str, field, z18, method, abstractC13102g0, abstractC13102g0M22573f, z13, z14);
                        if (z12) {
                            for (String str2 : listSingletonList) {
                                c1636d2 = (C1636d0) linkedHashMap.put(str2, c1636d0);
                                if (c1636d2 == null) {
                                    m3487c(cls, str2, c1636d2.f6589b, field);
                                    throw null;
                                }
                            }
                        }
                        if (zM3489e && (c1636d1 = (C1636d0) linkedHashMap2.put(str, c1636d0)) != null) {
                            m3487c(cls, str, c1636d1.f6589b, field);
                            throw null;
                        }
                    } else {
                        z12 = zM3489e2;
                    }
                    method = null;
                    if (!z18) {
                        AbstractC4227c.m11705f(field);
                    }
                    Type typeM2785k2 = AbstractC1112h.m2785k(c5130a3.getType(), rawType2, field.getGenericType(), new HashMap());
                    interfaceC0241b = (InterfaceC0241b) field.getAnnotation(InterfaceC0241b.class);
                    if (interfaceC0241b == null) {
                        strMo22562b = this.f6618b.mo22562b(field);
                        listAsList = Collections.EMPTY_LIST;
                    } else {
                        String strValue2 = interfaceC0241b.value();
                        listAsList = Arrays.asList(interfaceC0241b.alternate());
                        strMo22562b = strValue2;
                    }
                    if (listAsList.isEmpty()) {
                        listSingletonList = Collections.singletonList(strMo22562b);
                    } else {
                        ArrayList arrayList2 = new ArrayList(listAsList.size() + 1);
                        arrayList2.add(strMo22562b);
                        arrayList2.addAll(listAsList);
                        listSingletonList = arrayList2;
                    }
                    String str3 = (String) listSingletonList.get(0);
                    c5130a2 = C5130a.get(typeM2785k2);
                    rawType = c5130a2.getRawType();
                    if (rawType == null) {
                        z13 = false;
                    } else {
                        z13 = false;
                    }
                    modifiers = field.getModifiers();
                    if (Modifier.isStatic(modifiers)) {
                        z14 = false;
                    } else {
                        z14 = false;
                    }
                    interfaceC0240a = (InterfaceC0240a) field.getAnnotation(InterfaceC0240a.class);
                    if (interfaceC0240a != null) {
                        i11 = i13;
                        c13107k2 = c13107k;
                        abstractC13102g0M22573f = this.f6620d.m3493b(this.f6617a, c13107k2, c5130a2, interfaceC0240a, false);
                    } else {
                        c13107k2 = c13107k;
                        i11 = i13;
                        abstractC13102g0M22573f = null;
                    }
                    if (abstractC13102g0M22573f != null) {
                        z15 = z17;
                    } else {
                        z15 = false;
                    }
                    if (abstractC13102g0M22573f == null) {
                        abstractC13102g0M22573f = c13107k2.m22573f(c5130a2);
                    }
                    if (zM3489e) {
                        if (z15) {
                            c1662m = abstractC13102g0M22573f;
                        } else {
                            c1662m = new C1662m(c13107k2, abstractC13102g0M22573f, c5130a2.getType(), 2);
                        }
                        abstractC13102g0 = c1662m;
                    } else {
                        abstractC13102g0 = abstractC13102g0M22573f;
                    }
                    i12 = length;
                    c1636d0 = new C1636d0(str3, field, z18, method, abstractC13102g0, abstractC13102g0M22573f, z13, z14);
                    if (z12) {
                        while (r5.hasNext()) {
                            c1636d2 = (C1636d0) linkedHashMap.put(str2, c1636d0);
                            if (c1636d2 == null) {
                                m3487c(cls, str2, c1636d2.f6589b, field);
                                throw null;
                            }
                        }
                    }
                    if (zM3489e) {
                        continue;
                    }
                } else {
                    i11 = i13;
                    z17 = z17;
                    i12 = length;
                }
                i13 = i11 + 1;
                z17 = z17;
                length = i12;
            }
            c5130a3 = C5130a.get(AbstractC1112h.m2785k(c5130a3.getType(), rawType2, rawType2.getGenericSuperclass(), new HashMap()));
            rawType2 = c5130a3.getRawType();
            z16 = z18;
        }
        return new C1645g0(linkedHashMap, new ArrayList(linkedHashMap2.values()));
    }

    /* JADX INFO: renamed from: e */
    public final boolean m3489e(Field field, boolean z9) {
        boolean z11;
        C1108d c1108d = this.f6619c;
        c1108d.getClass();
        if ((136 & field.getModifiers()) != 0 || field.isSynthetic() || c1108d.m2774b(field.getType(), z9)) {
            z11 = true;
        } else {
            List list = z9 ? c1108d.f4942a : c1108d.f4943b;
            if (!list.isEmpty()) {
                Iterator it = list.iterator();
                if (it.hasNext()) {
                    throw AbstractC2834b.m8490g(it);
                }
            }
            z11 = false;
        }
        return !z11;
    }
}
