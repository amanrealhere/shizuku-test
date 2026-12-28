package p233j4;

import android.os.FileObserver;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: j4.r0 */
/* JADX INFO: loaded from: classes.dex */
public final class FileObserverC6080r0 extends FileObserver {

    /* JADX INFO: renamed from: b */
    public static final Object f27115b = new Object();

    /* JADX INFO: renamed from: c */
    public static final LinkedHashMap f27116c = new LinkedHashMap();

    /* JADX INFO: renamed from: a */
    public final CopyOnWriteArrayList f27117a;

    public FileObserverC6080r0(String str) {
        super(str, 128);
        this.f27117a = new CopyOnWriteArrayList();
    }

    @Override // android.os.FileObserver
    public final void onEvent(int i11, String str) {
        Iterator it = this.f27117a.iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(str);
        }
    }
}
