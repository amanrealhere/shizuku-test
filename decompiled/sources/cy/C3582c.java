package cy;

import ai.C0261d;
import java.util.LinkedHashMap;
import p021ay.InterfaceC0905m0;
import p233j4.FileObserverC6080r0;

/* JADX INFO: renamed from: cy.c */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3582c implements InterfaceC0905m0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19409a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f19410b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f19411c;

    public /* synthetic */ C3582c(int i11, Object obj, Object obj2) {
        this.f19409a = i11;
        this.f19410b = obj;
        this.f19411c = obj2;
    }

    @Override // p021ay.InterfaceC0905m0
    public final void dispose() {
        switch (this.f19409a) {
            case 0:
                C3583d c3583d = (C3583d) this.f19410b;
                c3583d.f19412c.removeCallbacks((Runnable) this.f19411c);
                return;
            default:
                String str = (String) this.f19410b;
                C0261d c0261d = (C0261d) this.f19411c;
                synchronized (FileObserverC6080r0.f27115b) {
                    LinkedHashMap linkedHashMap = FileObserverC6080r0.f27116c;
                    FileObserverC6080r0 fileObserverC6080r0 = (FileObserverC6080r0) linkedHashMap.get(str);
                    if (fileObserverC6080r0 != null) {
                        fileObserverC6080r0.f27117a.remove(c0261d);
                        if (fileObserverC6080r0.f27117a.isEmpty()) {
                            linkedHashMap.remove(str);
                            fileObserverC6080r0.stopWatching();
                        }
                    }
                    break;
                }
                return;
        }
    }
}
