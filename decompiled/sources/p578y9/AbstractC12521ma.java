package p578y9;

import android.provider.Settings;
import java.lang.reflect.Method;
import p545x9.AbstractC11804m6;

/* JADX INFO: renamed from: y9.ma */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12521ma {
    /* JADX INFO: renamed from: a */
    public static String m22029a() {
        Method methodM21105d = AbstractC11804m6.m21105d(Settings.System.class, "hidden_SEM_PEN_HOVERING", new Class[0]);
        Object objM21109h = methodM21105d != null ? AbstractC11804m6.m21109h(null, methodM21105d, new Object[0]) : null;
        return objM21109h instanceof String ? (String) objM21109h : "pen_hovering";
    }
}
