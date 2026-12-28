package p421rb;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.lvmmanager.utils.LvmCommonValues;
import com.samsung.android.ocr.AbstractC2834b;
import java.io.Closeable;
import java.io.StringReader;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.locks.ReentrantLock;
import p088d9.C3977g;
import p193hd.C5412a;
import p475ub.AbstractC10347h;
import p475ub.C10345f;
import p475ub.C10354o;
import p475ub.C10358s;
import p578y9.AbstractC12315b1;
import p578y9.AbstractC12333c1;
import p578y9.AbstractC12580pf;
import sb.C9433d;

/* JADX INFO: renamed from: rb.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8942c implements Closeable {

    /* JADX INFO: renamed from: a */
    public static final WeakHashMap f37234a = new WeakHashMap();

    /* JADX INFO: renamed from: b */
    public static final ReentrantLock f37235b = new ReentrantLock();

    /* JADX INFO: renamed from: a */
    public static Field m18240a(Class cls) {
        WeakHashMap weakHashMap = f37234a;
        Field field = null;
        if (cls == null) {
            return null;
        }
        ReentrantLock reentrantLock = f37235b;
        reentrantLock.lock();
        try {
            if (weakHashMap.containsKey(cls)) {
                Field field2 = (Field) weakHashMap.get(cls);
                reentrantLock.unlock();
                return field2;
            }
            Iterator it = Collections.unmodifiableCollection(C10345f.m19605b(cls, false).f41490b.values()).iterator();
            while (it.hasNext()) {
                Field field3 = ((C10354o) it.next()).f41522b;
                InterfaceC8944e interfaceC8944e = (InterfaceC8944e) field3.getAnnotation(InterfaceC8944e.class);
                if (interfaceC8944e != null) {
                    boolean z9 = true;
                    AbstractC12315b1.m21845a(field == null, "Class contains more than one field with @JsonPolymorphicTypeMap annotation: %s", cls);
                    AbstractC12315b1.m21845a(AbstractC10347h.m19610d(field3.getType()), "Field which has the @JsonPolymorphicTypeMap, %s, is not a supported type: %s", cls, field3.getType());
                    InterfaceC8943d[] interfaceC8943dArrTypeDefinitions = interfaceC8944e.typeDefinitions();
                    HashSet hashSet = new HashSet();
                    if (interfaceC8943dArrTypeDefinitions.length <= 0) {
                        z9 = false;
                    }
                    AbstractC12580pf.m22108e(z9, "@JsonPolymorphicTypeMap must have at least one @TypeDef");
                    for (InterfaceC8943d interfaceC8943d : interfaceC8943dArrTypeDefinitions) {
                        AbstractC12315b1.m21845a(hashSet.add(interfaceC8943d.key()), "Class contains two @TypeDef annotations with identical key: %s", interfaceC8943d.key());
                    }
                    field = field3;
                }
            }
            weakHashMap.put(cls, field);
            reentrantLock.unlock();
            return field;
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: d */
    public abstract EnumC8946g mo18241d();

    /* JADX INFO: renamed from: e */
    public final Object m18242e(Class cls, boolean z9) {
        try {
            if (!Void.class.equals(cls)) {
                m18247s();
            }
            return m18245l(null, cls, new ArrayList(), true);
        } finally {
            if (z9) {
                ((C9433d) this).close();
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m18243h(Object obj, ArrayList arrayList) {
        if (obj instanceof C8940a) {
            ((C8940a) obj).f37232c = ((C9433d) this).f38829d;
        }
        EnumC8946g enumC8946gM18248t = m18248t();
        Class<?> cls = obj.getClass();
        C10345f c10345fM19605b = C10345f.m19605b(cls, false);
        boolean zIsAssignableFrom = C10358s.class.isAssignableFrom(cls);
        if (!zIsAssignableFrom && Map.class.isAssignableFrom(cls)) {
            Map map = (Map) obj;
            Type typeM21861a = AbstractC12333c1.m21861a(cls, Map.class, 1);
            EnumC8946g enumC8946gM18248t2 = m18248t();
            while (enumC8946gM18248t2 == EnumC8946g.FIELD_NAME) {
                String str = ((C9433d) this).f38832s;
                mo18241d();
                map.put(str, m18245l(null, typeM21861a, arrayList, true));
                enumC8946gM18248t2 = mo18241d();
            }
            return;
        }
        while (enumC8946gM18248t == EnumC8946g.FIELD_NAME) {
            String str2 = ((C9433d) this).f38832s;
            mo18241d();
            C10354o c10354oM19606a = c10345fM19605b.m19606a(str2);
            if (c10354oM19606a != null) {
                Field field = c10354oM19606a.f41522b;
                if (Modifier.isFinal(field.getModifiers()) && !c10354oM19606a.f41521a) {
                    throw new IllegalArgumentException("final array/object fields are not supported");
                }
                int size = arrayList.size();
                arrayList.add(field.getGenericType());
                Object objM18245l = m18245l(field, field.getGenericType(), arrayList, true);
                arrayList.remove(size);
                c10354oM19606a.m19623e(obj, objM18245l);
            } else if (zIsAssignableFrom) {
                ((C10358s) obj).mo18237c(str2, m18245l(null, null, arrayList, true));
            } else {
                mo18246r();
            }
            enumC8946gM18248t = mo18241d();
        }
    }

    /* JADX INFO: renamed from: j */
    public final Object m18244j() {
        try {
            return m18242e(C8940a.class, false);
        } finally {
            ((C9433d) this).close();
        }
    }

    /* JADX INFO: renamed from: l */
    public final Object m18245l(Field field, Type type, ArrayList arrayList, boolean z9) {
        Object objM19612f;
        Class clsRef;
        Type typeM21861a;
        Type typeM19615i = AbstractC10347h.m19615i(arrayList, type);
        Class cls = typeM19615i instanceof Class ? (Class) typeM19615i : null;
        if (typeM19615i instanceof ParameterizedType) {
            cls = (Class) ((ParameterizedType) typeM19615i).getRawType();
        }
        if (cls == Void.class) {
            mo18246r();
            return null;
        }
        C9433d c9433d = (C9433d) this;
        EnumC8946g enumC8946g = c9433d.f38831f;
        try {
            int i11 = AbstractC8941b.f37233a[enumC8946g.ordinal()];
            Class cls2 = Double.TYPE;
            Class cls3 = Float.TYPE;
            boolean z11 = false;
            try {
                switch (i11) {
                    case 1:
                    case 4:
                    case 5:
                        AbstractC12315b1.m21845a(!AbstractC12333c1.m21866f(typeM19615i), "expected object or map type but got %s", typeM19615i);
                        Field fieldM18240a = z9 ? m18240a(cls) : null;
                        boolean z12 = cls != null && AbstractC12333c1.m21867g(cls, Map.class);
                        if (fieldM18240a != null) {
                            objM19612f = new C8940a();
                        } else {
                            objM19612f = (z12 || cls == null) ? AbstractC10347h.m19612f(cls) : AbstractC12333c1.m21869i(cls);
                        }
                        int size = arrayList.size();
                        if (typeM19615i != null) {
                            arrayList.add(typeM19615i);
                        }
                        if (z12 && !C10358s.class.isAssignableFrom(cls)) {
                            Type typeM21861a2 = Map.class.isAssignableFrom(cls) ? AbstractC12333c1.m21861a(typeM19615i, Map.class, 1) : null;
                            if (typeM21861a2 != null) {
                                Map map = (Map) objM19612f;
                                EnumC8946g enumC8946gM18248t = m18248t();
                                while (enumC8946gM18248t == EnumC8946g.FIELD_NAME) {
                                    String str = ((C9433d) this).f38832s;
                                    mo18241d();
                                    map.put(str, m18245l(field, typeM21861a2, arrayList, true));
                                    enumC8946gM18248t = mo18241d();
                                }
                                return objM19612f;
                            }
                        }
                        m18243h(objM19612f, arrayList);
                        if (typeM19615i != null) {
                            arrayList.remove(size);
                        }
                        if (fieldM18240a == null) {
                            return objM19612f;
                        }
                        Object obj = ((C8940a) objM19612f).get(fieldM18240a.getName());
                        AbstractC12580pf.m22108e(obj != null, "No value specified for @JsonPolymorphicTypeMap field");
                        String string = obj.toString();
                        InterfaceC8943d[] interfaceC8943dArrTypeDefinitions = ((InterfaceC8944e) fieldM18240a.getAnnotation(InterfaceC8944e.class)).typeDefinitions();
                        int length = interfaceC8943dArrTypeDefinitions.length;
                        int i12 = 0;
                        while (true) {
                            if (i12 < length) {
                                InterfaceC8943d interfaceC8943d = interfaceC8943dArrTypeDefinitions[i12];
                                if (interfaceC8943d.key().equals(string)) {
                                    clsRef = interfaceC8943d.ref();
                                } else {
                                    i12++;
                                }
                            } else {
                                clsRef = null;
                            }
                        }
                        AbstractC12580pf.m22108e(clsRef != null, "No TypeDef annotation found with key: " + string);
                        C3977g c3977g = ((C9433d) this).f38829d;
                        c3977g.getClass();
                        C9433d c9433d2 = new C9433d(c3977g, new C5412a(new StringReader(C3977g.m11417k(objM19612f).toString("UTF-8"))));
                        c9433d2.m18247s();
                        return c9433d2.m18245l(field, clsRef, arrayList, false);
                    case 2:
                    case 3:
                        boolean zM21866f = AbstractC12333c1.m21866f(typeM19615i);
                        AbstractC12315b1.m21845a(typeM19615i == null || zM21866f || (cls != null && AbstractC12333c1.m21867g(cls, Collection.class)), "expected collection or array type but got %s", typeM19615i);
                        Collection collectionM19611e = AbstractC10347h.m19611e(typeM19615i);
                        if (zM21866f) {
                            typeM21861a = AbstractC12333c1.m21862b(typeM19615i);
                        } else {
                            typeM21861a = (cls == null || !Iterable.class.isAssignableFrom(cls)) ? null : AbstractC12333c1.m21861a(typeM19615i, Iterable.class, 0);
                        }
                        Type typeM19615i2 = AbstractC10347h.m19615i(arrayList, typeM21861a);
                        EnumC8946g enumC8946gM18248t2 = m18248t();
                        while (enumC8946gM18248t2 != EnumC8946g.END_ARRAY) {
                            collectionM19611e.add(m18245l(field, typeM19615i2, arrayList, true));
                            enumC8946gM18248t2 = mo18241d();
                        }
                        return zM21866f ? AbstractC12333c1.m21871k(collectionM19611e, AbstractC12333c1.m21863c(arrayList, typeM19615i2)) : collectionM19611e;
                    case 6:
                    case 7:
                        if (typeM19615i == null || cls == Boolean.TYPE || (cls != null && cls.isAssignableFrom(Boolean.class))) {
                            z11 = true;
                        }
                        AbstractC12315b1.m21845a(z11, "expected type Boolean or boolean but got %s", typeM19615i);
                        return enumC8946g == EnumC8946g.VALUE_TRUE ? Boolean.TRUE : Boolean.FALSE;
                    case 8:
                    case 9:
                        AbstractC12580pf.m22108e(field == null || field.getAnnotation(InterfaceC8945f.class) == null, "number type formatted as a JSON number cannot use @JsonString annotation");
                        if (cls != null && !cls.isAssignableFrom(BigDecimal.class)) {
                            if (cls == BigInteger.class) {
                                C9433d c9433d3 = (C9433d) this;
                                c9433d3.m18593x();
                                return new BigInteger(c9433d3.f38832s);
                            }
                            if (cls != Double.class && cls != cls2) {
                                if (cls != Long.class && cls != Long.TYPE) {
                                    if (cls != Float.class && cls != cls3) {
                                        if (cls != Integer.class && cls != Integer.TYPE) {
                                            if (cls != Short.class && cls != Short.TYPE) {
                                                if (cls != Byte.class && cls != Byte.TYPE) {
                                                    throw new IllegalArgumentException("expected numeric type but got " + typeM19615i);
                                                }
                                                C9433d c9433d4 = (C9433d) this;
                                                c9433d4.m18593x();
                                                return Byte.valueOf(Byte.parseByte(c9433d4.f38832s));
                                            }
                                            C9433d c9433d5 = (C9433d) this;
                                            c9433d5.m18593x();
                                            return Short.valueOf(Short.parseShort(c9433d5.f38832s));
                                        }
                                        C9433d c9433d6 = (C9433d) this;
                                        c9433d6.m18593x();
                                        return Integer.valueOf(Integer.parseInt(c9433d6.f38832s));
                                    }
                                    C9433d c9433d7 = (C9433d) this;
                                    c9433d7.m18593x();
                                    return Float.valueOf(Float.parseFloat(c9433d7.f38832s));
                                }
                                C9433d c9433d8 = (C9433d) this;
                                c9433d8.m18593x();
                                return Long.valueOf(Long.parseLong(c9433d8.f38832s));
                            }
                            C9433d c9433d9 = (C9433d) this;
                            c9433d9.m18593x();
                            return Double.valueOf(Double.parseDouble(c9433d9.f38832s));
                        }
                        C9433d c9433d10 = (C9433d) this;
                        c9433d10.m18593x();
                        return new BigDecimal(c9433d10.f38832s);
                    case 10:
                        String lowerCase = ((C9433d) this).f38832s.trim().toLowerCase(Locale.US);
                        if ((cls != cls3 && cls != Float.class && cls != cls2 && cls != Double.class) || (!lowerCase.equals("nan") && !lowerCase.equals("infinity") && !lowerCase.equals("-infinity"))) {
                            if (cls == null || !Number.class.isAssignableFrom(cls) || (field != null && field.getAnnotation(InterfaceC8945f.class) != null)) {
                                z11 = true;
                            }
                            AbstractC12580pf.m22108e(z11, "number field formatted as a JSON string must use the @JsonString annotation");
                        }
                        return AbstractC10347h.m19614h(((C9433d) this).f38832s, typeM19615i);
                    case 11:
                        AbstractC12580pf.m22108e(cls == null || !cls.isPrimitive(), "primitive number field but found a JSON null");
                        if (cls != null && (cls.getModifiers() & LvmCommonValues.INPUT_MAJOR_LENGTH) != 0) {
                            if (AbstractC12333c1.m21867g(cls, Collection.class)) {
                                return AbstractC10347h.m19613g(AbstractC10347h.m19611e(typeM19615i).getClass());
                            }
                            if (AbstractC12333c1.m21867g(cls, Map.class)) {
                                return AbstractC10347h.m19613g(AbstractC10347h.m19612f(cls).getClass());
                            }
                        }
                        return AbstractC10347h.m19613g(AbstractC12333c1.m21863c(arrayList, typeM19615i));
                    default:
                        throw new IllegalArgumentException("unexpected JSON node type: " + enumC8946g);
                }
            } catch (IllegalArgumentException e2) {
                e = e2;
                StringBuilder sb2 = new StringBuilder();
                ArrayList arrayList2 = c9433d.f38830e;
                String str2 = arrayList2.isEmpty() ? null : (String) AbstractC2834b.m8491h(1, arrayList2);
                if (str2 != null) {
                    sb2.append("key ");
                    sb2.append(str2);
                }
                if (field != null) {
                    if (str2 != null) {
                        sb2.append(ArcCommonLog.TAG_COMMA);
                    }
                    sb2.append("field ");
                    sb2.append(field);
                }
                throw new IllegalArgumentException(sb2.toString(), e);
            }
        } catch (IllegalArgumentException e11) {
            e = e11;
        }
    }

    /* JADX INFO: renamed from: r */
    public abstract C9433d mo18246r();

    /* JADX INFO: renamed from: s */
    public final EnumC8946g m18247s() {
        EnumC8946g enumC8946gMo18241d = ((C9433d) this).f38831f;
        if (enumC8946gMo18241d == null) {
            enumC8946gMo18241d = mo18241d();
        }
        AbstractC12580pf.m22108e(enumC8946gMo18241d != null, "no JSON input found");
        return enumC8946gMo18241d;
    }

    /* JADX INFO: renamed from: t */
    public final EnumC8946g m18248t() {
        EnumC8946g enumC8946gM18247s = m18247s();
        int i11 = AbstractC8941b.f37233a[enumC8946gM18247s.ordinal()];
        boolean z9 = true;
        if (i11 != 1) {
            return i11 != 2 ? enumC8946gM18247s : mo18241d();
        }
        EnumC8946g enumC8946gMo18241d = mo18241d();
        if (enumC8946gMo18241d != EnumC8946g.FIELD_NAME && enumC8946gMo18241d != EnumC8946g.END_OBJECT) {
            z9 = false;
        }
        AbstractC12580pf.m22108e(z9, enumC8946gMo18241d);
        return enumC8946gMo18241d;
    }
}
