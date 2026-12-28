package p016an;

import a10.C0009b;
import af.C0254l;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import androidx.lifecycle.RunnableC0519a1;
import bd.AbstractC1112h;
import bd.AbstractC1122r;
import bd.C1106b;
import bd.C1118n;
import bd.InterfaceC1119o;
import bn.C1143a;
import com.google.protobuf.AbstractC1902m4;
import com.google.protobuf.AbstractC1950q4;
import com.google.protobuf.C1757a4;
import com.google.protobuf.C1770b4;
import com.google.protobuf.C1794d4;
import com.google.protobuf.C1818f4;
import com.google.protobuf.C1890l4;
import com.google.protobuf.C1938p4;
import com.google.protobuf.EnumC1782c4;
import com.samsung.android.lvmmanager.p065ai.direct.SCSConfiguration;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.context.sdk.samsunganalytics.internal.sender.C3295d;
import gd.C5130a;
import h50.InterfaceC5323a;
import j50.C6102c;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.jvm.internal.AbstractC6405j;
import mx.InterfaceC7395c;
import org.slf4j.ILoggerFactory;
import p004a3.AbstractC0073a;
import p004a3.C0080h;
import p005a4.RunnableC0104p;
import p028b5.C1029k;
import p106dy.C4075x;
import p119ed.AbstractC4227c;
import p129ew.AbstractC4331r;
import p129ew.C4334u;
import p129ew.EnumC4310b0;
import p143f9.C4678k;
import p295lx.InterfaceC7001m0;
import p403qr.AbstractC8618d;
import p403qr.C8606a;
import p403qr.C8668t1;
import p403qr.C8672v;
import p403qr.EnumC8614c;
import p403qr.EnumC8659q1;
import p403qr.ExecutorC8686z1;
import p430rr.AbstractC9072o1;
import p430rr.C9107t1;
import p430rr.C9127w1;
import p430rr.InterfaceC8990c3;
import p430rr.InterfaceC9099s0;
import p430rr.RunnableC9114u1;
import p432rv.InterfaceC9184b;
import p432rv.InterfaceC9203i;
import p432rv.InterfaceC9224s0;
import p474u9.AbstractC10177l0;
import p474u9.AbstractC10195m7;
import p474u9.AbstractC10217o7;
import p474u9.AbstractC10227p7;
import p565xw.C12135b;
import p565xw.C12136c;
import p578y9.AbstractC12344cc;
import p578y9.AbstractC12580pf;
import p610zc.C13111o;
import p610zc.EnumC13121y;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: an.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C0275a implements ILoggerFactory, InterfaceC8990c3, InterfaceC7395c {

    /* JADX INFO: renamed from: e */
    public static C0275a f809e;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f810a;

    /* JADX INFO: renamed from: b */
    public boolean f811b;

    /* JADX INFO: renamed from: c */
    public Object f812c;

    /* JADX INFO: renamed from: d */
    public final Object f813d;

    public C0275a(InterfaceC9184b interfaceC9184b, InterfaceC9184b interfaceC9184b2, boolean z9) {
        this.f810a = 6;
        this.f811b = z9;
        this.f812c = interfaceC9184b;
        this.f813d = interfaceC9184b2;
    }

    /* JADX INFO: renamed from: c */
    public static String m577c(C0275a c0275a, C8606a c8606a) {
        String str = (String) c8606a.f36291a.get(C8672v.f36467f);
        if (str == null) {
            str = (String) c8606a.f36291a.get(AbstractC8618d.f36343i);
        }
        return str == null ? "" : str;
    }

    /* JADX INFO: renamed from: d */
    public static String m578d(C0275a c0275a, EnumC8659q1 enumC8659q1) {
        int i11;
        if (enumC8659q1 == null || (i11 = AbstractC9072o1.f37640a[enumC8659q1.ordinal()]) == 1) {
            return "none";
        }
        if (i11 == 2) {
            return "integrity_only";
        }
        if (i11 == 3) {
            return "privacy_and_integrity";
        }
        throw new IllegalArgumentException("Unknown SecurityLevel: " + enumC8659q1);
    }

    /* JADX INFO: renamed from: g */
    public static String m579g(Class cls) {
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            return "Interfaces can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Interface name: ".concat(cls.getName());
        }
        if (!Modifier.isAbstract(modifiers)) {
            return null;
        }
        return "Abstract classes can't be instantiated! Adjust the R8 configuration or register an InstanceCreator or a TypeAdapter for this type. Class name: " + cls.getName() + "\nSee " + "https://github.com/google/gson/blob/main/Troubleshooting.md#".concat("r8-abstract-class");
    }

    /* JADX INFO: renamed from: k */
    public static C0275a m580k(Context context, C4678k c4678k) {
        if (f809e == null) {
            synchronized (C0275a.class) {
                try {
                    if (f809e == null) {
                        if (AbstractC12344cc.f46649a == 0 && AbstractC10227p7.m19491b(context).getString("lgt", "").equals("rtb")) {
                            c4678k.getClass();
                            f809e = new C0275a(context, true);
                        } else {
                            f809e = new C0275a(context, false);
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f809e;
    }

    @Override // mx.InterfaceC7395c
    /* JADX INFO: renamed from: a */
    public boolean mo581a(InterfaceC7001m0 c11, InterfaceC7001m0 c12) {
        boolean z9 = this.f811b;
        InterfaceC9184b interfaceC9184b = (InterfaceC9184b) this.f812c;
        InterfaceC9184b interfaceC9184b2 = (InterfaceC9184b) this.f813d;
        AbstractC6405j.m14278f(c11, "c1");
        AbstractC6405j.m14278f(c12, "c2");
        if (c11.equals(c12)) {
            return true;
        }
        InterfaceC9203i interfaceC9203iMo13435f = c11.mo13435f();
        InterfaceC9203i interfaceC9203iMo13435f2 = c12.mo13435f();
        if (!(interfaceC9203iMo13435f instanceof InterfaceC9224s0) || !(interfaceC9203iMo13435f2 instanceof InterfaceC9224s0)) {
            return false;
        }
        C12135b c12135b = new C12135b(interfaceC9184b, interfaceC9184b2);
        return C12136c.f46072a.m21565d((InterfaceC9224s0) interfaceC9203iMo13435f, (InterfaceC9224s0) interfaceC9203iMo13435f2, z9, c12135b);
    }

    @Override // org.slf4j.ILoggerFactory
    /* JADX INFO: renamed from: b */
    public synchronized InterfaceC5323a mo582b(String str) {
        C6102c c6102c;
        c6102c = (C6102c) ((HashMap) this.f812c).get(str);
        if (c6102c == null) {
            c6102c = new C6102c(str, (LinkedBlockingQueue) this.f813d, this.f811b);
            ((HashMap) this.f812c).put(str, c6102c);
        }
        return c6102c;
    }

    /* JADX INFO: renamed from: e */
    public void m583e(C1890l4 c1890l4, String str) throws C1794d4 {
        String strSubstring;
        HashMap map = (HashMap) this.f813d;
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf == -1) {
            strSubstring = str;
        } else {
            m583e(c1890l4, str.substring(0, iLastIndexOf));
            strSubstring = str.substring(iLastIndexOf + 1);
        }
        AbstractC1902m4 abstractC1902m4 = (AbstractC1902m4) map.put(str, new C1770b4(strSubstring, str, c1890l4));
        if (abstractC1902m4 != null) {
            map.put(str, abstractC1902m4);
            if (abstractC1902m4 instanceof C1770b4) {
                return;
            }
            StringBuilder sbM8501r = AbstractC2834b.m8501r("\"", strSubstring, "\" is already defined (as something other than a package) in file \"");
            sbM8501r.append(abstractC1902m4.mo3898c().f7789c.m4245N());
            sbM8501r.append("\".");
            throw new C1794d4(c1890l4, sbM8501r.toString());
        }
    }

    /* JADX INFO: renamed from: f */
    public void m584f(AbstractC1902m4 abstractC1902m4) {
        HashMap map = (HashMap) this.f813d;
        String strMo3900e = abstractC1902m4.mo3900e();
        if (strMo3900e.length() == 0) {
            throw new C1794d4(abstractC1902m4, "Missing name.");
        }
        for (int i11 = 0; i11 < strMo3900e.length(); i11++) {
            char cCharAt = strMo3900e.charAt(i11);
            if (('a' > cCharAt || cCharAt > 'z') && (('A' > cCharAt || cCharAt > 'Z') && cCharAt != '_' && ('0' > cCharAt || cCharAt > '9' || i11 <= 0))) {
                throw new C1794d4(abstractC1902m4, AbstractC2834b.m8493j("\"", strMo3900e, "\" is not a valid identifier."));
            }
        }
        String strMo3899d = abstractC1902m4.mo3899d();
        AbstractC1902m4 abstractC1902m5 = (AbstractC1902m4) map.put(strMo3899d, abstractC1902m4);
        if (abstractC1902m5 != null) {
            map.put(strMo3899d, abstractC1902m5);
            if (abstractC1902m4.mo3898c() != abstractC1902m5.mo3898c()) {
                StringBuilder sbM8501r = AbstractC2834b.m8501r("\"", strMo3899d, "\" is already defined in file \"");
                sbM8501r.append(abstractC1902m5.mo3898c().f7789c.m4245N());
                sbM8501r.append("\".");
                throw new C1794d4(abstractC1902m4, sbM8501r.toString());
            }
            int iLastIndexOf = strMo3899d.lastIndexOf(46);
            if (iLastIndexOf == -1) {
                throw new C1794d4(abstractC1902m4, AbstractC2834b.m8493j("\"", strMo3899d, "\" is already defined."));
            }
            throw new C1794d4(abstractC1902m4, "\"" + strMo3899d.substring(iLastIndexOf + 1) + "\" is already defined in \"" + strMo3899d.substring(0, iLastIndexOf) + "\".");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x002f, code lost:
    
        if ((r0 instanceof com.google.protobuf.C1938p4) != false) goto L23;
     */
    /* JADX INFO: renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbstractC1902m4 m585h(String str, EnumC1782c4 enumC1782c4) {
        AbstractC1902m4 abstractC1902m4 = (AbstractC1902m4) ((HashMap) this.f813d).get(str);
        if (abstractC1902m4 != null) {
            if (enumC1782c4 == EnumC1782c4.ALL_SYMBOLS || (enumC1782c4 == EnumC1782c4.TYPES_ONLY && ((abstractC1902m4 instanceof C1757a4) || (abstractC1902m4 instanceof C1818f4)))) {
                return abstractC1902m4;
            }
            if (enumC1782c4 == EnumC1782c4.AGGREGATES_ONLY) {
                if (!(abstractC1902m4 instanceof C1757a4)) {
                    if (!(abstractC1902m4 instanceof C1818f4)) {
                        if (!(abstractC1902m4 instanceof C1770b4)) {
                        }
                    }
                }
                return abstractC1902m4;
            }
        }
        Iterator it = ((Set) this.f812c).iterator();
        while (it.hasNext()) {
            AbstractC1902m4 abstractC1902m5 = (AbstractC1902m4) ((HashMap) ((C1890l4) it.next()).f7788M.f813d).get(str);
            if (abstractC1902m5 != null) {
                if (enumC1782c4 == EnumC1782c4.ALL_SYMBOLS || (enumC1782c4 == EnumC1782c4.TYPES_ONLY && ((abstractC1902m5 instanceof C1757a4) || (abstractC1902m5 instanceof C1818f4)))) {
                    return abstractC1902m5;
                }
                if (enumC1782c4 == EnumC1782c4.AGGREGATES_ONLY && ((abstractC1902m5 instanceof C1757a4) || (abstractC1902m5 instanceof C1818f4) || (abstractC1902m5 instanceof C1770b4) || (abstractC1902m5 instanceof C1938p4))) {
                    return abstractC1902m5;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:67:0x0137  */
    /* JADX WARN: Code duplicated, block: B:69:0x013f  */
    /* JADX WARN: Code duplicated, block: B:70:0x0147  */
    /* JADX WARN: Code duplicated, block: B:72:0x014f  */
    /* JADX WARN: Code duplicated, block: B:73:0x0157  */
    /* JADX WARN: Code duplicated, block: B:75:0x015f  */
    /* JADX WARN: Code duplicated, block: B:76:0x0167  */
    /* JADX WARN: Code duplicated, block: B:78:0x016f  */
    /* JADX INFO: renamed from: i */
    public InterfaceC1119o m586i(C5130a c5130a, boolean z9) {
        InterfaceC1119o interfaceC1119o;
        InterfaceC1119o c0254l;
        String str;
        final Type type = c5130a.getType();
        Class rawType = c5130a.getRawType();
        Map map = (Map) this.f812c;
        if (map.get(type) != null) {
            throw new ClassCastException();
        }
        if (map.get(rawType) != null) {
            throw new ClassCastException();
        }
        final int i11 = 1;
        final int i12 = 0;
        C1029k c1029k = null;
        if (EnumSet.class.isAssignableFrom(rawType)) {
            interfaceC1119o = new InterfaceC1119o() { // from class: bd.a
                @Override // bd.InterfaceC1119o
                /* JADX INFO: renamed from: b */
                public final Object mo571b() {
                    switch (i12) {
                        case 0:
                            Type type2 = type;
                            if (!(type2 instanceof ParameterizedType)) {
                                throw new C13111o("Invalid EnumSet type: " + type2);
                            }
                            Type type3 = ((ParameterizedType) type2).getActualTypeArguments()[0];
                            if (type3 instanceof Class) {
                                return EnumSet.noneOf((Class) type3);
                            }
                            throw new C13111o("Invalid EnumSet type: " + type2);
                        default:
                            Type type4 = type;
                            if (!(type4 instanceof ParameterizedType)) {
                                throw new C13111o("Invalid EnumMap type: " + type4);
                            }
                            Type type5 = ((ParameterizedType) type4).getActualTypeArguments()[0];
                            if (type5 instanceof Class) {
                                return new EnumMap((Class) type5);
                            }
                            throw new C13111o("Invalid EnumMap type: " + type4);
                    }
                }
            };
        } else {
            interfaceC1119o = rawType == EnumMap.class ? new InterfaceC1119o() { // from class: bd.a
                @Override // bd.InterfaceC1119o
                /* JADX INFO: renamed from: b */
                public final Object mo571b() {
                    switch (i11) {
                        case 0:
                            Type type2 = type;
                            if (!(type2 instanceof ParameterizedType)) {
                                throw new C13111o("Invalid EnumSet type: " + type2);
                            }
                            Type type3 = ((ParameterizedType) type2).getActualTypeArguments()[0];
                            if (type3 instanceof Class) {
                                return EnumSet.noneOf((Class) type3);
                            }
                            throw new C13111o("Invalid EnumSet type: " + type2);
                        default:
                            Type type4 = type;
                            if (!(type4 instanceof ParameterizedType)) {
                                throw new C13111o("Invalid EnumMap type: " + type4);
                            }
                            Type type5 = ((ParameterizedType) type4).getActualTypeArguments()[0];
                            if (type5 instanceof Class) {
                                return new EnumMap((Class) type5);
                            }
                            throw new C13111o("Invalid EnumMap type: " + type4);
                    }
                }
            } : null;
        }
        if (interfaceC1119o != null) {
            return interfaceC1119o;
        }
        EnumC13121y enumC13121yM2779e = AbstractC1112h.m2779e((List) this.f813d);
        if (Modifier.isAbstract(rawType.getModifiers())) {
            c0254l = null;
        } else {
            try {
                Constructor declaredConstructor = rawType.getDeclaredConstructor(null);
                EnumC13121y enumC13121y = EnumC13121y.ALLOW;
                if (enumC13121yM2779e != enumC13121y && (!AbstractC1122r.f4982a.mo2796a(null, declaredConstructor) || (enumC13121yM2779e == EnumC13121y.BLOCK_ALL && !Modifier.isPublic(declaredConstructor.getModifiers())))) {
                    c0254l = new C1106b(AbstractC0073a.m161m("Unable to invoke no-args constructor of ", rawType, "; constructor is not accessible and ReflectionAccessFilter does not permit making it accessible. Register an InstanceCreator or a TypeAdapter for this type, change the visibility of the constructor or adjust the access filter."), i12);
                } else if (enumC13121yM2779e == enumC13121y) {
                    AbstractC10195m7 abstractC10195m7 = AbstractC4227c.f21357a;
                    try {
                        declaredConstructor.setAccessible(true);
                        str = null;
                    } catch (Exception e2) {
                        str = "Failed making constructor '" + AbstractC4227c.m11701b(declaredConstructor) + "' accessible; either increase its visibility or write a custom InstanceCreator or TypeAdapter for its declaring type: " + e2.getMessage() + AbstractC4227c.m11704e(e2);
                    }
                    if (str != null) {
                        c0254l = new C1106b(str, i12);
                    } else {
                        c0254l = new C0254l(4, declaredConstructor);
                    }
                } else {
                    c0254l = new C0254l(4, declaredConstructor);
                }
            } catch (NoSuchMethodException unused) {
                c0254l = null;
            }
        }
        if (c0254l != null) {
            return c0254l;
        }
        if (Collection.class.isAssignableFrom(rawType)) {
            if (rawType.isAssignableFrom(ArrayList.class)) {
                c1029k = new C1029k(8);
            } else if (rawType.isAssignableFrom(LinkedHashSet.class)) {
                c1029k = new C1029k(11);
            } else if (rawType.isAssignableFrom(TreeSet.class)) {
                c1029k = new C1029k(12);
            } else if (rawType.isAssignableFrom(ArrayDeque.class)) {
                c1029k = new C1029k(13);
            }
        } else if (Map.class.isAssignableFrom(rawType)) {
            if (rawType.isAssignableFrom(C1118n.class)) {
                if (type instanceof ParameterizedType) {
                    Type[] actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
                    if (actualTypeArguments.length == 0 || AbstractC1112h.m2781g(actualTypeArguments[0]) != String.class) {
                        if (rawType.isAssignableFrom(LinkedHashMap.class)) {
                            c1029k = new C1029k(15);
                        } else if (rawType.isAssignableFrom(TreeMap.class)) {
                            c1029k = new C1029k(16);
                        } else if (rawType.isAssignableFrom(ConcurrentHashMap.class)) {
                            c1029k = new C1029k(9);
                        } else if (rawType.isAssignableFrom(ConcurrentSkipListMap.class)) {
                            c1029k = new C1029k(10);
                        }
                    }
                }
                c1029k = new C1029k(14);
            } else if (rawType.isAssignableFrom(LinkedHashMap.class)) {
                c1029k = new C1029k(15);
            } else if (rawType.isAssignableFrom(TreeMap.class)) {
                c1029k = new C1029k(16);
            } else if (rawType.isAssignableFrom(ConcurrentHashMap.class)) {
                c1029k = new C1029k(9);
            } else if (rawType.isAssignableFrom(ConcurrentSkipListMap.class)) {
                c1029k = new C1029k(10);
            }
        }
        if (c1029k != null) {
            return c1029k;
        }
        String strM579g = m579g(rawType);
        if (strM579g != null) {
            return new C1106b(strM579g, i12);
        }
        if (!z9) {
            return new C1106b(AbstractC0073a.m161m("Unable to create instance of ", rawType, "; Register an InstanceCreator or a TypeAdapter for this type."), i12);
        }
        if (enumC13121yM2779e != EnumC13121y.ALLOW) {
            return new C1106b(AbstractC0073a.m161m("Unable to create instance of ", rawType, "; ReflectionAccessFilter does not permit using reflection or Unsafe. Register an InstanceCreator or a TypeAdapter for this type or adjust the access filter to allow using reflection."), i12);
        }
        if (this.f811b) {
            return new C0254l(5, rawType);
        }
        String strM161m = AbstractC0073a.m161m("Unable to create instance of ", rawType, "; usage of JDK Unsafe is disabled. Registering an InstanceCreator or a TypeAdapter for this type, adding a no-args constructor, or enabling usage of JDK Unsafe may fix this problem.");
        if (rawType.getDeclaredConstructors().length == 0) {
            strM161m = AbstractC10177l0.m19441g(strM161m, " Or adjust your R8 configuration to keep the no-args constructor of the class.");
        }
        return new C1106b(strM161m, i12);
    }

    /* JADX INFO: renamed from: j */
    public LinkedBlockingQueue m587j(int i11) {
        LinkedBlockingQueue linkedBlockingQueueM264H;
        boolean z9 = this.f811b;
        if (z9) {
            if (z9) {
                ((C1143a) ((C0080h) this.f812c).f202b).getWritableDatabase().delete("logs_v2", AbstractC8471a.m17547h(System.currentTimeMillis() - (((long) 5) * SCSConfiguration.LVM_SCS_ENDPOINT_READ_EXPIRED_TIME_MS), "timestamp <= "), null);
            }
            if (i11 <= 0) {
                linkedBlockingQueueM264H = ((C0080h) this.f812c).m264H("select * from logs_v2");
            } else {
                C0080h c0080h = (C0080h) this.f812c;
                c0080h.getClass();
                linkedBlockingQueueM264H = c0080h.m264H("select * from logs_v2 LIMIT " + i11);
            }
        } else {
            linkedBlockingQueueM264H = (LinkedBlockingQueue) ((C0009b) this.f813d).f33b;
        }
        if (!linkedBlockingQueueM264H.isEmpty()) {
            StringBuilder sb2 = new StringBuilder("get log from ");
            sb2.append(this.f811b ? "Database " : "Queue ");
            sb2.append("(");
            sb2.append(linkedBlockingQueueM264H.size());
            sb2.append(")");
            AbstractC10217o7.m19478d(sb2.toString());
        }
        return linkedBlockingQueueM264H;
    }

    /* JADX INFO: renamed from: l */
    public void m588l(C1890l4 c1890l4) {
        for (C1890l4 c1890l5 : Collections.unmodifiableList(Arrays.asList(c1890l4.f7787L))) {
            if (((Set) this.f812c).add(c1890l5)) {
                m588l(c1890l5);
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public void m589m(C3295d c3295d) {
        if (this.f811b) {
            ((C0080h) this.f812c).m258B(c3295d);
            return;
        }
        LinkedBlockingQueue linkedBlockingQueue = (LinkedBlockingQueue) ((C0009b) this.f813d).f33b;
        if (linkedBlockingQueue.offer(c3295d)) {
            return;
        }
        AbstractC10217o7.m19476b("QueueManager", "queue size over. remove oldest log");
        linkedBlockingQueue.poll();
        linkedBlockingQueue.offer(c3295d);
    }

    /* JADX INFO: renamed from: n */
    public AbstractC1902m4 m590n(String str, AbstractC1902m4 abstractC1902m4, EnumC1782c4 enumC1782c4) {
        AbstractC1902m4 abstractC1902m4M585h;
        String string;
        if (str.startsWith(".")) {
            string = str.substring(1);
            abstractC1902m4M585h = m585h(string, enumC1782c4);
        } else {
            int iIndexOf = str.indexOf(46);
            String strSubstring = iIndexOf == -1 ? str : str.substring(0, iIndexOf);
            StringBuilder sb2 = new StringBuilder(abstractC1902m4.mo3899d());
            while (true) {
                int iLastIndexOf = sb2.lastIndexOf(".");
                if (iLastIndexOf == -1) {
                    abstractC1902m4M585h = m585h(str, enumC1782c4);
                    string = str;
                    break;
                }
                int i11 = iLastIndexOf + 1;
                sb2.setLength(i11);
                sb2.append(strSubstring);
                AbstractC1902m4 abstractC1902m4M585h2 = m585h(sb2.toString(), EnumC1782c4.AGGREGATES_ONLY);
                if (abstractC1902m4M585h2 != null) {
                    if (iIndexOf != -1) {
                        sb2.setLength(i11);
                        sb2.append(str);
                        abstractC1902m4M585h = m585h(sb2.toString(), enumC1782c4);
                    } else {
                        abstractC1902m4M585h = abstractC1902m4M585h2;
                    }
                    string = sb2.toString();
                    break;
                }
                sb2.setLength(iLastIndexOf);
            }
        }
        if (abstractC1902m4M585h != null) {
            return abstractC1902m4M585h;
        }
        if (!this.f811b || enumC1782c4 != EnumC1782c4.TYPES_ONLY) {
            throw new C1794d4(abstractC1902m4, AbstractC2834b.m8493j("\"", str, "\" is not defined."));
        }
        AbstractC1950q4.f7989a.warning("The descriptor for message type \"" + str + "\" cannot be found and a placeholder is created for it");
        C1757a4 c1757a4 = new C1757a4(string);
        ((Set) this.f812c).add(c1757a4.f7412f);
        return c1757a4;
    }

    /* JADX INFO: renamed from: o */
    public void m591o(ArrayList arrayList) {
        if (!arrayList.isEmpty() && this.f811b) {
            SQLiteDatabase writableDatabase = ((C1143a) ((C0080h) this.f812c).f202b).getWritableDatabase();
            writableDatabase.beginTransaction();
            try {
                int size = arrayList.size();
                int i11 = 0;
                while (size > 0) {
                    int i12 = 900;
                    if (size < 900) {
                        i12 = size;
                    }
                    int i13 = i11 + i12;
                    List listSubList = arrayList.subList(i11, i13);
                    writableDatabase.delete("logs_v2", ("_id IN(" + new String(new char[listSubList.size() - 1]).replaceAll("\u0000", "?,")) + "?)", (String[]) listSubList.toArray(new String[0]));
                    size -= i12;
                    i11 = i13;
                }
                arrayList.clear();
                writableDatabase.setTransactionSuccessful();
            } catch (Exception e2) {
                AbstractC10217o7.m19482h("failed to delete" + e2.getMessage());
            } finally {
                writableDatabase.endTransaction();
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public void m592p(boolean z9) {
        C9127w1 c9127w1 = (C9127w1) this.f813d;
        c9127w1.f37907m.execute(new RunnableC0519a1(c9127w1, (C9107t1) this.f812c, z9));
    }

    /* JADX INFO: renamed from: q */
    public void m593q(C8668t1 c8668t1, InterfaceC9099s0 interfaceC9099s0) {
        C9127w1 c9127w1 = (C9127w1) this.f813d;
        c9127w1.f37904j.mo17718v(EnumC8614c.INFO, "{0} SHUTDOWN with {1}", ((C9107t1) this.f812c).mo17721e(), C9127w1.m18441i(c8668t1));
        this.f811b = true;
        c9127w1.f37907m.execute(new RunnableC0104p(this, interfaceC9099s0, c8668t1, 6, false));
    }

    /* JADX INFO: renamed from: r */
    public void m594r() {
        AbstractC12580pf.m22117n("transportShutdown() must be called before transportTerminated().", this.f811b);
        C9127w1 c9127w1 = (C9127w1) this.f813d;
        AbstractC8618d abstractC8618d = c9127w1.f37904j;
        EnumC8614c enumC8614c = EnumC8614c.INFO;
        C9107t1 c9107t1 = (C9107t1) this.f812c;
        abstractC8618d.mo17718v(enumC8614c, "{0} Terminated", c9107t1.mo17721e());
        ExecutorC8686z1 executorC8686z1 = c9127w1.f37907m;
        executorC8686z1.execute(new RunnableC0519a1(c9127w1, c9107t1, false));
        Iterator it = c9127w1.f37906l.iterator();
        if (!it.hasNext()) {
            executorC8686z1.execute(new RunnableC9114u1(this, 1));
        } else {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            c9107t1.getAttributes();
            throw null;
        }
    }

    public String toString() {
        switch (this.f810a) {
            case 1:
                return ((Map) this.f812c).toString();
            case 2:
            default:
                return super.toString();
            case 3:
                return "JavaTypeEnhancementState(jsr305=" + ((C4334u) this.f812c) + ", getReportLevelForAnnotation=" + ((C4075x) this.f813d) + ')';
        }
    }

    public C0275a(C4334u c4334u, C4075x c4075x) {
        this.f810a = 3;
        this.f812c = c4334u;
        this.f813d = c4075x;
        this.f811b = c4334u.f21639d || c4075x.invoke(AbstractC4331r.f21627a) == EnumC4310b0.IGNORE;
    }

    public C0275a(Context context, boolean z9) {
        this.f810a = 0;
        if (z9) {
            this.f812c = new C0080h(context);
        }
        C0009b c0009b = new C0009b(6, false);
        c0009b.f33b = new LinkedBlockingQueue(25);
        this.f813d = c0009b;
        this.f811b = z9;
    }

    public C0275a() {
        this.f810a = 4;
        this.f811b = false;
        this.f812c = new HashMap();
        this.f813d = new LinkedBlockingQueue();
    }

    public C0275a(Map map, boolean z9, List list) {
        this.f810a = 1;
        this.f812c = map;
        this.f811b = z9;
        this.f813d = list;
    }

    public C0275a(C9127w1 c9127w1, C9107t1 c9107t1) {
        this.f810a = 5;
        this.f813d = c9127w1;
        this.f811b = false;
        this.f812c = c9107t1;
    }

    public C0275a(C1890l4[] c1890l4Arr) {
        this.f810a = 2;
        this.f813d = new HashMap();
        this.f812c = Collections.newSetFromMap(new IdentityHashMap(c1890l4Arr.length));
        this.f811b = true;
        for (C1890l4 c1890l4 : c1890l4Arr) {
            ((Set) this.f812c).add(c1890l4);
            m588l(c1890l4);
        }
        for (C1890l4 c1890l5 : (Set) this.f812c) {
            try {
                m583e(c1890l5, c1890l5.f7789c.m4247P());
            } catch (C1794d4 e2) {
                throw new AssertionError(e2);
            }
        }
    }
}
