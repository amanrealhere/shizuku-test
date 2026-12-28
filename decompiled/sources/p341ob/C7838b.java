package p341ob;

import cc.AbstractC1625g;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.io.FilterInputStream;
import p372pb.C8214b;

/* JADX INFO: renamed from: ob.b */
/* JADX INFO: loaded from: classes.dex */
public final class C7838b extends FilterInputStream {

    /* JADX INFO: renamed from: a */
    public boolean f32660a;

    public C7838b(C8214b c8214b) {
        super(c8214b);
        this.f32660a = false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f32660a || ((FilterInputStream) this).in == null) {
            return;
        }
        try {
            int i11 = AbstractC1625g.f6575a;
            while (read(new byte[SpenSettingSelectionInfo.FIND_TYPE_PAINTING]) != -1) {
            }
            ((FilterInputStream) this).in.close();
        } finally {
            this.f32660a = true;
        }
    }
}
