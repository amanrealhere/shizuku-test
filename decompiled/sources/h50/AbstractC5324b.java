package h50;

import i50.C5645b;
import j50.AbstractC6104e;
import j50.C6100a;
import j50.C6101b;
import j50.C6102c;
import j50.C6103d;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.LinkedBlockingQueue;
import org.slf4j.ILoggerFactory;
import org.slf4j.impl.StaticLoggerBinder;
import p016an.C0275a;

/* JADX INFO: renamed from: h50.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5324b {

    /* JADX INFO: renamed from: a */
    public static volatile int f24698a;

    /* JADX INFO: renamed from: b */
    public static final C0275a f24699b = new C0275a();

    /* JADX INFO: renamed from: c */
    public static final C6101b f24700c = new C6101b();

    /* JADX INFO: renamed from: d */
    public static final boolean f24701d;

    /* JADX INFO: renamed from: e */
    public static final String[] f24702e;

    /* JADX INFO: renamed from: f */
    public static final String f24703f;

    static {
        String property;
        try {
            property = System.getProperty("slf4j.detectLoggerNameMismatch");
        } catch (SecurityException unused) {
            property = null;
        }
        f24701d = property == null ? false : property.equalsIgnoreCase("true");
        f24702e = new String[]{"1.6", "1.7"};
        f24703f = "org/slf4j/impl/StaticLoggerBinder.class";
    }

    /* JADX INFO: renamed from: a */
    public static final void m12799a() {
        LinkedHashSet linkedHashSetM12800b;
        try {
            try {
                try {
                    if (m12804f()) {
                        linkedHashSetM12800b = null;
                    } else {
                        linkedHashSetM12800b = m12800b();
                        m12807i(linkedHashSetM12800b);
                    }
                    StaticLoggerBinder.getSingleton();
                    f24698a = 3;
                    m12806h(linkedHashSetM12800b);
                    m12805g();
                } catch (NoClassDefFoundError e2) {
                    String message = e2.getMessage();
                    if (message == null || (!message.contains("org/slf4j/impl/StaticLoggerBinder") && !message.contains("org.slf4j.impl.StaticLoggerBinder"))) {
                        f24698a = 2;
                        System.err.println("Failed to instantiate SLF4J LoggerFactory");
                        System.err.println("Reported exception:");
                        e2.printStackTrace();
                        throw e2;
                    }
                    f24698a = 4;
                    AbstractC6104e.m13878b("Failed to load class \"org.slf4j.impl.StaticLoggerBinder\".");
                    AbstractC6104e.m13878b("Defaulting to no-operation (NOP) logger implementation");
                    AbstractC6104e.m13878b("See http://www.slf4j.org/codes.html#StaticLoggerBinder for further details.");
                    m12805g();
                }
            } catch (Exception e11) {
                f24698a = 2;
                System.err.println("Failed to instantiate SLF4J LoggerFactory");
                System.err.println("Reported exception:");
                e11.printStackTrace();
                throw new IllegalStateException("Unexpected initialization failure", e11);
            } catch (NoSuchMethodError e12) {
                String message2 = e12.getMessage();
                if (message2 != null && message2.contains("org.slf4j.impl.StaticLoggerBinder.getSingleton()")) {
                    f24698a = 2;
                    AbstractC6104e.m13878b("slf4j-api 1.6.x (or later) is incompatible with this binding.");
                    AbstractC6104e.m13878b("Your binding is version 1.5.5 or earlier.");
                    AbstractC6104e.m13878b("Upgrade your binding to version 1.6.x.");
                }
                throw e12;
            }
        } catch (Throwable th2) {
            m12805g();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public static LinkedHashSet m12800b() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        try {
            ClassLoader classLoader = AbstractC5324b.class.getClassLoader();
            String str = f24703f;
            Enumeration<URL> systemResources = classLoader == null ? ClassLoader.getSystemResources(str) : classLoader.getResources(str);
            while (systemResources.hasMoreElements()) {
                linkedHashSet.add(systemResources.nextElement());
            }
            return linkedHashSet;
        } catch (IOException e2) {
            System.err.println("Error getting resources from path");
            System.err.println("Reported exception:");
            e2.printStackTrace();
            return linkedHashSet;
        }
    }

    /* JADX INFO: renamed from: c */
    public static ILoggerFactory m12801c() {
        if (f24698a == 0) {
            synchronized (AbstractC5324b.class) {
                try {
                    if (f24698a == 0) {
                        f24698a = 1;
                        m12799a();
                        if (f24698a == 3) {
                            m12808j();
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        int i11 = f24698a;
        if (i11 == 1) {
            return f24699b;
        }
        if (i11 == 2) {
            throw new IllegalStateException("org.slf4j.LoggerFactory in failed state. Original exception was thrown EARLIER. See also http://www.slf4j.org/codes.html#unsuccessfulInit");
        }
        if (i11 == 3) {
            return StaticLoggerBinder.getSingleton().getLoggerFactory();
        }
        if (i11 == 4) {
            return f24700c;
        }
        throw new IllegalStateException("Unreachable code");
    }

    /* JADX INFO: renamed from: d */
    public static InterfaceC5323a m12802d(Class cls) {
        int i11;
        InterfaceC5323a interfaceC5323aM12803e = m12803e(cls.getName());
        if (f24701d) {
            C6103d c6103d = AbstractC6104e.f27193a;
            Class cls2 = null;
            if (c6103d == null) {
                if (AbstractC6104e.f27194b) {
                    c6103d = null;
                } else {
                    try {
                        c6103d = new C6103d();
                    } catch (SecurityException unused) {
                        c6103d = null;
                    }
                    AbstractC6104e.f27193a = c6103d;
                    AbstractC6104e.f27194b = true;
                }
            }
            if (c6103d != null) {
                Class[] classContext = c6103d.getClassContext();
                String name = AbstractC6104e.class.getName();
                int i12 = 0;
                while (i12 < classContext.length && !name.equals(classContext[i12].getName())) {
                    i12++;
                }
                if (i12 >= classContext.length || (i11 = i12 + 2) >= classContext.length) {
                    throw new IllegalStateException("Failed to find org.slf4j.helpers.Util or its caller in the stack; this should not happen");
                }
                cls2 = classContext[i11];
            }
            if (cls2 != null && !cls2.isAssignableFrom(cls)) {
                AbstractC6104e.m13878b("Detected logger name mismatch. Given name: \"" + interfaceC5323aM12803e.getName() + "\"; computed name: \"" + cls2.getName() + "\".");
                AbstractC6104e.m13878b("See http://www.slf4j.org/codes.html#loggerNameMismatch for an explanation");
            }
        }
        return interfaceC5323aM12803e;
    }

    /* JADX INFO: renamed from: e */
    public static InterfaceC5323a m12803e(String str) {
        return m12801c().mo582b(str);
    }

    /* JADX INFO: renamed from: f */
    public static boolean m12804f() {
        String property;
        try {
            property = System.getProperty("java.vendor.url");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            return false;
        }
        return property.toLowerCase().contains("android");
    }

    /* JADX INFO: renamed from: g */
    public static void m12805g() {
        C0275a c0275a = f24699b;
        synchronized (c0275a) {
            try {
                c0275a.f811b = true;
                for (C6102c c6102c : new ArrayList(((HashMap) c0275a.f812c).values())) {
                    c6102c.f27187b = m12803e(c6102c.f27186a);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        LinkedBlockingQueue linkedBlockingQueue = (LinkedBlockingQueue) f24699b.f813d;
        int size = linkedBlockingQueue.size();
        ArrayList<C5645b> arrayList = new ArrayList(128);
        int i11 = 0;
        while (linkedBlockingQueue.drainTo(arrayList, 128) != 0) {
            for (C5645b c5645b : arrayList) {
                if (c5645b != null) {
                    C6102c c6102c2 = c5645b.f25731a;
                    String str = c6102c2.f27186a;
                    if (c6102c2.f27187b == null) {
                        throw new IllegalStateException("Delegate logger cannot be null at this state.");
                    }
                    if (!(c6102c2.f27187b instanceof C6100a)) {
                        if (!c6102c2.m13876f()) {
                            AbstractC6104e.m13878b(str);
                        } else if (c6102c2.m13876f()) {
                            try {
                                c6102c2.f27189d.invoke(c6102c2.f27187b, c5645b);
                            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException unused) {
                            }
                        }
                    }
                }
                int i12 = i11 + 1;
                if (i11 == 0) {
                    if (c5645b.f25731a.m13876f()) {
                        AbstractC6104e.m13878b("A number (" + size + ") of logging calls during the initialization phase have been intercepted and are");
                        AbstractC6104e.m13878b("now being replayed. These are subject to the filtering rules of the underlying logging system.");
                        AbstractC6104e.m13878b("See also http://www.slf4j.org/codes.html#replay");
                    } else if (!(c5645b.f25731a.f27187b instanceof C6100a)) {
                        AbstractC6104e.m13878b("The following set of substitute loggers may have been accessed");
                        AbstractC6104e.m13878b("during the initialization phase. Logging calls during this");
                        AbstractC6104e.m13878b("phase were not honored. However, subsequent logging calls to these");
                        AbstractC6104e.m13878b("loggers will work as normally expected.");
                        AbstractC6104e.m13878b("See also http://www.slf4j.org/codes.html#substituteLogger");
                    }
                }
                i11 = i12;
            }
            arrayList.clear();
        }
        C0275a c0275a2 = f24699b;
        ((HashMap) c0275a2.f812c).clear();
        ((LinkedBlockingQueue) c0275a2.f813d).clear();
    }

    /* JADX INFO: renamed from: h */
    public static void m12806h(LinkedHashSet linkedHashSet) {
        if (linkedHashSet == null || linkedHashSet.size() <= 1) {
            return;
        }
        AbstractC6104e.m13878b("Actual binding is of type [" + StaticLoggerBinder.getSingleton().getLoggerFactoryClassStr() + "]");
    }

    /* JADX INFO: renamed from: i */
    public static void m12807i(LinkedHashSet linkedHashSet) {
        if (linkedHashSet.size() > 1) {
            AbstractC6104e.m13878b("Class path contains multiple SLF4J bindings.");
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                AbstractC6104e.m13878b("Found binding in [" + ((URL) it.next()) + "]");
            }
            AbstractC6104e.m13878b("See http://www.slf4j.org/codes.html#multiple_bindings for an explanation.");
        }
    }

    /* JADX INFO: renamed from: j */
    public static final void m12808j() {
        try {
            String str = StaticLoggerBinder.REQUESTED_API_VERSION;
            boolean z9 = false;
            for (String str2 : f24702e) {
                if (str.startsWith(str2)) {
                    z9 = true;
                }
            }
            if (z9) {
                return;
            }
            AbstractC6104e.m13878b("The requested version " + str + " by your slf4j binding is not compatible with " + Arrays.asList(f24702e).toString());
            AbstractC6104e.m13878b("See http://www.slf4j.org/codes.html#version_mismatch for further details.");
        } catch (NoSuchFieldError unused) {
        } catch (Throwable th2) {
            System.err.println("Unexpected problem occured during version sanity check");
            System.err.println("Reported exception:");
            th2.printStackTrace();
        }
    }
}
