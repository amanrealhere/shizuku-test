package androidx.room;

import af.C0244b;
import ag.C0255a;
import androidx.lifecycle.C0548l0;
import androidx.room.concurrent.CloseBarrier;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kn.AbstractC6381g;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7313b0;
import mu.AbstractC7325h0;
import mu.C7341x;
import nu.C7660j;
import p004a3.AbstractC0073a;
import p008a7.C0154r0;
import p021ay.AbstractC0878d0;
import p021ay.C0868a0;
import p115e8.C4206c;
import p257k3.AbstractC6317a;
import p522w9.AbstractC11267qe;
import q00.AbstractC8471a;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: androidx.room.o1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0667o1 {

    /* JADX INFO: renamed from: l */
    public static final String[] f3261l = {"INSERT", "UPDATE", "DELETE"};

    /* JADX INFO: renamed from: a */
    public final RoomDatabase f3262a;

    /* JADX INFO: renamed from: b */
    public final HashMap f3263b;

    /* JADX INFO: renamed from: c */
    public final HashMap f3264c;

    /* JADX INFO: renamed from: d */
    public final boolean f3265d;

    /* JADX INFO: renamed from: e */
    public final C0656l f3266e;

    /* JADX INFO: renamed from: g */
    public final String[] f3268g;

    /* JADX INFO: renamed from: h */
    public final C0682w f3269h;

    /* JADX INFO: renamed from: i */
    public final C4206c f3270i;

    /* JADX INFO: renamed from: j */
    public final AtomicBoolean f3271j = new AtomicBoolean(false);

    /* JADX INFO: renamed from: k */
    public Function0 f3272k = new C0244b(3);

    /* JADX INFO: renamed from: f */
    public final LinkedHashMap f3267f = new LinkedHashMap();

    public C0667o1(RoomDatabase roomDatabase, HashMap map, HashMap map2, String[] strArr, boolean z9, C0656l c0656l) {
        String lowerCase;
        this.f3262a = roomDatabase;
        this.f3263b = map;
        this.f3264c = map2;
        this.f3265d = z9;
        this.f3266e = c0656l;
        int length = strArr.length;
        String[] strArr2 = new String[length];
        for (int i11 = 0; i11 < length; i11++) {
            String str = strArr[i11];
            Locale locale = Locale.ROOT;
            String lowerCase2 = str.toLowerCase(locale);
            AbstractC6405j.m14277e(lowerCase2, "toLowerCase(...)");
            this.f3267f.put(lowerCase2, Integer.valueOf(i11));
            String str2 = (String) this.f3263b.get(strArr[i11]);
            if (str2 != null) {
                lowerCase = str2.toLowerCase(locale);
                AbstractC6405j.m14277e(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            if (lowerCase != null) {
                lowerCase2 = lowerCase;
            }
            strArr2[i11] = lowerCase2;
        }
        this.f3268g = strArr2;
        for (Map.Entry entry : this.f3263b.entrySet()) {
            String str3 = (String) entry.getValue();
            Locale locale2 = Locale.ROOT;
            String lowerCase3 = str3.toLowerCase(locale2);
            AbstractC6405j.m14277e(lowerCase3, "toLowerCase(...)");
            if (this.f3267f.containsKey(lowerCase3)) {
                String lowerCase4 = ((String) entry.getKey()).toLowerCase(locale2);
                AbstractC6405j.m14277e(lowerCase4, "toLowerCase(...)");
                LinkedHashMap linkedHashMap = this.f3267f;
                linkedHashMap.put(lowerCase4, AbstractC7313b0.m15637d(lowerCase3, linkedHashMap));
            }
        }
        this.f3269h = new C0682w(this.f3268g.length);
        this.f3270i = new C4206c(this.f3268g.length);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m2079a(C0667o1 c0667o1, InterfaceC0688z interfaceC0688z, AbstractC9529c abstractC9529c) {
        C0634d1 c0634d1;
        if (abstractC9529c instanceof C0634d1) {
            c0634d1 = (C0634d1) abstractC9529c;
            int i11 = c0634d1.f3141H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c0634d1.f3141H = i11 - Integer.MIN_VALUE;
            } else {
                c0634d1 = new C0634d1(c0667o1, abstractC9529c);
            }
        } else {
            c0634d1 = new C0634d1(c0667o1, abstractC9529c);
        }
        Object objMo2098a = c0634d1.f3143f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c0634d1.f3141H;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objMo2098a);
            C0255a c0255a = new C0255a(7);
            c0634d1.f3142e = interfaceC0688z;
            c0634d1.f3141H = 1;
            objMo2098a = interfaceC0688z.mo2098a("SELECT * FROM room_table_modification_log WHERE invalidated = 1", c0255a, c0634d1);
            if (objMo2098a != enumC9174a) {
            }
            return enumC9174a;
        }
        if (i12 != 1) {
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Set set = (Set) c0634d1.f3142e;
            AbstractC11267qe.m20542b(objMo2098a);
            return set;
        }
        interfaceC0688z = (InterfaceC0688z) c0634d1.f3142e;
        AbstractC11267qe.m20542b(objMo2098a);
        Set set2 = (Set) objMo2098a;
        if (!set2.isEmpty()) {
            c0634d1.f3142e = set2;
            c0634d1.f3141H = 2;
            if (AbstractC6381g.m14241a(interfaceC0688z, "UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1", c0634d1) == enumC9174a) {
                return enumC9174a;
            }
        }
        return set2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX INFO: renamed from: b */
    public static final Object m2080b(C0667o1 c0667o1, AbstractC9529c abstractC9529c) throws Throwable {
        C0646h1 c0646h1;
        CloseBarrier closeBarrier;
        RoomDatabase roomDatabase = c0667o1.f3262a;
        if (abstractC9529c instanceof C0646h1) {
            c0646h1 = (C0646h1) abstractC9529c;
            int i11 = c0646h1.f3182H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c0646h1.f3182H = i11 - Integer.MIN_VALUE;
            } else {
                c0646h1 = new C0646h1(c0667o1, abstractC9529c);
            }
        } else {
            c0646h1 = new C0646h1(c0667o1, abstractC9529c);
        }
        Object obj = c0646h1.f3184f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c0646h1.f3182H;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            CloseBarrier closeBarrier$room_runtime = roomDatabase.getCloseBarrier$room_runtime();
            boolean zM2064a = closeBarrier$room_runtime.m2064a();
            C7341x c7341x = C7341x.f30923a;
            if (!zM2064a) {
                return c7341x;
            }
            try {
                if (!c0667o1.f3271j.compareAndSet(true, false)) {
                    closeBarrier$room_runtime.m2065b();
                    return c7341x;
                }
                if (!((Boolean) c0667o1.f3272k.invoke()).booleanValue()) {
                    closeBarrier$room_runtime.m2065b();
                    return c7341x;
                }
                C0649i1 c0649i1 = new C0649i1(c0667o1, null, 1);
                c0646h1.f3183e = closeBarrier$room_runtime;
                c0646h1.f3182H = 1;
                Object objUseConnection = roomDatabase.useConnection(false, c0649i1, c0646h1);
                if (objUseConnection == enumC9174a) {
                    return enumC9174a;
                }
                closeBarrier = closeBarrier$room_runtime;
                obj = objUseConnection;
            } catch (Throwable th2) {
                th = th2;
                closeBarrier = closeBarrier$room_runtime;
                closeBarrier.m2065b();
                throw th;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            closeBarrier = c0646h1.f3183e;
            try {
                AbstractC11267qe.m20542b(obj);
            } catch (Throwable th3) {
                th = th3;
                closeBarrier.m2065b();
                throw th;
            }
        }
        Set set = (Set) obj;
        if (!set.isEmpty()) {
            c0667o1.f3270i.m11610R(set);
            c0667o1.f3266e.invoke(set);
        }
        closeBarrier.m2065b();
        return set;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x008d  */
    /* JADX WARN: Code duplicated, block: B:23:0x0093  */
    /* JADX WARN: Code duplicated, block: B:24:0x0096  */
    /* JADX WARN: Code duplicated, block: B:29:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0079, code lost:
    
        if (kn.AbstractC6381g.m14241a(r1, r3, r4) == r5) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00d9, code lost:
    
        if (kn.AbstractC6381g.m14241a(r11, r3, r4) == r5) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00db, code lost:
    
        return r5;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00d9 -> B:28:0x00dc). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m2081c(C0667o1 c0667o1, InterfaceC0631c1 interfaceC0631c1, int i11, AbstractC9529c abstractC9529c) {
        C0652j1 c0652j1;
        int i12;
        int i13;
        String[] strArr;
        InterfaceC0688z interfaceC0688z;
        int i14;
        String str;
        String str2;
        boolean z9;
        InterfaceC0688z interfaceC0688z2 = interfaceC0631c1;
        int i15 = i11;
        c0667o1.getClass();
        if (abstractC9529c instanceof C0652j1) {
            c0652j1 = (C0652j1) abstractC9529c;
            int i16 = c0652j1.f3199Y;
            if ((i16 & Integer.MIN_VALUE) != 0) {
                c0652j1.f3199Y = i16 - Integer.MIN_VALUE;
            } else {
                c0652j1 = new C0652j1(c0667o1, abstractC9529c);
            }
        } else {
            c0652j1 = new C0652j1(c0667o1, abstractC9529c);
        }
        Object obj = c0652j1.f3197Q;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i17 = c0652j1.f3199Y;
        boolean z11 = true;
        if (i17 != 0) {
            if (i17 == 1) {
                int i18 = c0652j1.f3194H;
                InterfaceC0688z interfaceC0688z3 = c0652j1.f3200e;
                AbstractC11267qe.m20542b(obj);
                i15 = i18;
                interfaceC0688z2 = interfaceC0688z3;
            } else {
                if (i17 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i14 = c0652j1.f3196M;
                i13 = c0652j1.f3195L;
                i12 = c0652j1.f3194H;
                strArr = c0652j1.f3202s;
                str = c0652j1.f3201f;
                interfaceC0688z = c0652j1.f3200e;
                AbstractC11267qe.m20542b(obj);
                z9 = true;
            }
            i13++;
            z11 = z9;
            if (i13 < i14) {
                return Unit.f28134a;
            }
            String str3 = strArr[i13];
            if (c0667o1.f3265d) {
                str2 = "TEMP";
            } else {
                str2 = "";
            }
            z9 = z11;
            StringBuilder sbM17555p = AbstractC8471a.m17555p("CREATE ", str2, " TRIGGER IF NOT EXISTS `", "room_table_modification_trigger_" + str + '_' + str3, "` AFTER ");
            AbstractC0073a.m146B(sbM17555p, str3, " ON `", str, "` BEGIN UPDATE room_table_modification_log SET invalidated = 1 WHERE table_id = ");
            String strM14169m = AbstractC6317a.m14169m(sbM17555p, i12, " AND invalidated = 0; END");
            c0652j1.f3200e = interfaceC0688z;
            c0652j1.f3201f = str;
            c0652j1.f3202s = strArr;
            c0652j1.f3194H = i12;
            c0652j1.f3195L = i13;
            c0652j1.f3196M = i14;
            c0652j1.f3199Y = 2;
        } else {
            AbstractC11267qe.m20542b(obj);
            String str4 = "INSERT OR IGNORE INTO room_table_modification_log VALUES(" + i15 + ", 0)";
            c0652j1.f3200e = interfaceC0688z2;
            c0652j1.f3194H = i15;
            c0652j1.f3199Y = 1;
        }
        String str5 = c0667o1.f3268g[i15];
        i12 = i15;
        i13 = 0;
        strArr = f3261l;
        interfaceC0688z = interfaceC0688z2;
        i14 = 3;
        str = str5;
        if (i13 < i14) {
            return Unit.f28134a;
        }
        String str6 = strArr[i13];
        if (c0667o1.f3265d) {
            str2 = "TEMP";
        } else {
            str2 = "";
        }
        z9 = z11;
        StringBuilder sbM17555p2 = AbstractC8471a.m17555p("CREATE ", str2, " TRIGGER IF NOT EXISTS `", "room_table_modification_trigger_" + str + '_' + str6, "` AFTER ");
        AbstractC0073a.m146B(sbM17555p2, str6, " ON `", str, "` BEGIN UPDATE room_table_modification_log SET invalidated = 1 WHERE table_id = ");
        String strM14169m2 = AbstractC6317a.m14169m(sbM17555p2, i12, " AND invalidated = 0; END");
        c0652j1.f3200e = interfaceC0688z;
        c0652j1.f3201f = str;
        c0652j1.f3202s = strArr;
        c0652j1.f3194H = i12;
        c0652j1.f3195L = i13;
        c0652j1.f3196M = i14;
        c0652j1.f3199Y = 2;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0052  */
    /* JADX WARN: Code duplicated, block: B:18:0x0084 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0082 -> B:19:0x0085). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: d */
    public static final java.lang.Object m2082d(androidx.room.C0667o1 r8, androidx.room.InterfaceC0631c1 r9, int r10, su.AbstractC9529c r11) {
        /*
            r8.getClass()
            boolean r0 = r11 instanceof androidx.room.C0655k1
            if (r0 == 0) goto L16
            r0 = r11
            androidx.room.k1 r0 = (androidx.room.C0655k1) r0
            int r1 = r0.f3215X
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f3215X = r1
            goto L1b
        L16:
            androidx.room.k1 r0 = new androidx.room.k1
            r0.<init>(r8, r11)
        L1b:
            java.lang.Object r11 = r0.f3213M
            ru.a r1 = ru.EnumC9174a.COROUTINE_SUSPENDED
            int r2 = r0.f3215X
            r3 = 1
            if (r2 == 0) goto L3e
            if (r2 != r3) goto L36
            int r8 = r0.f3212L
            int r9 = r0.f3211H
            java.lang.String[] r10 = r0.f3218s
            java.lang.String r2 = r0.f3217f
            androidx.room.z r4 = r0.f3216e
            p522w9.AbstractC11267qe.m20542b(r11)
            r11 = r10
            r10 = r4
            goto L85
        L36:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3e:
            p522w9.AbstractC11267qe.m20542b(r11)
            java.lang.String[] r8 = r8.f3268g
            r8 = r8[r10]
            java.lang.String[] r10 = androidx.room.C0667o1.f3261l
            r11 = 0
            r2 = 3
            r7 = r2
            r2 = r8
            r8 = r7
            r7 = r10
            r10 = r9
            r9 = r11
            r11 = r7
        L50:
            if (r9 >= r8) goto L87
            r4 = r11[r9]
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "room_table_modification_trigger_"
            r5.<init>(r6)
            r5.append(r2)
            r6 = 95
            r5.append(r6)
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            java.lang.String r5 = "DROP TRIGGER IF EXISTS `"
            r6 = 96
            java.lang.String r4 = p004a3.AbstractC0073a.m155g(r6, r5, r4)
            r0.f3216e = r10
            r0.f3217f = r2
            r0.f3218s = r11
            r0.f3211H = r9
            r0.f3212L = r8
            r0.f3215X = r3
            java.lang.Object r4 = kn.AbstractC6381g.m14241a(r10, r4, r0)
            if (r4 != r1) goto L85
            return r1
        L85:
            int r9 = r9 + r3
            goto L50
        L87:
            kotlin.Unit r8 = kotlin.Unit.f28134a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.C0667o1.m2082d(androidx.room.o1, androidx.room.c1, int, su.c):java.lang.Object");
    }

    /* JADX INFO: renamed from: e */
    public final void m2083e(Function0 onRefreshScheduled, Function0 onRefreshCompleted) {
        AbstractC6405j.m14278f(onRefreshScheduled, "onRefreshScheduled");
        AbstractC6405j.m14278f(onRefreshCompleted, "onRefreshCompleted");
        if (this.f3271j.compareAndSet(false, true)) {
            onRefreshScheduled.invoke();
            AbstractC0878d0.m2345C(this.f3262a.getCoroutineScope(), new C0868a0("Room Invalidation Tracker Refresh"), null, new C0548l0(this, onRefreshCompleted, null, 1), 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: f */
    public final Object m2084f(AbstractC9529c abstractC9529c) {
        C0658l1 c0658l1;
        CloseBarrier closeBarrier;
        if (abstractC9529c instanceof C0658l1) {
            c0658l1 = (C0658l1) abstractC9529c;
            int i11 = c0658l1.f3225H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c0658l1.f3225H = i11 - Integer.MIN_VALUE;
            } else {
                c0658l1 = new C0658l1(this, abstractC9529c);
            }
        } else {
            c0658l1 = new C0658l1(this, abstractC9529c);
        }
        Object obj = c0658l1.f3227f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c0658l1.f3225H;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            RoomDatabase roomDatabase = this.f3262a;
            CloseBarrier closeBarrier$room_runtime = roomDatabase.getCloseBarrier$room_runtime();
            if (closeBarrier$room_runtime.m2064a()) {
                try {
                    C0154r0 c0154r0 = new C0154r0(this, (Continuation) null, 2);
                    c0658l1.f3226e = closeBarrier$room_runtime;
                    c0658l1.f3225H = 1;
                    if (roomDatabase.useConnection(false, c0154r0, c0658l1) == enumC9174a) {
                        return enumC9174a;
                    }
                    closeBarrier = closeBarrier$room_runtime;
                    closeBarrier.m2065b();
                } catch (Throwable th2) {
                    th = th2;
                    closeBarrier = closeBarrier$room_runtime;
                    closeBarrier.m2065b();
                    throw th;
                }
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            closeBarrier = c0658l1.f3226e;
            try {
                AbstractC11267qe.m20542b(obj);
                closeBarrier.m2065b();
            } catch (Throwable th3) {
                th = th3;
                closeBarrier.m2065b();
                throw th;
            }
        }
        return Unit.f28134a;
    }

    /* JADX INFO: renamed from: g */
    public final Pair m2085g(String[] strArr) {
        C7660j c7660j = new C7660j();
        for (String str : strArr) {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            AbstractC6405j.m14277e(lowerCase, "toLowerCase(...)");
            Set set = (Set) this.f3264c.get(lowerCase);
            if (set != null) {
                c7660j.addAll(set);
            } else {
                c7660j.add(str);
            }
        }
        String[] strArr2 = (String[]) AbstractC7325h0.m15653a(c7660j).toArray(new String[0]);
        int length = strArr2.length;
        int[] iArr = new int[length];
        for (int i11 = 0; i11 < length; i11++) {
            String str2 = strArr2[i11];
            String lowerCase2 = str2.toLowerCase(Locale.ROOT);
            AbstractC6405j.m14277e(lowerCase2, "toLowerCase(...)");
            Integer num = (Integer) this.f3267f.get(lowerCase2);
            if (num == null) {
                throw new IllegalArgumentException("There is no table with name ".concat(str2));
            }
            iArr[i11] = num.intValue();
        }
        return new Pair(strArr2, iArr);
    }
}
