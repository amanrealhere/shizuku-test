package io.ktor.utils.p222io;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.WeakHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6864m;
import mu.AbstractC7329l;
import p004a3.C0079g;
import p021ay.InterfaceC0931v;
import p522w9.AbstractC11267qe;
import p578y9.AbstractC12670uf;

/* JADX INFO: renamed from: io.ktor.utils.io.q0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5805q0 {

    /* JADX INFO: renamed from: a */
    public static final int f26257a = m13379a(-1, Throwable.class);

    /* JADX INFO: renamed from: b */
    public static final ReentrantReadWriteLock f26258b = new ReentrantReadWriteLock();

    /* JADX INFO: renamed from: c */
    public static final WeakHashMap f26259c = new WeakHashMap();

    /* JADX INFO: renamed from: a */
    public static final int m13379a(int i11, Class cls) {
        Object objM20541a;
        AbstractC12670uf.m22195e(cls);
        int i12 = 0;
        do {
            try {
                Field[] declaredFields = cls.getDeclaredFields();
                AbstractC6405j.m14277e(declaredFields, "declaredFields");
                int i13 = 0;
                for (Field field : declaredFields) {
                    if (!Modifier.isStatic(field.getModifiers())) {
                        i13++;
                    }
                }
                i12 += i13;
                cls = cls.getSuperclass();
            } catch (Throwable th2) {
                objM20541a = AbstractC11267qe.m20541a(th2);
            }
        } while (cls != null);
        objM20541a = Integer.valueOf(i12);
        Object objValueOf = Integer.valueOf(i11);
        if (objM20541a instanceof C6864m) {
            objM20541a = objValueOf;
        }
        return ((Number) objM20541a).intValue();
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0112 A[EDGE_INSN: B:105:0x0112->B:64:0x0112 BREAK  A[LOOP:3: B:41:0x00b1->B:108:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:? A[LOOP:3: B:41:0x00b1->B:108:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x00d3  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static final Throwable m13380b(Throwable exception, Throwable cause) {
        Object objM20541a;
        C5801o0 c5801o0;
        WeakHashMap weakHashMap = f26259c;
        AbstractC6405j.m14278f(exception, "exception");
        AbstractC6405j.m14278f(cause, "cause");
        if (exception instanceof InterfaceC0931v) {
            try {
                objM20541a = ((InterfaceC0931v) exception).mo2332a();
            } catch (Throwable th2) {
                objM20541a = AbstractC11267qe.m20541a(th2);
            }
            return (Throwable) (objM20541a instanceof C6864m ? null : objM20541a);
        }
        ReentrantReadWriteLock reentrantReadWriteLock = f26258b;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        lock.lock();
        try {
            Function1 function1 = (Function1) weakHashMap.get(exception.getClass());
            lock.unlock();
            if (function1 != null) {
                return (Throwable) function1.invoke(exception);
            }
            int i11 = 0;
            if (f26257a != m13379a(0, exception.getClass())) {
                ReentrantReadWriteLock.ReadLock lock2 = reentrantReadWriteLock.readLock();
                int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
                for (int i12 = 0; i12 < readHoldCount; i12++) {
                    lock2.unlock();
                }
                ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
                writeLock.lock();
                try {
                    weakHashMap.put(exception.getClass(), C5803p0.f26241c);
                    while (i11 < readHoldCount) {
                        lock2.lock();
                        i11++;
                    }
                    return null;
                } finally {
                    while (i11 < readHoldCount) {
                        lock2.lock();
                        i11++;
                    }
                    writeLock.unlock();
                }
            }
            Constructor<?>[] constructors = exception.getClass().getConstructors();
            AbstractC6405j.m14277e(constructors, "exception.javaClass.constructors");
            C5801o0 c5801o1 = null;
            for (Constructor constructor : AbstractC7329l.m15677K(constructors, new C0079g(12))) {
                AbstractC6405j.m14277e(constructor, "constructor");
                Class<?>[] parameterTypes = constructor.getParameterTypes();
                int length = parameterTypes.length;
                if (length != 0) {
                    if (length == 1) {
                        Class<?> cls = parameterTypes[0];
                        if (AbstractC6405j.m14274b(cls, Throwable.class)) {
                            c5801o0 = new C5801o0(constructor, 1);
                        } else if (AbstractC6405j.m14274b(cls, String.class)) {
                            c5801o0 = new C5801o0(constructor, 2);
                        } else {
                            c5801o1 = null;
                        }
                    } else if (length == 2 && AbstractC6405j.m14274b(parameterTypes[0], String.class) && AbstractC6405j.m14274b(parameterTypes[1], Throwable.class)) {
                        c5801o0 = new C5801o0(constructor, 0);
                    } else {
                        c5801o1 = null;
                    }
                    if (c5801o1 != null) {
                        break;
                    }
                } else {
                    c5801o0 = new C5801o0(constructor, 3);
                }
                c5801o1 = c5801o0;
                if (c5801o1 != null) {
                    break;
                    break;
                }
            }
            ReentrantReadWriteLock.ReadLock lock3 = reentrantReadWriteLock.readLock();
            int readHoldCount2 = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
            for (int i13 = 0; i13 < readHoldCount2; i13++) {
                lock3.unlock();
            }
            ReentrantReadWriteLock.WriteLock writeLock2 = reentrantReadWriteLock.writeLock();
            writeLock2.lock();
            try {
                weakHashMap.put(exception.getClass(), c5801o1 == null ? C5803p0.f26242d : c5801o1);
                while (i11 < readHoldCount2) {
                    lock3.lock();
                    i11++;
                }
                writeLock2.unlock();
                if (c5801o1 != null) {
                    return (Throwable) c5801o1.invoke(cause);
                }
                return null;
            } catch (Throwable th3) {
                while (i11 < readHoldCount2) {
                    lock3.lock();
                    i11++;
                }
                writeLock2.unlock();
                throw th3;
            }
        } catch (Throwable th4) {
            lock.unlock();
            throw th4;
        }
    }
}
