package p563xu;

import androidx.fragment.app.C0436e0;
import java.io.File;
import java.util.ArrayDeque;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7312b;
import p534wx.C11561i;

/* JADX INFO: renamed from: xu.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C12099g extends AbstractC7312b {

    /* JADX INFO: renamed from: c */
    public final ArrayDeque f46023c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C11561i f46024d;

    public C12099g(C11561i c11561i) {
        this.f46024d = c11561i;
        ArrayDeque arrayDeque = new ArrayDeque();
        this.f46023c = arrayDeque;
        File rootFile = (File) c11561i.f44675b;
        if (rootFile.isDirectory()) {
            arrayDeque.push(m21530b(rootFile));
        } else if (!rootFile.isFile()) {
            this.f30898a = 2;
        } else {
            AbstractC6405j.m14278f(rootFile, "rootFile");
            arrayDeque.push(new C12096d(rootFile));
        }
    }

    @Override // mu.AbstractC7312b
    /* JADX INFO: renamed from: a */
    public final void mo15636a() {
        File file;
        while (true) {
            ArrayDeque arrayDeque = this.f46023c;
            AbstractC12100h abstractC12100h = (AbstractC12100h) arrayDeque.peek();
            if (abstractC12100h == null) {
                file = null;
                break;
            }
            File fileMo21529a = abstractC12100h.mo21529a();
            if (fileMo21529a == null) {
                arrayDeque.pop();
            } else {
                if (fileMo21529a.equals(abstractC12100h.f46025a) || !fileMo21529a.isDirectory() || arrayDeque.size() >= Integer.MAX_VALUE) {
                    file = fileMo21529a;
                    break;
                }
                arrayDeque.push(m21530b(fileMo21529a));
            }
        }
        if (file == null) {
            this.f30898a = 2;
        } else {
            this.f30899b = file;
            this.f30898a = 1;
        }
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC12094b m21530b(File rootDir) {
        int i11 = AbstractC12098f.f46022a[((EnumC12101i) this.f46024d.f44676c).ordinal()];
        if (i11 == 1) {
            AbstractC6405j.m14278f(rootDir, "rootDir");
            return new C12097e(rootDir);
        }
        if (i11 != 2) {
            throw new C0436e0(7);
        }
        AbstractC6405j.m14278f(rootDir, "rootDir");
        return new C12095c(rootDir);
    }
}
