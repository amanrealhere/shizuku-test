package p578y9;

import android.content.Context;
import p494v2.C10643d;
import p494v2.C10650k;
import p518w2.AbstractC10922b;
import p518w2.InterfaceC10921a;

/* JADX INFO: renamed from: y9.aa */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12306aa {
    /* JADX INFO: renamed from: a */
    public static final C10643d m21836a(Context context) {
        float f11 = context.getResources().getConfiguration().fontScale;
        float f12 = context.getResources().getDisplayMetrics().density;
        InterfaceC10921a interfaceC10921aM20310a = AbstractC10922b.m20310a(f11);
        if (interfaceC10921aM20310a == null) {
            interfaceC10921aM20310a = new C10650k(f11);
        }
        return new C10643d(f12, f11, interfaceC10921aM20310a);
    }
}
