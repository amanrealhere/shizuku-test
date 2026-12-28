package p399qn;

import android.util.Log;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import p004a3.AbstractC0073a;
import p306m8.C7238b;
import p324nn.AbstractC7563a;
import p324nn.AbstractC7566d;
import p324nn.C7568f;
import p324nn.InterfaceC7564b;
import p348on.C7884b;
import p348on.C7886d;
import p522w9.AbstractC11099hg;
import p545x9.AbstractC11663a9;
import p545x9.AbstractC11864r6;
import p590yn.AbstractC12815a;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: qn.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8596b {

    /* JADX INFO: renamed from: c */
    public static final Object f36263c = new Object();

    /* JADX INFO: renamed from: a */
    public final C7884b f36264a;

    /* JADX INFO: renamed from: b */
    public final C7238b f36265b;

    public AbstractC8596b(AbstractC11864r6... abstractC11864r6Arr) {
        C7568f c7568f;
        String strVersion;
        String strName;
        boolean zAccountRequired;
        boolean zPlatformConfigurationRequired;
        boolean zDrsSupported;
        new HashMap();
        InterfaceC8600f interfaceC8600f = (InterfaceC8600f) getClass().getAnnotation(InterfaceC8600f.class);
        if (interfaceC8600f == null) {
            try {
                c7568f = new C7568f((InterfaceC8600f) getClass().getSuperclass().getAnnotation(InterfaceC8600f.class));
            } catch (Throwable th2) {
                th2.printStackTrace();
                c7568f = new C7568f(null, AbstractC7563a.m16099a(th2));
            }
            interfaceC8600f = (InterfaceC8600f) c7568f.f31666d;
        }
        if (interfaceC8600f != null) {
            strVersion = interfaceC8600f.version();
            strName = interfaceC8600f.name();
            zAccountRequired = interfaceC8600f.accountRequired();
            zDrsSupported = interfaceC8600f.drsSupported();
            interfaceC8600f.domain();
            zPlatformConfigurationRequired = interfaceC8600f.platformConfigurationRequired();
        } else {
            strVersion = "0";
            strName = "none";
            zAccountRequired = true;
            zPlatformConfigurationRequired = false;
            zDrsSupported = false;
        }
        String simpleName = getClass().getSimpleName();
        StringBuilder sb2 = new StringBuilder("[SCSPSDK][");
        Object obj = AbstractC7566d.f31664b.f21324b;
        String strM167s = AbstractC0073a.m167s(sb2, simpleName, "]");
        StringBuilder sbM17555p = AbstractC8471a.m17555p("name: ", strName, ", version : ", strVersion, ", isAccountRequiredFeature = ");
        sbM17555p.append(zAccountRequired);
        sbM17555p.append(", isDrsSupported = ");
        sbM17555p.append(zDrsSupported);
        sbM17555p.append(", platformConfigurationRequire = ");
        sbM17555p.append(zPlatformConfigurationRequired);
        String string = sbM17555p.toString();
        if (string != null) {
            Log.i(strM167s, string);
        }
        AbstractC11663a9.m20950a(zAccountRequired).mo18606b();
        C7884b c7884b = new C7884b(strName, strVersion, zAccountRequired, zDrsSupported);
        this.f36264a = c7884b;
        if (abstractC11864r6Arr.length > 0) {
            AbstractC11864r6 abstractC11864r6 = abstractC11864r6Arr[0];
            throw null;
        }
        final int i11 = 0;
        AbstractC11099hg.m20405b(new InterfaceC7564b(this) { // from class: qn.a

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ AbstractC8596b f36262b;

            {
                this.f36262b = this;
            }

            @Override // p324nn.InterfaceC7564b
            public final void run() throws NoSuchMethodException {
                C7568f c7568f2;
                int i12 = i11;
                AbstractC8596b abstractC8596b = this.f36262b;
                switch (i12) {
                    case 0:
                        Constructor declaredConstructor = AbstractC12815a.class.getDeclaredConstructor(null);
                        declaredConstructor.setAccessible(true);
                        String simpleName2 = abstractC8596b.getClass().getSimpleName();
                        StringBuilder sb3 = new StringBuilder("[SCSPSDK][");
                        Object obj2 = AbstractC7566d.f31664b.f21324b;
                        String strM167s2 = AbstractC0073a.m167s(sb3, simpleName2, "]");
                        String string2 = declaredConstructor.toString();
                        if (string2 != null) {
                            Log.i(strM167s2, string2);
                        }
                        try {
                            if (declaredConstructor.newInstance(null) != null) {
                                throw new ClassCastException();
                            }
                            c7568f2 = new C7568f(null);
                            if (c7568f2.f31666d != null) {
                                throw new ClassCastException();
                            }
                            return;
                        } catch (Throwable th3) {
                            th3.printStackTrace();
                            c7568f2 = new C7568f(null, AbstractC7563a.m16099a(th3));
                        }
                        break;
                    default:
                        abstractC8596b.getClass();
                        synchronized (AbstractC8596b.f36263c) {
                            try {
                                abstractC8596b.f36265b.m15562o();
                            } catch (C7886d e2) {
                                if (e2.f32799a == 40100002) {
                                    abstractC8596b.f36265b.m15562o();
                                }
                            }
                            break;
                        }
                        return;
                }
            }
        }, false);
        this.f36265b = new C7238b(c7884b);
        if (zPlatformConfigurationRequired && zAccountRequired) {
            final int i12 = 1;
            AbstractC11099hg.m20405b(new InterfaceC7564b(this) { // from class: qn.a

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ AbstractC8596b f36262b;

                {
                    this.f36262b = this;
                }

                @Override // p324nn.InterfaceC7564b
                public final void run() throws NoSuchMethodException {
                    C7568f c7568f2;
                    int i13 = i12;
                    AbstractC8596b abstractC8596b = this.f36262b;
                    switch (i13) {
                        case 0:
                            Constructor declaredConstructor = AbstractC12815a.class.getDeclaredConstructor(null);
                            declaredConstructor.setAccessible(true);
                            String simpleName2 = abstractC8596b.getClass().getSimpleName();
                            StringBuilder sb3 = new StringBuilder("[SCSPSDK][");
                            Object obj2 = AbstractC7566d.f31664b.f21324b;
                            String strM167s2 = AbstractC0073a.m167s(sb3, simpleName2, "]");
                            String string2 = declaredConstructor.toString();
                            if (string2 != null) {
                                Log.i(strM167s2, string2);
                            }
                            try {
                                if (declaredConstructor.newInstance(null) != null) {
                                    throw new ClassCastException();
                                }
                                c7568f2 = new C7568f(null);
                                if (c7568f2.f31666d != null) {
                                    throw new ClassCastException();
                                }
                                return;
                            } catch (Throwable th3) {
                                th3.printStackTrace();
                                c7568f2 = new C7568f(null, AbstractC7563a.m16099a(th3));
                            }
                            break;
                        default:
                            abstractC8596b.getClass();
                            synchronized (AbstractC8596b.f36263c) {
                                try {
                                    abstractC8596b.f36265b.m15562o();
                                } catch (C7886d e2) {
                                    if (e2.f32799a == 40100002) {
                                        abstractC8596b.f36265b.m15562o();
                                    }
                                }
                                break;
                            }
                            return;
                    }
                }
            }, false);
        }
    }
}
