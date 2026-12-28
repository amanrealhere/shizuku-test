package p495v3;

import android.os.Build;
import android.util.Log;
import java.util.Locale;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p458ta.InterfaceC9782a;

/* JADX INFO: renamed from: v3.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10659a {

    /* JADX INFO: renamed from: a */
    public static final boolean f42561a;

    static {
        String TYPE = Build.TYPE;
        AbstractC6405j.m14277e(TYPE, "TYPE");
        String lowerCase = TYPE.toLowerCase(Locale.ROOT);
        AbstractC6405j.m14277e(lowerCase, "toLowerCase(...)");
        f42561a = lowerCase.equals("eng") || lowerCase.equals("userdebug");
    }

    /* JADX INFO: renamed from: a */
    public static final void m20000a(InterfaceC9782a interfaceC9782a, String msg) {
        AbstractC6405j.m14278f(interfaceC9782a, "<this>");
        AbstractC6405j.m14278f(msg, "msg");
        String version = interfaceC9782a.getVersion();
        if (f42561a) {
            StringBuilder sbM170v = AbstractC0073a.m170v(version);
            sbM170v.append(interfaceC9782a.getPrefix());
            sbM170v.append('.');
            sbM170v.append(interfaceC9782a.getLogTag());
            Log.d(sbM170v.toString(), msg);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m20001b(InterfaceC9782a interfaceC9782a, String msg) {
        AbstractC6405j.m14278f(interfaceC9782a, "<this>");
        AbstractC6405j.m14278f(msg, "msg");
        StringBuilder sbM170v = AbstractC0073a.m170v(interfaceC9782a.getVersion());
        sbM170v.append(interfaceC9782a.getPrefix());
        sbM170v.append('.');
        sbM170v.append(interfaceC9782a.getLogTag());
        Log.e(sbM170v.toString(), msg);
    }

    /* JADX INFO: renamed from: c */
    public static final void m20002c(InterfaceC9782a interfaceC9782a, String msg) {
        AbstractC6405j.m14278f(interfaceC9782a, "<this>");
        AbstractC6405j.m14278f(msg, "msg");
        StringBuilder sbM170v = AbstractC0073a.m170v(interfaceC9782a.getVersion());
        sbM170v.append(interfaceC9782a.getPrefix());
        sbM170v.append('.');
        sbM170v.append(interfaceC9782a.getLogTag());
        Log.i(sbM170v.toString(), msg);
    }

    /* JADX INFO: renamed from: d */
    public static final void m20003d(InterfaceC9782a interfaceC9782a, String msg) {
        AbstractC6405j.m14278f(interfaceC9782a, "<this>");
        AbstractC6405j.m14278f(msg, "msg");
        StringBuilder sbM170v = AbstractC0073a.m170v(interfaceC9782a.getVersion());
        sbM170v.append(interfaceC9782a.getPrefix());
        sbM170v.append('.');
        sbM170v.append(interfaceC9782a.getLogTag());
        Log.w(sbM170v.toString(), msg);
    }
}
