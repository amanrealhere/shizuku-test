package com.samsung.android.app.smartcapture.solution.feature.analyzer;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContext;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.feature.pipeline.PipelineState;
import com.samsung.android.app.smartcapture.solution.feature.pipeline.Snapshot;
import com.samsung.android.app.smartcapture.solution.model.BoundaryEntity;
import com.samsung.android.app.smartcapture.solution.model.BoundaryType;
import com.samsung.android.app.smartcapture.solution.model.IconEntity;
import com.samsung.android.app.smartcapture.solution.model.IconLabel;
import com.samsung.android.app.smartcapture.solution.util.TFLiteModelInfo;
import com.samsung.android.app.smartcapture.solution.util.TFLiteModelLoader;
import com.samsung.android.ocr.AbstractC2834b;
import io.grpc.okhttp.internal.C5699e;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC6405j;
import l50.InterfaceC6618a;
import mu.AbstractC7329l;
import mu.C7339v;
import my.C7414b;
import n50.C7489a;
import o50.C7831m;
import org.tensorflow.lite.EnumC7962a;
import org.tensorflow.lite.Interpreter;
import p115e8.C4208e;
import p200hv.C5478g;
import p200hv.C5479h;
import p257k3.AbstractC6317a;
import p271kx.C6455o;
import p425rk.C8952a;
import p50.C8173b;
import p50.C8174c;
import p50.EnumC8172a;
import p522w9.AbstractC11267qe;
import q50.AbstractC8519b;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/feature/analyzer/IconClassifier;", "Lcom/samsung/android/app/smartcapture/solution/feature/analyzer/Analyzer;", "Companion", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class IconClassifier implements Analyzer {

    /* JADX INFO: renamed from: h */
    public static final EnumC7962a f16428h;

    /* JADX INFO: renamed from: i */
    public static final EnumC7962a f16429i;

    /* JADX INFO: renamed from: j */
    public static final C7414b f16430j;

    /* JADX INFO: renamed from: a */
    public final Context f16431a;

    /* JADX INFO: renamed from: b */
    public final LoggerBase f16432b;

    /* JADX INFO: renamed from: c */
    public Interpreter f16433c;

    /* JADX INFO: renamed from: d */
    public C5699e f16434d;

    /* JADX INFO: renamed from: e */
    public int f16435e;

    /* JADX INFO: renamed from: f */
    public int f16436f;

    /* JADX INFO: renamed from: g */
    public int f16437g;

    @Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/feature/analyzer/IconClassifier$Companion;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "Lkotlinx/coroutines/sync/Mutex;", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
        EnumC7962a enumC7962a = EnumC7962a.UINT8;
        f16428h = enumC7962a;
        f16429i = enumC7962a;
        f16430j = new C7414b();
    }

    public IconClassifier(Context context) {
        AbstractC6405j.m14278f(context, "context");
        this.f16431a = context;
        Logger.f13199a.getClass();
        this.f16432b = Logger.Companion.m6513b("IconClassifier");
    }

    /* JADX INFO: renamed from: g */
    public static Pair m7835g(Bitmap bitmap, Rect rect, float f11) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i11 = rect.left;
        int i12 = rect.top;
        int i13 = rect.right;
        int i14 = rect.bottom;
        float f12 = (i11 + i13) / 2.0f;
        float f13 = (i12 + i14) / 2.0f;
        float fMax = (Math.max(i13 - i11, i14 - i12) * f11) / 2;
        int iMax = Math.max(0, (int) (f12 - fMax));
        int iMax2 = Math.max(0, (int) (f13 - fMax));
        int iMin = Math.min(width, (int) (f12 + fMax));
        int iMin2 = Math.min(height, (int) (f13 + fMax));
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, iMax, iMax2, iMin - iMax, iMin2 - iMax2);
        AbstractC6405j.m14277e(bitmapCreateBitmap, "createBitmap(...)");
        return new Pair(bitmapCreateBitmap, new Rect(iMax, iMax2, iMin, iMin2));
    }

    /* JADX WARN: Code duplicated, block: B:123:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:153:0x01cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:154:0x01f3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x01c0 A[Catch: all -> 0x0134, TryCatch #1 {all -> 0x0134, blocks: (B:19:0x0069, B:27:0x0085, B:28:0x008e, B:34:0x00a0, B:35:0x00a9, B:41:0x00c0, B:42:0x00e4, B:44:0x00ea, B:46:0x0110, B:50:0x0138, B:52:0x0148, B:55:0x014e, B:57:0x0154, B:59:0x015b, B:69:0x01ba, B:71:0x01c0, B:73:0x01c4, B:75:0x01ca, B:76:0x01cd, B:77:0x01f3, B:79:0x01f8, B:92:0x0240, B:94:0x0247, B:95:0x0254, B:97:0x025a, B:100:0x026a, B:105:0x0277, B:107:0x027b, B:108:0x027d, B:111:0x0286, B:122:0x02a5, B:124:0x02ae, B:114:0x028b, B:117:0x0294, B:119:0x029c, B:120:0x029f, B:82:0x020f, B:85:0x0218, B:86:0x0221, B:90:0x023c, B:62:0x0191, B:63:0x0195, B:65:0x019b, B:67:0x01ad, B:126:0x02de, B:128:0x02e2, B:129:0x02ed), top: B:135:0x0069 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x01c4 A[Catch: all -> 0x0134, TryCatch #1 {all -> 0x0134, blocks: (B:19:0x0069, B:27:0x0085, B:28:0x008e, B:34:0x00a0, B:35:0x00a9, B:41:0x00c0, B:42:0x00e4, B:44:0x00ea, B:46:0x0110, B:50:0x0138, B:52:0x0148, B:55:0x014e, B:57:0x0154, B:59:0x015b, B:69:0x01ba, B:71:0x01c0, B:73:0x01c4, B:75:0x01ca, B:76:0x01cd, B:77:0x01f3, B:79:0x01f8, B:92:0x0240, B:94:0x0247, B:95:0x0254, B:97:0x025a, B:100:0x026a, B:105:0x0277, B:107:0x027b, B:108:0x027d, B:111:0x0286, B:122:0x02a5, B:124:0x02ae, B:114:0x028b, B:117:0x0294, B:119:0x029c, B:120:0x029f, B:82:0x020f, B:85:0x0218, B:86:0x0221, B:90:0x023c, B:62:0x0191, B:63:0x0195, B:65:0x019b, B:67:0x01ad, B:126:0x02de, B:128:0x02e2, B:129:0x02ed), top: B:135:0x0069 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x01ca A[Catch: all -> 0x0134, LOOP:4: B:72:0x01c2->B:75:0x01ca, LOOP_END, TryCatch #1 {all -> 0x0134, blocks: (B:19:0x0069, B:27:0x0085, B:28:0x008e, B:34:0x00a0, B:35:0x00a9, B:41:0x00c0, B:42:0x00e4, B:44:0x00ea, B:46:0x0110, B:50:0x0138, B:52:0x0148, B:55:0x014e, B:57:0x0154, B:59:0x015b, B:69:0x01ba, B:71:0x01c0, B:73:0x01c4, B:75:0x01ca, B:76:0x01cd, B:77:0x01f3, B:79:0x01f8, B:92:0x0240, B:94:0x0247, B:95:0x0254, B:97:0x025a, B:100:0x026a, B:105:0x0277, B:107:0x027b, B:108:0x027d, B:111:0x0286, B:122:0x02a5, B:124:0x02ae, B:114:0x028b, B:117:0x0294, B:119:0x029c, B:120:0x029f, B:82:0x020f, B:85:0x0218, B:86:0x0221, B:90:0x023c, B:62:0x0191, B:63:0x0195, B:65:0x019b, B:67:0x01ad, B:126:0x02de, B:128:0x02e2, B:129:0x02ed), top: B:135:0x0069 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    @Override // com.samsung.android.app.smartcapture.solution.feature.analyzer.Analyzer
    /* JADX INFO: renamed from: b */
    public final Object mo7831b(Bitmap bitmap, List list, ScreenAiOption screenAiOption, ScreenAiContext screenAiContext, C8952a c8952a, Continuation continuation) throws Throwable {
        IconClassifier$analyze$1 iconClassifier$analyze$1;
        Bitmap bitmap2;
        ScreenAiOption screenAiOption2;
        List list2;
        C8952a c8952a2;
        C7414b c7414b;
        Object obj;
        Bitmap bitmap3;
        Integer num;
        Object next;
        float fFloatValue;
        Float fValueOf;
        Integer num2;
        Object next2;
        int length;
        int i11;
        String str = " < 178.5";
        LoggerBase loggerBase = this.f16432b;
        if (continuation instanceof IconClassifier$analyze$1) {
            iconClassifier$analyze$1 = (IconClassifier$analyze$1) continuation;
            int i12 = iconClassifier$analyze$1.f16442X;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                iconClassifier$analyze$1.f16442X = i12 - Integer.MIN_VALUE;
            } else {
                iconClassifier$analyze$1 = new IconClassifier$analyze$1(this, (AbstractC9529c) continuation);
            }
        } else {
            iconClassifier$analyze$1 = new IconClassifier$analyze$1(this, (AbstractC9529c) continuation);
        }
        Object obj2 = iconClassifier$analyze$1.f16440M;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i13 = iconClassifier$analyze$1.f16442X;
        int i14 = 1;
        if (i13 == 0) {
            AbstractC11267qe.m20542b(obj2);
            bitmap2 = bitmap;
            iconClassifier$analyze$1.f16443e = bitmap2;
            iconClassifier$analyze$1.f16444f = list;
            screenAiOption2 = screenAiOption;
            iconClassifier$analyze$1.f16445s = screenAiOption2;
            iconClassifier$analyze$1.f16438H = c8952a;
            C7414b c7414b2 = f16430j;
            iconClassifier$analyze$1.f16439L = c7414b2;
            iconClassifier$analyze$1.f16442X = 1;
            if (c7414b2.mo14314a(iconClassifier$analyze$1) == enumC9174a) {
                return enumC9174a;
            }
            list2 = list;
            c8952a2 = c8952a;
            c7414b = c7414b2;
        } else {
            if (i13 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c7414b = iconClassifier$analyze$1.f16439L;
            c8952a2 = iconClassifier$analyze$1.f16438H;
            screenAiOption2 = iconClassifier$analyze$1.f16445s;
            list2 = iconClassifier$analyze$1.f16444f;
            Bitmap bitmap4 = iconClassifier$analyze$1.f16443e;
            AbstractC11267qe.m20542b(obj2);
            bitmap2 = bitmap4;
        }
        try {
            boolean zM7837h = m7837h();
            Unit unit = Unit.f28134a;
            try {
                if (!zM7837h) {
                    c8952a2.invoke(new Snapshot(screenAiOption2, PipelineState.END, C7339v.f30921a, null));
                    c7414b.mo14315d(null);
                    return unit;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : list2) {
                    if (obj3 instanceof BoundaryEntity) {
                        arrayList.add(obj3);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj4 : arrayList) {
                    if (((BoundaryEntity) obj4).f16662c == BoundaryType.ICON) {
                        arrayList2.add(obj4);
                    }
                }
                int i15 = 0;
                loggerBase.mo6511c("iconCandidates: " + arrayList2.size(), new Object[0]);
                ArrayList arrayList3 = new ArrayList();
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    Rect rect = ((BoundaryEntity) it.next()).f16660a;
                    int i16 = rect.right - rect.left;
                    int i17 = i14;
                    int i18 = rect.bottom - rect.top;
                    float fMax = Math.max(i16, i18) / Math.min(i16, i18);
                    if (fMax > 1.8f) {
                        loggerBase.m6514d("Skipping icon with aspect ratio " + fMax + ": " + rect, new Object[i15]);
                        bitmap3 = bitmap2;
                    } else {
                        Bitmap bitmap5 = (Bitmap) m7835g(bitmap2, rect, 1.0f).f28131a;
                        float[] fArrM7836f = m7836f(bitmap5);
                        if (fArrM7836f != null) {
                            int length2 = fArrM7836f.length;
                            while (true) {
                                if (i15 >= length2) {
                                    loggerBase.mo6509a("classification results has less confidences, " + AbstractC7329l.m15680N(fArrM7836f) + str, new Object[0]);
                                    Pair pairM7835g = m7835g(bitmap2, rect, 1.1f);
                                    Bitmap bitmap6 = (Bitmap) pairM7835g.f28131a;
                                    Rect rect2 = (Rect) pairM7835g.f28132b;
                                    if (arrayList2.isEmpty()) {
                                        bitmap3 = bitmap2;
                                        fArrM7836f = m7836f(bitmap6);
                                        if (fArrM7836f != null) {
                                            length = fArrM7836f.length;
                                            i11 = 0;
                                            while (true) {
                                                if (i11 < length) {
                                                    loggerBase.mo6509a("Try extension - classification results has less confidences, " + AbstractC7329l.m15680N(fArrM7836f) + str, new Object[0]);
                                                    bitmap6.recycle();
                                                    bitmap5.recycle();
                                                } else if (fArrM7836f[i11] < 178.5f) {
                                                    i11++;
                                                }
                                            }
                                        }
                                        bitmap6.recycle();
                                    } else {
                                        Iterator it2 = arrayList2.iterator();
                                        while (true) {
                                            if (it2.hasNext()) {
                                                bitmap3 = bitmap2;
                                                if (Rect.intersects(rect2, ((BoundaryEntity) it2.next()).f16660a)) {
                                                    loggerBase.mo6509a("original icon overlapped with expanded icon. skip fallback logic.", new Object[0]);
                                                } else {
                                                    bitmap2 = bitmap3;
                                                }
                                            } else {
                                                bitmap3 = bitmap2;
                                                fArrM7836f = m7836f(bitmap6);
                                                if (fArrM7836f != null) {
                                                    length = fArrM7836f.length;
                                                    i11 = 0;
                                                    while (true) {
                                                        if (i11 < length) {
                                                            loggerBase.mo6509a("Try extension - classification results has less confidences, " + AbstractC7329l.m15680N(fArrM7836f) + str, new Object[0]);
                                                            bitmap6.recycle();
                                                            bitmap5.recycle();
                                                        } else if (fArrM7836f[i11] < 178.5f) {
                                                            i11++;
                                                        }
                                                    }
                                                }
                                                bitmap6.recycle();
                                            }
                                        }
                                    }
                                } else if (fArrM7836f[i15] < 178.5f) {
                                    i15++;
                                } else {
                                    bitmap3 = bitmap2;
                                }
                            }
                        } else {
                            bitmap3 = bitmap2;
                        }
                        if (fArrM7836f != null) {
                            C5478g it3 = new C5479h(0, fArrM7836f.length - 1, i17).iterator();
                            if (it3.f25227c) {
                                next2 = it3.next();
                                if (it3.f25227c) {
                                    float f11 = fArrM7836f[((Number) next2).intValue()];
                                    do {
                                        Object next3 = it3.next();
                                        Object obj5 = next2;
                                        float f12 = fArrM7836f[((Number) next3).intValue()];
                                        if (Float.compare(f11, f12) < 0) {
                                            f11 = f12;
                                            next2 = next3;
                                        } else {
                                            next2 = obj5;
                                        }
                                    } while (it3.f25227c);
                                }
                            } else {
                                next2 = null;
                            }
                            num = (Integer) next2;
                        } else {
                            num = null;
                        }
                        IconLabel.INSTANCE.getClass();
                        Iterator<E> it4 = IconLabel.m7884b().iterator();
                        while (true) {
                            if (!it4.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it4.next();
                            int index = ((IconLabel) next).getIndex();
                            if (num != null) {
                                num2 = num;
                                if (index == num2.intValue()) {
                                    break;
                                }
                            } else {
                                num2 = num;
                            }
                            num = num2;
                        }
                        IconLabel iconLabel = (IconLabel) next;
                        if (iconLabel == null) {
                            iconLabel = IconLabel.OTHER;
                        }
                        bitmap5.recycle();
                        if (iconLabel != IconLabel.OTHER) {
                            if (fArrM7836f == null) {
                                fFloatValue = 0.0f;
                            } else {
                                if (fArrM7836f.length == 0) {
                                    fValueOf = null;
                                } else {
                                    float fMax2 = fArrM7836f[0];
                                    int length3 = fArrM7836f.length - 1;
                                    if (1 <= length3) {
                                        int i19 = 1;
                                        while (true) {
                                            fMax2 = Math.max(fMax2, fArrM7836f[i19]);
                                            if (i19 == length3) {
                                                break;
                                            }
                                            i19++;
                                        }
                                    }
                                    fValueOf = Float.valueOf(fMax2);
                                }
                                if (fValueOf != null) {
                                    fFloatValue = fValueOf.floatValue() / 255.0f;
                                } else {
                                    fFloatValue = 0.0f;
                                }
                            }
                            loggerBase.mo6511c("Classified icon as " + iconLabel + " at " + rect, new Object[0]);
                            arrayList3.add(new IconEntity(rect, fFloatValue, iconLabel));
                        }
                        bitmap2 = bitmap3;
                        str = str;
                        i14 = 1;
                        i15 = 0;
                    }
                    str = str;
                    bitmap2 = bitmap3;
                    str = str;
                    i14 = 1;
                    i15 = 0;
                }
                Interpreter interpreter = this.f16433c;
                if (interpreter != null) {
                    interpreter.close();
                    loggerBase.mo6511c("Icon classification model closed", new Object[0]);
                }
                c8952a2.invoke(new Snapshot(screenAiOption2, PipelineState.END, arrayList3, null));
                c7414b.mo14315d(null);
                return unit;
            } catch (Throwable th2) {
                th = th2;
                obj = null;
            }
        } catch (Throwable th3) {
            th = th3;
            obj = null;
        }
        c7414b.mo14315d(obj);
        throw th;
    }

    /* JADX INFO: renamed from: f */
    public final float[] m7836f(Bitmap bitmap) {
        C7831m c7831m;
        Interpreter interpreter = this.f16433c;
        LoggerBase loggerBase = this.f16432b;
        if (interpreter == null) {
            loggerBase.mo6510b("Interpreter not initialized", new Object[0]);
            return null;
        }
        try {
            C7831m c7831m2 = new C7831m(f16428h);
            c7831m2.f32641b = new C4208e(bitmap);
            C5699e c5699e = this.f16434d;
            if (c5699e != null) {
                Iterator it = c5699e.f25868a.iterator();
                Object objApply = c7831m2;
                while (it.hasNext()) {
                    objApply = ((InterfaceC6618a) it.next()).apply(objApply);
                }
                c7831m = (C7831m) objApply;
            } else {
                c7831m = null;
            }
            ByteBuffer byteBuffer = c7831m != null ? c7831m.m16562a().f36095a : null;
            AbstractC8519b abstractC8519bM17619f = AbstractC8519b.m17619f(new int[]{1, this.f16437g}, f16429i);
            Interpreter interpreter2 = this.f16433c;
            if (interpreter2 != null) {
                interpreter2.m17011e(byteBuffer, abstractC8519bM17619f.f36095a);
                return abstractC8519bM17619f.mo17625i();
            }
            AbstractC6405j.m14283k("interpreter");
            throw null;
        } catch (Exception e2) {
            loggerBase.mo6510b(AbstractC2834b.m8492i("Error running icon classification inference: ", e2.getMessage()), new Object[0]);
            return null;
        }
    }

    /* JADX INFO: renamed from: h */
    public final boolean m7837h() {
        LoggerBase loggerBase = this.f16432b;
        try {
            TFLiteModelLoader tFLiteModelLoader = TFLiteModelLoader.f17651a;
            Context context = this.f16431a;
            String modelName = TFLiteModelInfo.MusicIconClassification.getModelName();
            tFLiteModelLoader.getClass();
            Interpreter interpreterM8306a = TFLiteModelLoader.m8306a(context, modelName, true, false);
            this.f16433c = interpreterM8306a;
            int[] iArrMo17023a = interpreterM8306a.m17009a().mo17023a();
            Interpreter interpreter = this.f16433c;
            if (interpreter == null) {
                AbstractC6405j.m14283k("interpreter");
                throw null;
            }
            int[] iArrMo17023a2 = interpreter.m17010d().mo17023a();
            if (iArrMo17023a != null) {
                int i11 = iArrMo17023a[1];
                this.f16435e = i11;
                int i12 = iArrMo17023a[2];
                this.f16436f = i12;
                if (i11 == 3) {
                    this.f16435e = i12;
                    this.f16436f = iArrMo17023a[3];
                }
            }
            if (iArrMo17023a2 != null) {
                this.f16437g = iArrMo17023a2[1];
            }
            C6455o c6455o = new C6455o(19);
            c6455o.m14351e(new C8173b(this.f16436f, this.f16435e, EnumC8172a.BILINEAR));
            c6455o.m14351e(new C8174c(new C7489a(EnumC7962a.UINT8)));
            this.f16434d = new C5699e(c6455o);
            int i13 = this.f16435e;
            int i14 = this.f16436f;
            loggerBase.mo6511c(AbstractC6317a.m14169m(AbstractC2834b.m8502s("Shape [", ArcCommonLog.TAG_COMMA, ArcCommonLog.TAG_COMMA, i13, i14), this.f16437g, "]"), new Object[0]);
            return true;
        } catch (Exception e2) {
            loggerBase.mo6510b(AbstractC2834b.m8492i("Error loading icon classification model: ", e2.getMessage()), new Object[0]);
            return false;
        }
    }
}
