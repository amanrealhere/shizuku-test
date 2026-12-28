package p147fd;

import gd.C5130a;
import java.sql.Timestamp;
import java.util.Date;
import p610zc.AbstractC13102g0;
import p610zc.C13107k;
import p610zc.InterfaceC13104h0;

/* JADX INFO: renamed from: fd.c */
/* JADX INFO: loaded from: classes.dex */
public class C4730c implements InterfaceC13104h0 {
    @Override // p610zc.InterfaceC13104h0
    /* JADX INFO: renamed from: a */
    public final AbstractC13102g0 mo2773a(C13107k c13107k, C5130a c5130a) {
        if (c5130a.getRawType() == Timestamp.class) {
            return new C4731d(c13107k.m22574g(Date.class));
        }
        return null;
    }
}
