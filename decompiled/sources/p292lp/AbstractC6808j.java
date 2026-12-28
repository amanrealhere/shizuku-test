package p292lp;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.sync.Mutex;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import my.C7414b;
import nu.C7654d;
import p099dq.AbstractC4012c;
import p403qr.C8677w1;
import p403qr.EnumC8665s1;
import p522w9.AbstractC11267qe;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12172v;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: lp.j */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6808j {

    /* JADX INFO: renamed from: a */
    public static final ConcurrentHashMap f29637a = new ConcurrentHashMap();

    /* JADX WARN: Code duplicated, block: B:19:0x0098  */
    /* JADX WARN: Code duplicated, block: B:21:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:28:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:33:0x0102  */
    /* JADX WARN: Code duplicated, block: B:36:0x0117 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:37:0x0118  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0102 -> B:34:0x010b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: a */
    public static final java.lang.Object m14987a(java.util.List r17, java.lang.String r18, androidx.room.C0656l r19, java.lang.String r20, kotlin.jvm.functions.Function1 r21, boolean r22, kotlin.jvm.functions.Function2 r23, su.AbstractC9529c r24) {
        /*
            Method dump skipped, instruction units count: 375
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p292lp.AbstractC6808j.m14987a(java.util.List, java.lang.String, androidx.room.l, java.lang.String, kotlin.jvm.functions.Function1, boolean, kotlin.jvm.functions.Function2, su.c):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Iterable, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v1, types: [nu.d] */
    /* JADX INFO: renamed from: b */
    public static final C7654d m14988b(List list, String str, String str2, boolean z9) {
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(AbstractC12165o.m21669X((String) it.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        List listM15712B = AbstractC7332o.m15712B(arrayList2);
        if (listM15712B.isEmpty()) {
            if (str.length() <= 0) {
                throw new IllegalStateException(("No " + str2 + " endpoints configured").toString());
            }
            listM15712B = AbstractC7333p.m15779i(str);
        }
        ?? arrayList3 = new ArrayList();
        for (Object obj2 : listM15712B) {
            if (!AbstractC6405j.m14274b((String) obj2, str)) {
                arrayList3.add(obj2);
            }
        }
        if (z9) {
            arrayList3 = AbstractC7332o.m15768y0(arrayList3);
            Collections.shuffle(arrayList3);
        }
        ?? M15775e = AbstractC7333p.m15775e();
        if (str.length() > 0 && listM15712B.contains(str)) {
            M15775e.add(str);
        }
        M15775e.addAll(arrayList3);
        return AbstractC7333p.m15773c(M15775e);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m14989c(Throwable cause) {
        AbstractC6405j.m14278f(cause, "cause");
        if (cause instanceof IOException) {
            String message = cause.getMessage();
            if (message == null) {
                message = "";
            }
            if (!AbstractC12172v.m21694o(message, "HTTP 429:", false)) {
                return true;
            }
        } else if (cause instanceof C8677w1) {
            EnumC8665s1 enumC8665s1 = ((C8677w1) cause).f36480a.f36460a;
            AbstractC6405j.m14277e(enumC8665s1, "getCode(...)");
            if (enumC8665s1 == EnumC8665s1.UNAVAILABLE) {
                return true;
            }
        } else {
            Throwable cause2 = cause.getCause();
            if (cause2 != null) {
                return m14989c(cause2);
            }
        }
        return false;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(6:58|33|34|56|35|(0)(1:38)) */
    /* JADX WARN: Code duplicated, block: B:23:0x009f  */
    /* JADX WARN: Code duplicated, block: B:25:0x00af  */
    /* JADX WARN: Code duplicated, block: B:32:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:38:0x010a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x0122  */
    /* JADX WARN: Code duplicated, block: B:44:0x0167  */
    /* JADX WARN: Code duplicated, block: B:50:0x0170 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x0172  */
    /* JADX WARN: Code duplicated, block: B:53:0x018d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x010b, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x010c, code lost:
    
        r14 = r10;
        r10 = r1;
        r1 = r13;
        r13 = r9;
        r9 = r8;
        r8 = r11;
        r11 = r12;
        r12 = r14;
        r14 = r0;
        r0 = r15;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:43:0x0122, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:51:0x0172, please report this as an issue */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x010c -> B:41:0x0116). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m14990d(List list, String str, Function1 function1, String str2, Function1 function2, Function2 function3, AbstractC9529c abstractC9529c) {
        C6804h c6804h;
        String str3;
        C6804h c6804h2;
        List list2;
        Exception exc;
        Iterator itListIterator;
        Function1 function4;
        Function2 function5;
        int i11;
        Function1 function6;
        Function1 function7;
        Mutex mutex;
        Function1 function8;
        Function2 function9;
        String str4;
        Iterator it;
        String str5;
        int i12;
        Object objInvoke;
        int i13;
        String str6;
        Object c7414b;
        Object objPutIfAbsent;
        if (abstractC9529c instanceof C6804h) {
            c6804h = (C6804h) abstractC9529c;
            int i14 = c6804h.f29622h2;
            if ((i14 & Integer.MIN_VALUE) != 0) {
                c6804h.f29622h2 = i14 - Integer.MIN_VALUE;
            } else {
                c6804h = new C6804h(abstractC9529c);
            }
        } else {
            c6804h = new C6804h(abstractC9529c);
        }
        Object obj = c6804h.f29616V1;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i15 = c6804h.f29622h2;
        int i16 = 2;
        int i17 = 1;
        Mutex mutex2 = null;
        if (i15 == 0) {
            AbstractC11267qe.m20542b(obj);
            str3 = str2;
            C7654d c7654dM14988b = m14988b(list, str, str3, false);
            c6804h2 = c6804h;
            list2 = c7654dM14988b;
            exc = null;
            itListIterator = c7654dM14988b.listIterator(0);
            function4 = function2;
            function5 = function3;
            i11 = 0;
            function6 = function1;
            if (itListIterator.hasNext()) {
                if (exc == null) {
                    throw exc;
                }
                throw new IllegalStateException((str3 + " endpoint failover ended without an error despite non-empty endpoints").toString());
            }
            i13 = i11 + 1;
            str6 = (String) itListIterator.next();
            ConcurrentHashMap concurrentHashMap = f29637a;
            c7414b = concurrentHashMap.get(str3);
            if (c7414b == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(str3, (c7414b = new C7414b()))) != null) {
                c7414b = objPutIfAbsent;
            }
            mutex = (Mutex) c7414b;
            c6804h2.f29620e = function6;
            c6804h2.f29621f = str3;
            c6804h2.f29623s = function4;
            c6804h2.f29612H = function5;
            c6804h2.f29613L = list2;
            c6804h2.f29614M = itListIterator;
            c6804h2.f29615Q = str6;
            c6804h2.f29617X = mutex;
            c6804h2.f29618Y = i13;
            c6804h2.f29619Z = i11;
            c6804h2.f29622h2 = i17;
            if (mutex.mo14314a(c6804h2) != enumC9174a) {
                function8 = function4;
                c6804h = c6804h2;
                it = itListIterator;
                str4 = str3;
                str5 = str6;
                function9 = function5;
                i12 = i11;
                i11 = i13;
                function7 = function6;
                function7.invoke(str5);
                mutex.mo14315d(mutex2);
                c6804h.f29620e = function7;
                c6804h.f29621f = str4;
                c6804h.f29623s = function8;
                c6804h.f29612H = function9;
                c6804h.f29613L = list2;
                c6804h.f29614M = it;
                c6804h.f29615Q = str5;
                c6804h.f29617X = mutex2;
                c6804h.f29618Y = i11;
                c6804h.f29619Z = i12;
                c6804h.f29622h2 = i16;
                objInvoke = function9.invoke(str5, c6804h);
                if (objInvoke == enumC9174a) {
                    return objInvoke;
                }
            }
            return enumC9174a;
        }
        if (i15 == 1) {
            i12 = c6804h.f29619Z;
            i11 = c6804h.f29618Y;
            Mutex mutex3 = c6804h.f29617X;
            String str7 = c6804h.f29615Q;
            Iterator it2 = c6804h.f29614M;
            List list3 = c6804h.f29613L;
            function9 = c6804h.f29612H;
            function8 = c6804h.f29623s;
            String str8 = c6804h.f29621f;
            function7 = c6804h.f29620e;
            AbstractC11267qe.m20542b(obj);
            mutex = mutex3;
            str5 = str7;
            it = it2;
            list2 = list3;
            str4 = str8;
            function7.invoke(str5);
            mutex.mo14315d(mutex2);
            c6804h.f29620e = function7;
            c6804h.f29621f = str4;
            c6804h.f29623s = function8;
            c6804h.f29612H = function9;
            c6804h.f29613L = list2;
            c6804h.f29614M = it;
            c6804h.f29615Q = str5;
            c6804h.f29617X = mutex2;
            c6804h.f29618Y = i11;
            c6804h.f29619Z = i12;
            c6804h.f29622h2 = i16;
            objInvoke = function9.invoke(str5, c6804h);
            if (objInvoke == enumC9174a) {
                return enumC9174a;
            }
            return objInvoke;
        }
        if (i15 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i12 = c6804h.f29619Z;
        i11 = c6804h.f29618Y;
        String str9 = c6804h.f29615Q;
        Iterator it3 = c6804h.f29614M;
        List list4 = c6804h.f29613L;
        Function2 function10 = c6804h.f29612H;
        Function1 function11 = c6804h.f29623s;
        String str10 = c6804h.f29621f;
        Function1 function12 = c6804h.f29620e;
        try {
            try {
                AbstractC11267qe.m20542b(obj);
                return obj;
            } catch (Exception e2) {
                Exception exc2 = e2;
                function6 = function12;
                C6804h c6804h3 = c6804h;
                function4 = function11;
                List list5 = list4;
                String str11 = str9;
                str3 = str10;
                Iterator it4 = it3;
                if (!((Boolean) function4.invoke(exc2)).booleanValue()) {
                    throw exc2;
                }
                AbstractC4012c.m11454f("EndpointFailover", str3 + " endpoint " + str11 + " failed (" + (i12 + i17) + "/" + list5.size() + "): " + exc2.getMessage(), null);
                mutex2 = null;
                c6804h2 = c6804h3;
                function5 = function10;
                list2 = list5;
                itListIterator = it4;
                exc = exc2;
                i16 = 2;
                i17 = 1;
                if (itListIterator.hasNext()) {
                    if (exc == null) {
                        throw exc;
                    }
                    throw new IllegalStateException((str3 + " endpoint failover ended without an error despite non-empty endpoints").toString());
                }
                i13 = i11 + 1;
                str6 = (String) itListIterator.next();
                ConcurrentHashMap concurrentHashMap2 = f29637a;
                c7414b = concurrentHashMap2.get(str3);
                if (c7414b == null) {
                    c7414b = objPutIfAbsent;
                }
                mutex = (Mutex) c7414b;
                c6804h2.f29620e = function6;
                c6804h2.f29621f = str3;
                c6804h2.f29623s = function4;
                c6804h2.f29612H = function5;
                c6804h2.f29613L = list2;
                c6804h2.f29614M = itListIterator;
                c6804h2.f29615Q = str6;
                c6804h2.f29617X = mutex;
                c6804h2.f29618Y = i13;
                c6804h2.f29619Z = i11;
                c6804h2.f29622h2 = i17;
                if (mutex.mo14314a(c6804h2) != enumC9174a) {
                    function8 = function4;
                    c6804h = c6804h2;
                    it = itListIterator;
                    str4 = str3;
                    str5 = str6;
                    function9 = function5;
                    i12 = i11;
                    i11 = i13;
                    function7 = function6;
                    try {
                        function7.invoke(str5);
                        mutex.mo14315d(mutex2);
                        c6804h.f29620e = function7;
                        c6804h.f29621f = str4;
                        c6804h.f29623s = function8;
                        c6804h.f29612H = function9;
                        c6804h.f29613L = list2;
                        c6804h.f29614M = it;
                        c6804h.f29615Q = str5;
                        c6804h.f29617X = mutex2;
                        c6804h.f29618Y = i11;
                        c6804h.f29619Z = i12;
                        c6804h.f29622h2 = i16;
                        objInvoke = function9.invoke(str5, c6804h);
                        if (objInvoke == enumC9174a) {
                            return objInvoke;
                        }
                    } catch (Throwable th2) {
                        mutex.mo14315d(mutex2);
                        throw th2;
                    }
                }
                return enumC9174a;
            }
        } catch (CancellationException e11) {
            throw e11;
        }
    }
}
