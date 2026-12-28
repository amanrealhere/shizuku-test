package com.samsung.android.app.smartcapture.solution.solutionadapter.embedding.clip;

import android.content.Context;
import android.graphics.Bitmap;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.solution.util.TFLiteModelInfo;
import com.samsung.android.app.smartcapture.solution.util.TFLiteModelLoader;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import l50.InterfaceC6618a;
import my.C7414b;
import n50.C7489a;
import n50.C7490b;
import o50.C7831m;
import org.tensorflow.lite.EnumC7962a;
import org.tensorflow.lite.Interpreter;
import p021ay.AbstractC0878d0;
import p115e8.C4208e;
import p271kx.C6455o;
import p405qu.C8703g;
import p50.C8173b;
import p50.C8174c;
import p50.EnumC8172a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/embedding/clip/ClipImageEncoder;", "", "Companion", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ClipImageEncoder {

    /* JADX INFO: renamed from: h */
    public static final float[] f17016h;

    /* JADX INFO: renamed from: i */
    public static final float[] f17017i;

    /* JADX INFO: renamed from: j */
    public static final EnumC7962a f17018j;

    /* JADX INFO: renamed from: k */
    public static Interpreter f17019k;

    /* JADX INFO: renamed from: l */
    public static final C7414b f17020l;

    /* JADX INFO: renamed from: a */
    public final Context f17021a;

    /* JADX INFO: renamed from: b */
    public final LoggerBase f17022b;

    /* JADX INFO: renamed from: c */
    public int f17023c;

    /* JADX INFO: renamed from: d */
    public int f17024d;

    /* JADX INFO: renamed from: e */
    public final int f17025e;

    /* JADX INFO: renamed from: f */
    public final int f17026f;

    /* JADX INFO: renamed from: g */
    public final int f17027g;

    @Metadata(m14255d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\tR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/embedding/clip/ClipImageEncoder$Companion;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "", "IMAGE_MEAN", "[F", "IMAGE_STD", "Lorg/tensorflow/lite/a;", "INPUT_IMAGE_TYPE", "Lorg/tensorflow/lite/a;", "OUTPUT_IMAGE_TYPE", "Lorg/tensorflow/lite/Interpreter;", "interpreter", "Lorg/tensorflow/lite/Interpreter;", "Lkotlinx/coroutines/sync/Mutex;", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
        f17016h = new float[]{0.48145467f, 0.4578275f, 0.40821072f};
        f17017i = new float[]{0.26862955f, 0.2613026f, 0.2757771f};
        f17018j = EnumC7962a.UINT8;
        f17020l = new C7414b();
    }

    public ClipImageEncoder(Context context) {
        AbstractC6405j.m14278f(context, "context");
        this.f17021a = context;
        Logger.f13199a.getClass();
        this.f17022b = Logger.Companion.m6513b("ClipImageEncoder");
        this.f17025e = 197;
        this.f17026f = 256;
        this.f17027g = 512;
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m8087a(ClipImageEncoder clipImageEncoder) {
        clipImageEncoder.getClass();
        if (f17019k == null) {
            try {
                TFLiteModelLoader tFLiteModelLoader = TFLiteModelLoader.f17651a;
                Context context = clipImageEncoder.f17021a;
                String modelName = TFLiteModelInfo.TinyCLipVisionEncoder.getModelName();
                tFLiteModelLoader.getClass();
                Interpreter interpreterM8306a = TFLiteModelLoader.m8306a(context, modelName, true, false);
                f17019k = interpreterM8306a;
                int[] iArrMo17023a = interpreterM8306a.m17009a().mo17023a();
                if (iArrMo17023a != null) {
                    int i11 = iArrMo17023a[1];
                    clipImageEncoder.f17023c = i11;
                    int i12 = iArrMo17023a[2];
                    clipImageEncoder.f17024d = i12;
                    if (i11 == 3) {
                        clipImageEncoder.f17023c = i12;
                        clipImageEncoder.f17024d = iArrMo17023a[3];
                    }
                }
            } catch (Exception e2) {
                clipImageEncoder.f17022b.mo6510b(AbstractC2834b.m8492i("Error loading CLIPImageEncoder model: ", e2.getMessage()), new Object[0]);
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static final C7831m m8088b(ClipImageEncoder clipImageEncoder, Bitmap bitmap) {
        Bitmap bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, true);
        AbstractC6405j.m14277e(bitmapCopy, "copy(...)");
        C7831m c7831m = new C7831m(f17018j);
        C6455o c6455o = new C6455o(19);
        c6455o.m14351e(new C8173b(clipImageEncoder.f17024d, clipImageEncoder.f17023c, EnumC8172a.BILINEAR));
        c6455o.m14351e(new C8174c(new C7490b()));
        c6455o.m14351e(new C8174c(new C7490b(f17016h, f17017i)));
        c6455o.m14351e(new C8174c(new C7489a(EnumC7962a.FLOAT32)));
        ArrayList arrayList = (ArrayList) c6455o.f28242b;
        Collections.unmodifiableMap((HashMap) c6455o.f28243c);
        c7831m.f32641b = new C4208e(bitmapCopy);
        Iterator it = arrayList.iterator();
        Object objApply = c7831m;
        while (it.hasNext()) {
            objApply = ((InterfaceC6618a) it.next()).apply(objApply);
        }
        C7831m c7831m2 = (C7831m) objApply;
        bitmapCopy.recycle();
        return c7831m2;
    }

    /* JADX INFO: renamed from: c */
    public final void m8089c() throws Throwable {
        AbstractC0878d0.m2349G(C8703g.f36530a, new ClipImageEncoder$close$1(this, null));
    }

    /* JADX INFO: renamed from: d */
    public final float[] m8090d(Bitmap bitmap) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        return (float[]) AbstractC0878d0.m2349G(C8703g.f36530a, new ClipImageEncoder$encodeImage$1(this, bitmap, null));
    }

    /* JADX INFO: renamed from: e */
    public final Pair m8091e(Bitmap bitmap) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        return (Pair) AbstractC0878d0.m2349G(C8703g.f36530a, new ClipImageEncoder$getModelEmbeddings$1(this, bitmap, null));
    }

    /* JADX INFO: renamed from: f */
    public final void m8092f() {
        ((Boolean) AbstractC0878d0.m2349G(C8703g.f36530a, new ClipImageEncoder$initialize$1(this, null))).getClass();
    }
}
