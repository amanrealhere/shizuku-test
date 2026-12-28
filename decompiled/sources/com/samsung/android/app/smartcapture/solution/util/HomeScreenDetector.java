package com.samsung.android.app.smartcapture.solution.util;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Point;
import android.graphics.Rect;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.baseutil.reflections.MultiWindowManagerReflection;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContext;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenMetaData;
import com.samsung.android.app.smartcapture.solution.model.BoundaryEntity;
import com.samsung.android.app.smartcapture.solution.model.BoundaryType;
import com.samsung.android.app.smartcapture.solution.model.TextEntity;
import com.samsung.android.imagetranslation.common.LttEngineErrors;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.sivs.p073ai.sdkcommon.language.LlmServiceConst;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6864m;
import mu.AbstractC7325h0;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.AbstractC7337t;
import mu.C7339v;
import mu.C7341x;
import p096dl.C4003a;
import p104dv.AbstractC4040a;
import p200hv.C5478g;
import p200hv.C5479h;
import p257k3.AbstractC6317a;
import p522w9.AbstractC11267qe;
import p522w9.AbstractC11346v1;
import p545x9.AbstractC11664aa;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12172v;
import p578y9.AbstractC12524md;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/util/HomeScreenDetector;", "", "<init>", "()V", "SearchIcon", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class HomeScreenDetector {

    /* JADX INFO: renamed from: a */
    public static final HomeScreenDetector f17633a = new HomeScreenDetector();

    /* JADX INFO: renamed from: b */
    public static final LoggerBase f17634b;

    /* JADX INFO: renamed from: c */
    public static volatile Set f17635c;

    /* JADX INFO: renamed from: d */
    public static final Set f17636d;

    /* JADX INFO: renamed from: e */
    public static final List f17637e;

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.samsung.android.app.smartcapture.solution.util.HomeScreenDetector$SearchIcon[], still in use, count: 1, list:
      (r0v1 com.samsung.android.app.smartcapture.solution.util.HomeScreenDetector$SearchIcon[]) from 0x003b: INVOKE (r0v1 com.samsung.android.app.smartcapture.solution.util.HomeScreenDetector$SearchIcon[]) STATIC call: x9.aa.a(java.lang.Enum[]):tu.a A[MD:(java.lang.Enum[]):tu.a (m), WRAPPED]
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    @Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\b\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/util/HomeScreenDetector$SearchIcon;", "", "", "confidence", "F", "a", "()F", "", "signature", "[I", "c", "()[I", "GOOGLE", "MICROPHONE", "LENS", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class SearchIcon {
        GOOGLE(0.3f, new int[]{47, -10, -25, 99, -56, -52, 96, -58, -41, 21, -19, 8, LlmServiceConst.Error.Code.DEVICE_INIT_ERROR, 48, -100, 0, -8, 15, -35, -8, 59, -37, -8, 62, 89, 55, LttEngineErrors.ERROR_INPAINTING_NOT_SUPPORTED, -5, -8, 16, -44, -9, 70, -83, -7, MOCRLang.KANNADA, -7, 24, -50, -76, 36, -40, -91, 24, 5, -75, 3, 59}),
        MICROPHONE(0.1f, new int[]{33, 33, 39, -10, -11, -13, -35, -36, -43, 31, 32, 37, 31, 32, 37, -16, -17, -20, -42, -43, -51, 29, 30, 35, -4, -4, -5, -6, -6, -7, -12, -12, -14, -17, -18, -20, 27, 28, 33, -7, -7, -7, -20, -21, -24, 18, 19, 23}),
        LENS(0.1f, new int[]{-3, -3, -4, -19, -20, -24, -22, -24, -28, -7, -7, -9, 3, 3, 4, 9, 10, 11, 2, 2, 3, 2, 2, 2, 7, 8, 9, 4, 4, 5, -5, -5, -6, 18, 18, 22, -6, -7, -8, -5, -6, -7, 27, 29, 34, -4, -4, -5});

        private static final /* synthetic */ EnumEntries $ENTRIES;
        private final float confidence;
        private final int[] signature;

        static {
            $ENTRIES = AbstractC11664aa.m20951a(searchIconArr);
        }

        public SearchIcon(float f11, int[] iArr) {
            super(str, i);
            this.confidence = f11;
            this.signature = iArr;
        }

        /* JADX INFO: renamed from: b */
        public static EnumEntries m8297b() {
            return $ENTRIES;
        }

        public static SearchIcon valueOf(String str) {
            return (SearchIcon) Enum.valueOf(SearchIcon.class, str);
        }

        public static SearchIcon[] values() {
            return (SearchIcon[]) $VALUES.clone();
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final float getConfidence() {
            return this.confidence;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int[] getSignature() {
            return this.signature;
        }
    }

    static {
        Logger.f13199a.getClass();
        f17634b = Logger.Companion.m6513b("HomeScreenDetector");
        f17636d = AbstractC7325h0.m15659g("com.sec.android.app.launcher");
        f17637e = AbstractC7333p.m15780j("...", "…", "..", ".");
    }

    private HomeScreenDetector() {
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0251  */
    /* JADX WARN: Code duplicated, block: B:106:0x0265  */
    /* JADX WARN: Code duplicated, block: B:112:0x0287  */
    /* JADX WARN: Code duplicated, block: B:115:0x0293  */
    /* JADX WARN: Code duplicated, block: B:131:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:137:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:144:0x0326  */
    /* JADX WARN: Code duplicated, block: B:147:0x033c  */
    /* JADX WARN: Code duplicated, block: B:149:0x0359  */
    /* JADX WARN: Code duplicated, block: B:153:0x0365  */
    /* JADX WARN: Code duplicated, block: B:155:0x036f  */
    /* JADX WARN: Code duplicated, block: B:158:0x0381  */
    /* JADX WARN: Code duplicated, block: B:163:0x039b  */
    /* JADX WARN: Code duplicated, block: B:166:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:171:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:179:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:180:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:182:0x0405  */
    /* JADX WARN: Code duplicated, block: B:183:0x0408  */
    /* JADX WARN: Code duplicated, block: B:187:0x0421 A[Catch: all -> 0x0433, TryCatch #0 {all -> 0x0433, blocks: (B:184:0x0409, B:185:0x041b, B:187:0x0421, B:189:0x042e, B:194:0x0438, B:195:0x043c, B:196:0x044b, B:198:0x0451, B:199:0x045d, B:200:0x0466, B:202:0x046c, B:205:0x047d, B:207:0x0483, B:208:0x0487, B:211:0x0492, B:213:0x049a, B:215:0x04a2, B:216:0x04ab, B:218:0x04b1, B:220:0x04c0, B:221:0x04c8, B:223:0x04ce), top: B:338:0x0409 }] */
    /* JADX WARN: Code duplicated, block: B:198:0x0451 A[Catch: all -> 0x0433, LOOP:16: B:196:0x044b->B:198:0x0451, LOOP_END, TryCatch #0 {all -> 0x0433, blocks: (B:184:0x0409, B:185:0x041b, B:187:0x0421, B:189:0x042e, B:194:0x0438, B:195:0x043c, B:196:0x044b, B:198:0x0451, B:199:0x045d, B:200:0x0466, B:202:0x046c, B:205:0x047d, B:207:0x0483, B:208:0x0487, B:211:0x0492, B:213:0x049a, B:215:0x04a2, B:216:0x04ab, B:218:0x04b1, B:220:0x04c0, B:221:0x04c8, B:223:0x04ce), top: B:338:0x0409 }] */
    /* JADX WARN: Code duplicated, block: B:202:0x046c A[Catch: all -> 0x0433, TryCatch #0 {all -> 0x0433, blocks: (B:184:0x0409, B:185:0x041b, B:187:0x0421, B:189:0x042e, B:194:0x0438, B:195:0x043c, B:196:0x044b, B:198:0x0451, B:199:0x045d, B:200:0x0466, B:202:0x046c, B:205:0x047d, B:207:0x0483, B:208:0x0487, B:211:0x0492, B:213:0x049a, B:215:0x04a2, B:216:0x04ab, B:218:0x04b1, B:220:0x04c0, B:221:0x04c8, B:223:0x04ce), top: B:338:0x0409 }] */
    /* JADX WARN: Code duplicated, block: B:210:0x048d  */
    /* JADX WARN: Code duplicated, block: B:211:0x0492 A[Catch: all -> 0x0433, TryCatch #0 {all -> 0x0433, blocks: (B:184:0x0409, B:185:0x041b, B:187:0x0421, B:189:0x042e, B:194:0x0438, B:195:0x043c, B:196:0x044b, B:198:0x0451, B:199:0x045d, B:200:0x0466, B:202:0x046c, B:205:0x047d, B:207:0x0483, B:208:0x0487, B:211:0x0492, B:213:0x049a, B:215:0x04a2, B:216:0x04ab, B:218:0x04b1, B:220:0x04c0, B:221:0x04c8, B:223:0x04ce), top: B:338:0x0409 }] */
    /* JADX WARN: Code duplicated, block: B:213:0x049a A[Catch: all -> 0x0433, TryCatch #0 {all -> 0x0433, blocks: (B:184:0x0409, B:185:0x041b, B:187:0x0421, B:189:0x042e, B:194:0x0438, B:195:0x043c, B:196:0x044b, B:198:0x0451, B:199:0x045d, B:200:0x0466, B:202:0x046c, B:205:0x047d, B:207:0x0483, B:208:0x0487, B:211:0x0492, B:213:0x049a, B:215:0x04a2, B:216:0x04ab, B:218:0x04b1, B:220:0x04c0, B:221:0x04c8, B:223:0x04ce), top: B:338:0x0409 }] */
    /* JADX WARN: Code duplicated, block: B:214:0x04a1  */
    /* JADX WARN: Code duplicated, block: B:218:0x04b1 A[Catch: all -> 0x0433, TryCatch #0 {all -> 0x0433, blocks: (B:184:0x0409, B:185:0x041b, B:187:0x0421, B:189:0x042e, B:194:0x0438, B:195:0x043c, B:196:0x044b, B:198:0x0451, B:199:0x045d, B:200:0x0466, B:202:0x046c, B:205:0x047d, B:207:0x0483, B:208:0x0487, B:211:0x0492, B:213:0x049a, B:215:0x04a2, B:216:0x04ab, B:218:0x04b1, B:220:0x04c0, B:221:0x04c8, B:223:0x04ce), top: B:338:0x0409 }] */
    /* JADX WARN: Code duplicated, block: B:220:0x04c0 A[Catch: all -> 0x0433, TryCatch #0 {all -> 0x0433, blocks: (B:184:0x0409, B:185:0x041b, B:187:0x0421, B:189:0x042e, B:194:0x0438, B:195:0x043c, B:196:0x044b, B:198:0x0451, B:199:0x045d, B:200:0x0466, B:202:0x046c, B:205:0x047d, B:207:0x0483, B:208:0x0487, B:211:0x0492, B:213:0x049a, B:215:0x04a2, B:216:0x04ab, B:218:0x04b1, B:220:0x04c0, B:221:0x04c8, B:223:0x04ce), top: B:338:0x0409 }] */
    /* JADX WARN: Code duplicated, block: B:223:0x04ce A[Catch: all -> 0x0433, TRY_LEAVE, TryCatch #0 {all -> 0x0433, blocks: (B:184:0x0409, B:185:0x041b, B:187:0x0421, B:189:0x042e, B:194:0x0438, B:195:0x043c, B:196:0x044b, B:198:0x0451, B:199:0x045d, B:200:0x0466, B:202:0x046c, B:205:0x047d, B:207:0x0483, B:208:0x0487, B:211:0x0492, B:213:0x049a, B:215:0x04a2, B:216:0x04ab, B:218:0x04b1, B:220:0x04c0, B:221:0x04c8, B:223:0x04ce), top: B:338:0x0409 }] */
    /* JADX WARN: Code duplicated, block: B:228:0x04ec A[Catch: all -> 0x0514, LOOP:22: B:226:0x04e8->B:228:0x04ec, LOOP_END, TryCatch #1 {all -> 0x0514, blocks: (B:303:0x06fc, B:225:0x04e0, B:226:0x04e8, B:228:0x04ec, B:229:0x04fc, B:233:0x050a, B:235:0x050e, B:241:0x051c, B:244:0x0524, B:245:0x0527, B:246:0x0530, B:248:0x0536, B:250:0x0543, B:251:0x0547, B:296:0x06a5, B:298:0x06ac, B:299:0x06bb, B:301:0x06c1, B:302:0x06de, B:254:0x0555, B:255:0x0568, B:257:0x0570, B:259:0x0583, B:261:0x058f, B:263:0x05a6, B:264:0x05aa, B:265:0x05b9, B:267:0x05bf, B:268:0x05cd, B:269:0x05df, B:271:0x05e5, B:272:0x05f2, B:273:0x05f4, B:275:0x05fa, B:276:0x060d, B:278:0x0613, B:280:0x0626, B:282:0x0632, B:284:0x0649, B:285:0x064d, B:286:0x065c, B:288:0x0662, B:289:0x0670, B:290:0x0682, B:292:0x0688, B:293:0x0695, B:294:0x069d), top: B:340:0x04e0 }] */
    /* JADX WARN: Code duplicated, block: B:235:0x050e A[Catch: all -> 0x0514, TryCatch #1 {all -> 0x0514, blocks: (B:303:0x06fc, B:225:0x04e0, B:226:0x04e8, B:228:0x04ec, B:229:0x04fc, B:233:0x050a, B:235:0x050e, B:241:0x051c, B:244:0x0524, B:245:0x0527, B:246:0x0530, B:248:0x0536, B:250:0x0543, B:251:0x0547, B:296:0x06a5, B:298:0x06ac, B:299:0x06bb, B:301:0x06c1, B:302:0x06de, B:254:0x0555, B:255:0x0568, B:257:0x0570, B:259:0x0583, B:261:0x058f, B:263:0x05a6, B:264:0x05aa, B:265:0x05b9, B:267:0x05bf, B:268:0x05cd, B:269:0x05df, B:271:0x05e5, B:272:0x05f2, B:273:0x05f4, B:275:0x05fa, B:276:0x060d, B:278:0x0613, B:280:0x0626, B:282:0x0632, B:284:0x0649, B:285:0x064d, B:286:0x065c, B:288:0x0662, B:289:0x0670, B:290:0x0682, B:292:0x0688, B:293:0x0695, B:294:0x069d), top: B:340:0x04e0 }] */
    /* JADX WARN: Code duplicated, block: B:238:0x0517  */
    /* JADX WARN: Code duplicated, block: B:244:0x0524 A[Catch: all -> 0x0514, TryCatch #1 {all -> 0x0514, blocks: (B:303:0x06fc, B:225:0x04e0, B:226:0x04e8, B:228:0x04ec, B:229:0x04fc, B:233:0x050a, B:235:0x050e, B:241:0x051c, B:244:0x0524, B:245:0x0527, B:246:0x0530, B:248:0x0536, B:250:0x0543, B:251:0x0547, B:296:0x06a5, B:298:0x06ac, B:299:0x06bb, B:301:0x06c1, B:302:0x06de, B:254:0x0555, B:255:0x0568, B:257:0x0570, B:259:0x0583, B:261:0x058f, B:263:0x05a6, B:264:0x05aa, B:265:0x05b9, B:267:0x05bf, B:268:0x05cd, B:269:0x05df, B:271:0x05e5, B:272:0x05f2, B:273:0x05f4, B:275:0x05fa, B:276:0x060d, B:278:0x0613, B:280:0x0626, B:282:0x0632, B:284:0x0649, B:285:0x064d, B:286:0x065c, B:288:0x0662, B:289:0x0670, B:290:0x0682, B:292:0x0688, B:293:0x0695, B:294:0x069d), top: B:340:0x04e0 }] */
    /* JADX WARN: Code duplicated, block: B:248:0x0536 A[Catch: all -> 0x0514, TryCatch #1 {all -> 0x0514, blocks: (B:303:0x06fc, B:225:0x04e0, B:226:0x04e8, B:228:0x04ec, B:229:0x04fc, B:233:0x050a, B:235:0x050e, B:241:0x051c, B:244:0x0524, B:245:0x0527, B:246:0x0530, B:248:0x0536, B:250:0x0543, B:251:0x0547, B:296:0x06a5, B:298:0x06ac, B:299:0x06bb, B:301:0x06c1, B:302:0x06de, B:254:0x0555, B:255:0x0568, B:257:0x0570, B:259:0x0583, B:261:0x058f, B:263:0x05a6, B:264:0x05aa, B:265:0x05b9, B:267:0x05bf, B:268:0x05cd, B:269:0x05df, B:271:0x05e5, B:272:0x05f2, B:273:0x05f4, B:275:0x05fa, B:276:0x060d, B:278:0x0613, B:280:0x0626, B:282:0x0632, B:284:0x0649, B:285:0x064d, B:286:0x065c, B:288:0x0662, B:289:0x0670, B:290:0x0682, B:292:0x0688, B:293:0x0695, B:294:0x069d), top: B:340:0x04e0 }] */
    /* JADX WARN: Code duplicated, block: B:253:0x0551  */
    /* JADX WARN: Code duplicated, block: B:254:0x0555 A[Catch: all -> 0x0514, TryCatch #1 {all -> 0x0514, blocks: (B:303:0x06fc, B:225:0x04e0, B:226:0x04e8, B:228:0x04ec, B:229:0x04fc, B:233:0x050a, B:235:0x050e, B:241:0x051c, B:244:0x0524, B:245:0x0527, B:246:0x0530, B:248:0x0536, B:250:0x0543, B:251:0x0547, B:296:0x06a5, B:298:0x06ac, B:299:0x06bb, B:301:0x06c1, B:302:0x06de, B:254:0x0555, B:255:0x0568, B:257:0x0570, B:259:0x0583, B:261:0x058f, B:263:0x05a6, B:264:0x05aa, B:265:0x05b9, B:267:0x05bf, B:268:0x05cd, B:269:0x05df, B:271:0x05e5, B:272:0x05f2, B:273:0x05f4, B:275:0x05fa, B:276:0x060d, B:278:0x0613, B:280:0x0626, B:282:0x0632, B:284:0x0649, B:285:0x064d, B:286:0x065c, B:288:0x0662, B:289:0x0670, B:290:0x0682, B:292:0x0688, B:293:0x0695, B:294:0x069d), top: B:340:0x04e0 }] */
    /* JADX WARN: Code duplicated, block: B:257:0x0570 A[Catch: all -> 0x0514, TryCatch #1 {all -> 0x0514, blocks: (B:303:0x06fc, B:225:0x04e0, B:226:0x04e8, B:228:0x04ec, B:229:0x04fc, B:233:0x050a, B:235:0x050e, B:241:0x051c, B:244:0x0524, B:245:0x0527, B:246:0x0530, B:248:0x0536, B:250:0x0543, B:251:0x0547, B:296:0x06a5, B:298:0x06ac, B:299:0x06bb, B:301:0x06c1, B:302:0x06de, B:254:0x0555, B:255:0x0568, B:257:0x0570, B:259:0x0583, B:261:0x058f, B:263:0x05a6, B:264:0x05aa, B:265:0x05b9, B:267:0x05bf, B:268:0x05cd, B:269:0x05df, B:271:0x05e5, B:272:0x05f2, B:273:0x05f4, B:275:0x05fa, B:276:0x060d, B:278:0x0613, B:280:0x0626, B:282:0x0632, B:284:0x0649, B:285:0x064d, B:286:0x065c, B:288:0x0662, B:289:0x0670, B:290:0x0682, B:292:0x0688, B:293:0x0695, B:294:0x069d), top: B:340:0x04e0 }] */
    /* JADX WARN: Code duplicated, block: B:267:0x05bf A[Catch: all -> 0x0514, LOOP:26: B:265:0x05b9->B:267:0x05bf, LOOP_END, TryCatch #1 {all -> 0x0514, blocks: (B:303:0x06fc, B:225:0x04e0, B:226:0x04e8, B:228:0x04ec, B:229:0x04fc, B:233:0x050a, B:235:0x050e, B:241:0x051c, B:244:0x0524, B:245:0x0527, B:246:0x0530, B:248:0x0536, B:250:0x0543, B:251:0x0547, B:296:0x06a5, B:298:0x06ac, B:299:0x06bb, B:301:0x06c1, B:302:0x06de, B:254:0x0555, B:255:0x0568, B:257:0x0570, B:259:0x0583, B:261:0x058f, B:263:0x05a6, B:264:0x05aa, B:265:0x05b9, B:267:0x05bf, B:268:0x05cd, B:269:0x05df, B:271:0x05e5, B:272:0x05f2, B:273:0x05f4, B:275:0x05fa, B:276:0x060d, B:278:0x0613, B:280:0x0626, B:282:0x0632, B:284:0x0649, B:285:0x064d, B:286:0x065c, B:288:0x0662, B:289:0x0670, B:290:0x0682, B:292:0x0688, B:293:0x0695, B:294:0x069d), top: B:340:0x04e0 }] */
    /* JADX WARN: Code duplicated, block: B:271:0x05e5 A[Catch: all -> 0x0514, LOOP:27: B:269:0x05df->B:271:0x05e5, LOOP_END, TryCatch #1 {all -> 0x0514, blocks: (B:303:0x06fc, B:225:0x04e0, B:226:0x04e8, B:228:0x04ec, B:229:0x04fc, B:233:0x050a, B:235:0x050e, B:241:0x051c, B:244:0x0524, B:245:0x0527, B:246:0x0530, B:248:0x0536, B:250:0x0543, B:251:0x0547, B:296:0x06a5, B:298:0x06ac, B:299:0x06bb, B:301:0x06c1, B:302:0x06de, B:254:0x0555, B:255:0x0568, B:257:0x0570, B:259:0x0583, B:261:0x058f, B:263:0x05a6, B:264:0x05aa, B:265:0x05b9, B:267:0x05bf, B:268:0x05cd, B:269:0x05df, B:271:0x05e5, B:272:0x05f2, B:273:0x05f4, B:275:0x05fa, B:276:0x060d, B:278:0x0613, B:280:0x0626, B:282:0x0632, B:284:0x0649, B:285:0x064d, B:286:0x065c, B:288:0x0662, B:289:0x0670, B:290:0x0682, B:292:0x0688, B:293:0x0695, B:294:0x069d), top: B:340:0x04e0 }] */
    /* JADX WARN: Code duplicated, block: B:275:0x05fa A[Catch: all -> 0x0514, TryCatch #1 {all -> 0x0514, blocks: (B:303:0x06fc, B:225:0x04e0, B:226:0x04e8, B:228:0x04ec, B:229:0x04fc, B:233:0x050a, B:235:0x050e, B:241:0x051c, B:244:0x0524, B:245:0x0527, B:246:0x0530, B:248:0x0536, B:250:0x0543, B:251:0x0547, B:296:0x06a5, B:298:0x06ac, B:299:0x06bb, B:301:0x06c1, B:302:0x06de, B:254:0x0555, B:255:0x0568, B:257:0x0570, B:259:0x0583, B:261:0x058f, B:263:0x05a6, B:264:0x05aa, B:265:0x05b9, B:267:0x05bf, B:268:0x05cd, B:269:0x05df, B:271:0x05e5, B:272:0x05f2, B:273:0x05f4, B:275:0x05fa, B:276:0x060d, B:278:0x0613, B:280:0x0626, B:282:0x0632, B:284:0x0649, B:285:0x064d, B:286:0x065c, B:288:0x0662, B:289:0x0670, B:290:0x0682, B:292:0x0688, B:293:0x0695, B:294:0x069d), top: B:340:0x04e0 }] */
    /* JADX WARN: Code duplicated, block: B:278:0x0613 A[Catch: all -> 0x0514, TryCatch #1 {all -> 0x0514, blocks: (B:303:0x06fc, B:225:0x04e0, B:226:0x04e8, B:228:0x04ec, B:229:0x04fc, B:233:0x050a, B:235:0x050e, B:241:0x051c, B:244:0x0524, B:245:0x0527, B:246:0x0530, B:248:0x0536, B:250:0x0543, B:251:0x0547, B:296:0x06a5, B:298:0x06ac, B:299:0x06bb, B:301:0x06c1, B:302:0x06de, B:254:0x0555, B:255:0x0568, B:257:0x0570, B:259:0x0583, B:261:0x058f, B:263:0x05a6, B:264:0x05aa, B:265:0x05b9, B:267:0x05bf, B:268:0x05cd, B:269:0x05df, B:271:0x05e5, B:272:0x05f2, B:273:0x05f4, B:275:0x05fa, B:276:0x060d, B:278:0x0613, B:280:0x0626, B:282:0x0632, B:284:0x0649, B:285:0x064d, B:286:0x065c, B:288:0x0662, B:289:0x0670, B:290:0x0682, B:292:0x0688, B:293:0x0695, B:294:0x069d), top: B:340:0x04e0 }] */
    /* JADX WARN: Code duplicated, block: B:288:0x0662 A[Catch: all -> 0x0514, LOOP:30: B:286:0x065c->B:288:0x0662, LOOP_END, TryCatch #1 {all -> 0x0514, blocks: (B:303:0x06fc, B:225:0x04e0, B:226:0x04e8, B:228:0x04ec, B:229:0x04fc, B:233:0x050a, B:235:0x050e, B:241:0x051c, B:244:0x0524, B:245:0x0527, B:246:0x0530, B:248:0x0536, B:250:0x0543, B:251:0x0547, B:296:0x06a5, B:298:0x06ac, B:299:0x06bb, B:301:0x06c1, B:302:0x06de, B:254:0x0555, B:255:0x0568, B:257:0x0570, B:259:0x0583, B:261:0x058f, B:263:0x05a6, B:264:0x05aa, B:265:0x05b9, B:267:0x05bf, B:268:0x05cd, B:269:0x05df, B:271:0x05e5, B:272:0x05f2, B:273:0x05f4, B:275:0x05fa, B:276:0x060d, B:278:0x0613, B:280:0x0626, B:282:0x0632, B:284:0x0649, B:285:0x064d, B:286:0x065c, B:288:0x0662, B:289:0x0670, B:290:0x0682, B:292:0x0688, B:293:0x0695, B:294:0x069d), top: B:340:0x04e0 }] */
    /* JADX WARN: Code duplicated, block: B:292:0x0688 A[Catch: all -> 0x0514, LOOP:31: B:290:0x0682->B:292:0x0688, LOOP_END, TryCatch #1 {all -> 0x0514, blocks: (B:303:0x06fc, B:225:0x04e0, B:226:0x04e8, B:228:0x04ec, B:229:0x04fc, B:233:0x050a, B:235:0x050e, B:241:0x051c, B:244:0x0524, B:245:0x0527, B:246:0x0530, B:248:0x0536, B:250:0x0543, B:251:0x0547, B:296:0x06a5, B:298:0x06ac, B:299:0x06bb, B:301:0x06c1, B:302:0x06de, B:254:0x0555, B:255:0x0568, B:257:0x0570, B:259:0x0583, B:261:0x058f, B:263:0x05a6, B:264:0x05aa, B:265:0x05b9, B:267:0x05bf, B:268:0x05cd, B:269:0x05df, B:271:0x05e5, B:272:0x05f2, B:273:0x05f4, B:275:0x05fa, B:276:0x060d, B:278:0x0613, B:280:0x0626, B:282:0x0632, B:284:0x0649, B:285:0x064d, B:286:0x065c, B:288:0x0662, B:289:0x0670, B:290:0x0682, B:292:0x0688, B:293:0x0695, B:294:0x069d), top: B:340:0x04e0 }] */
    /* JADX WARN: Code duplicated, block: B:296:0x06a5 A[Catch: all -> 0x0514, TryCatch #1 {all -> 0x0514, blocks: (B:303:0x06fc, B:225:0x04e0, B:226:0x04e8, B:228:0x04ec, B:229:0x04fc, B:233:0x050a, B:235:0x050e, B:241:0x051c, B:244:0x0524, B:245:0x0527, B:246:0x0530, B:248:0x0536, B:250:0x0543, B:251:0x0547, B:296:0x06a5, B:298:0x06ac, B:299:0x06bb, B:301:0x06c1, B:302:0x06de, B:254:0x0555, B:255:0x0568, B:257:0x0570, B:259:0x0583, B:261:0x058f, B:263:0x05a6, B:264:0x05aa, B:265:0x05b9, B:267:0x05bf, B:268:0x05cd, B:269:0x05df, B:271:0x05e5, B:272:0x05f2, B:273:0x05f4, B:275:0x05fa, B:276:0x060d, B:278:0x0613, B:280:0x0626, B:282:0x0632, B:284:0x0649, B:285:0x064d, B:286:0x065c, B:288:0x0662, B:289:0x0670, B:290:0x0682, B:292:0x0688, B:293:0x0695, B:294:0x069d), top: B:340:0x04e0 }] */
    /* JADX WARN: Code duplicated, block: B:297:0x06aa  */
    /* JADX WARN: Code duplicated, block: B:301:0x06c1 A[Catch: all -> 0x0514, LOOP:24: B:299:0x06bb->B:301:0x06c1, LOOP_END, TryCatch #1 {all -> 0x0514, blocks: (B:303:0x06fc, B:225:0x04e0, B:226:0x04e8, B:228:0x04ec, B:229:0x04fc, B:233:0x050a, B:235:0x050e, B:241:0x051c, B:244:0x0524, B:245:0x0527, B:246:0x0530, B:248:0x0536, B:250:0x0543, B:251:0x0547, B:296:0x06a5, B:298:0x06ac, B:299:0x06bb, B:301:0x06c1, B:302:0x06de, B:254:0x0555, B:255:0x0568, B:257:0x0570, B:259:0x0583, B:261:0x058f, B:263:0x05a6, B:264:0x05aa, B:265:0x05b9, B:267:0x05bf, B:268:0x05cd, B:269:0x05df, B:271:0x05e5, B:272:0x05f2, B:273:0x05f4, B:275:0x05fa, B:276:0x060d, B:278:0x0613, B:280:0x0626, B:282:0x0632, B:284:0x0649, B:285:0x064d, B:286:0x065c, B:288:0x0662, B:289:0x0670, B:290:0x0682, B:292:0x0688, B:293:0x0695, B:294:0x069d), top: B:340:0x04e0 }] */
    /* JADX WARN: Code duplicated, block: B:308:0x070b  */
    /* JADX WARN: Code duplicated, block: B:311:0x0722  */
    /* JADX WARN: Code duplicated, block: B:315:0x0745  */
    /* JADX WARN: Code duplicated, block: B:322:0x0766  */
    /* JADX WARN: Code duplicated, block: B:325:0x077d A[LOOP:19: B:323:0x0777->B:325:0x077d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:329:0x07a4  */
    /* JADX WARN: Code duplicated, block: B:330:0x07a8  */
    /* JADX WARN: Code duplicated, block: B:334:0x07ba  */
    /* JADX WARN: Code duplicated, block: B:335:0x07bc  */
    /* JADX WARN: Code duplicated, block: B:342:0x01c1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:349:0x0111 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:351:0x0103 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:355:0x016d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:357:0x0150 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:360:0x0188 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:362:0x017a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:365:0x01b0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:367:0x0195 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x00de  */
    /* JADX WARN: Code duplicated, block: B:370:0x0280 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:371:0x02d7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:372:0x02a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:373:0x02b0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:376:0x02d7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:378:0x025f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:379:0x025f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:380:0x025f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:384:0x02a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:387:? A[LOOP:7: B:129:0x02c5->B:387:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:389:0x0309 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:391:0x02e9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:395:0x0227 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:397:0x0214 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:400:0x03d0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:401:0x03ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:403:0x03c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:404:0x03c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:407:0x035c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:409:0x038f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:411:0x037b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:414:0x03bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:416:0x03a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:435:0x0758 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:438:0x073f A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x0109  */
    /* JADX WARN: Code duplicated, block: B:442:0x051c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:445:0x04ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:448:0x0507 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:452:0x0543 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:454:0x0530 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x0126  */
    /* JADX WARN: Code duplicated, block: B:53:0x0129  */
    /* JADX WARN: Code duplicated, block: B:57:0x0139 A[LOOP:1: B:55:0x0133->B:57:0x0139, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:61:0x0156  */
    /* JADX WARN: Code duplicated, block: B:67:0x0180  */
    /* JADX WARN: Code duplicated, block: B:73:0x019b  */
    /* JADX WARN: Code duplicated, block: B:79:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:84:0x01f3 A[Catch: all -> 0x0209, LOOP:9: B:82:0x01ed->B:84:0x01f3, LOOP_END, TryCatch #2 {all -> 0x0209, blocks: (B:81:0x01c1, B:82:0x01ed, B:84:0x01f3, B:87:0x020b, B:88:0x0214, B:90:0x021a, B:92:0x0227, B:93:0x022b), top: B:342:0x01c1 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x021a A[Catch: all -> 0x0209, TryCatch #2 {all -> 0x0209, blocks: (B:81:0x01c1, B:82:0x01ed, B:84:0x01f3, B:87:0x020b, B:88:0x0214, B:90:0x021a, B:92:0x0227, B:93:0x022b), top: B:342:0x01c1 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x023a  */
    /* JADX INFO: renamed from: a */
    public static boolean m8294a(Context context, Bitmap bitmap, List collectedOnScreenEntityList, ScreenAiContext screenAiContext) {
        float f11;
        Object objM20541a;
        Throwable thM14262a;
        boolean z9;
        Object obj;
        C4003a c4003a;
        ArrayList arrayList;
        TextEntity textEntity;
        List<OcrData.BlockInfo> blockList;
        ArrayList arrayList2;
        Iterator it;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        float width;
        ArrayList arrayList6;
        int size;
        LoggerBase loggerBase;
        float f12;
        float f13;
        float f14;
        Object objM20541a2;
        Throwable thM14262a2;
        Float fValueOf;
        float f15;
        ArrayList arrayList7;
        float f16;
        float fM20595b;
        ArrayList arrayList8;
        Iterator it2;
        float fExactCenterY;
        float width2;
        ArrayList arrayList9;
        ArrayList arrayList10;
        Iterator it3;
        ArrayList<Rect> arrayList11;
        Bitmap bitmapCopy;
        ArrayList<Pair> arrayList12;
        ArrayList arrayList13;
        Iterator it4;
        ArrayList arrayList14;
        Iterator it5;
        Iterator it6;
        double confidence;
        float fMax;
        Float fValueOf2;
        ArrayList arrayList15;
        Iterator it7;
        Iterator it8;
        double confidence2;
        Pair pair;
        Pair pair2;
        float fFloatValue;
        ArrayList arrayList16;
        int[] iArrM8296c;
        Pair pair3;
        Iterator<E> it9;
        Object next;
        int[] signature;
        C5478g it10;
        int iAbs;
        int iWidth;
        BoundaryType boundaryType;
        OcrData.LineInfo lineInfo;
        ArrayList arrayList17;
        Iterator it11;
        int i11;
        Iterator it12;
        int i12;
        int i13;
        int i14;
        Set set;
        Object objM20541a3;
        Throwable thM14262a3;
        C7341x c7341x;
        PackageManager packageManager;
        ArrayList arrayList18;
        Iterator<T> it13;
        ArrayList arrayList19;
        ArrayList arrayList20;
        HashSet hashSet;
        ArrayList arrayList21;
        String string;
        String strM8295b;
        Iterator it14;
        Object next2;
        String str;
        String strM21656K;
        Set set2;
        Iterator it15;
        OcrData ocrData;
        boolean z11;
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(collectedOnScreenEntityList, "collectedOnScreenEntityList");
        List<OcrData.BlockInfo> list = C7339v.f30921a;
        ScreenMetaData screenMetaData = screenAiContext.f16481d;
        String str2 = screenMetaData != null ? screenMetaData.f16492a : null;
        if (AbstractC7332o.m15710A(f17636d, str2)) {
            f17634b.mo6511c(AbstractC2834b.m8492i("package: ", str2), new Object[0]);
            fM20595b = 1.0f;
        } else {
            LoggerBase loggerBase2 = f17634b;
            try {
                if (screenAiContext.f16484g) {
                    Point pointM6342u = DeviceUtils.m6342u(context);
                    if (pointM6342u.x <= 0 || pointM6342u.y <= 0) {
                        f11 = 1.0f;
                        objM20541a = list;
                    } else {
                        float width3 = bitmap.getWidth() / pointM6342u.x;
                        float height = bitmap.getHeight() / pointM6342u.y;
                        ArrayList<Rect> arrayListM6584k = new MultiWindowManagerReflection().m6584k(0);
                        ArrayList arrayList22 = new ArrayList(AbstractC7333p.m15774d(arrayListM6584k, 10));
                        for (Rect rect : arrayListM6584k) {
                            f11 = 1.0f;
                            try {
                                arrayList22.add(new Rect((int) (rect.left * width3), (int) (rect.top * height), (int) (rect.right * width3), (int) (rect.bottom * height)));
                            } catch (Throwable th2) {
                                th = th2;
                                objM20541a = AbstractC11267qe.m20541a(th);
                                thM14262a = Result.m14262a(objM20541a);
                                if (thM14262a != null) {
                                    loggerBase2.mo6510b(AbstractC2834b.m8492i("getFreeformWindowRectList failed ", thM14262a.getMessage()), new Object[0]);
                                }
                                z9 = objM20541a instanceof C6864m;
                                obj = objM20541a;
                                if (z9) {
                                    obj = list;
                                }
                                c4003a = new C4003a(2, (List) obj);
                                arrayList = new ArrayList();
                                for (Object obj2 : collectedOnScreenEntityList) {
                                    if (obj2 instanceof TextEntity) {
                                        arrayList.add(obj2);
                                    }
                                }
                                textEntity = (TextEntity) AbstractC7332o.m15722J(arrayList);
                                if (textEntity != null) {
                                    blockList = null;
                                } else {
                                    blockList = null;
                                }
                                if (blockList == null) {
                                    blockList = list;
                                }
                                arrayList2 = new ArrayList();
                                it = blockList.iterator();
                                while (it.hasNext()) {
                                    AbstractC7337t.m15788r(arrayList2, ((OcrData.BlockInfo) it.next()).getLineList());
                                }
                                arrayList3 = new ArrayList();
                                for (Object obj3 : arrayList2) {
                                    if (((Boolean) c4003a.invoke(((OcrData.LineInfo) obj3).getRect())).booleanValue()) {
                                        arrayList3.add(obj3);
                                    }
                                }
                                arrayList4 = new ArrayList();
                                for (Object obj4 : collectedOnScreenEntityList) {
                                    if (obj4 instanceof BoundaryEntity) {
                                        arrayList4.add(obj4);
                                    }
                                }
                                arrayList5 = new ArrayList();
                                for (Object obj5 : arrayList4) {
                                    if (((Boolean) c4003a.invoke(((BoundaryEntity) obj5).f16660a)).booleanValue()) {
                                        arrayList5.add(obj5);
                                    }
                                }
                                if (!arrayList3.isEmpty()) {
                                    set = f17635c;
                                    if (set == null) {
                                        try {
                                            packageManager = context.getPackageManager();
                                            Intent intentAddCategory = new Intent("android.intent.action.MAIN").addCategory("android.intent.category.LAUNCHER");
                                            AbstractC6405j.m14277e(intentAddCategory, "addCategory(...)");
                                            List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intentAddCategory, 0);
                                            AbstractC6405j.m14277e(listQueryIntentActivities, "queryIntentActivities(...)");
                                            arrayList18 = new ArrayList(AbstractC7333p.m15774d(listQueryIntentActivities, 10));
                                            it13 = listQueryIntentActivities.iterator();
                                            while (it13.hasNext()) {
                                                arrayList18.add(m8295b(((ResolveInfo) it13.next()).loadLabel(packageManager).toString()));
                                            }
                                            arrayList19 = new ArrayList();
                                            for (Object obj6 : arrayList18) {
                                                if (((String) obj6).length() > 0) {
                                                    arrayList19.add(obj6);
                                                }
                                            }
                                            objM20541a3 = AbstractC7332o.m15711A0(arrayList19);
                                        } catch (Throwable th3) {
                                            objM20541a3 = AbstractC11267qe.m20541a(th3);
                                        }
                                        thM14262a3 = Result.m14262a(objM20541a3);
                                        if (thM14262a3 != null) {
                                            f17634b.mo6510b(AbstractC2834b.m8492i("loadAppLabelSet failed ", thM14262a3.getMessage()), new Object[0]);
                                        }
                                        c7341x = C7341x.f30923a;
                                        if (objM20541a3 instanceof C6864m) {
                                            objM20541a3 = c7341x;
                                        }
                                        set = (Set) objM20541a3;
                                        f17635c = set;
                                    }
                                    arrayList20 = new ArrayList();
                                    for (Object obj7 : arrayList3) {
                                        HomeScreenDetector homeScreenDetector = f17633a;
                                        String string2 = ((OcrData.LineInfo) obj7).toString();
                                        homeScreenDetector.getClass();
                                        strM8295b = m8295b(string2);
                                        if (strM8295b.length() != 0) {
                                            if (set.contains(strM8295b)) {
                                                it14 = f17637e.iterator();
                                                do {
                                                    if (it14.hasNext()) {
                                                        next2 = null;
                                                        break;
                                                    }
                                                    next2 = it14.next();
                                                } while (!AbstractC12172v.m21686g(strM8295b, (String) next2, false));
                                                str = (String) next2;
                                                if (str != null) {
                                                    strM21656K = AbstractC12165o.m21656K(strM8295b, str);
                                                    if (strM21656K.length() >= 3) {
                                                        set2 = set;
                                                        if (set2 instanceof Collection) {
                                                        }
                                                        it15 = set2.iterator();
                                                        while (it15.hasNext()) {
                                                            if (AbstractC12172v.m21694o((String) it15.next(), strM21656K, false)) {
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            arrayList20.add(obj7);
                                            break;
                                        }
                                    }
                                    hashSet = new HashSet();
                                    arrayList21 = new ArrayList();
                                    for (Object obj8 : arrayList20) {
                                        HomeScreenDetector homeScreenDetector2 = f17633a;
                                        string = ((OcrData.LineInfo) obj8).toString();
                                        homeScreenDetector2.getClass();
                                        if (hashSet.add(m8295b(string))) {
                                            arrayList21.add(obj8);
                                        }
                                    }
                                    list = arrayList21;
                                }
                                width = bitmap.getWidth() * 0.02f;
                                arrayList6 = new ArrayList();
                                for (Object obj9 : list) {
                                    lineInfo = (OcrData.LineInfo) obj9;
                                    arrayList17 = new ArrayList();
                                    for (Object obj10 : list) {
                                        if (Math.abs(((OcrData.LineInfo) obj10).getRect().left - lineInfo.getRect().left) <= width) {
                                            arrayList17.add(obj10);
                                        }
                                    }
                                    if (arrayList17.size() >= 3) {
                                        it11 = arrayList17.iterator();
                                        if (it11.hasNext()) {
                                            throw new NoSuchElementException();
                                        }
                                        i11 = ((OcrData.LineInfo) it11.next()).getRect().right;
                                        while (it11.hasNext()) {
                                            i14 = ((OcrData.LineInfo) it11.next()).getRect().right;
                                            if (i11 < i14) {
                                                i11 = i14;
                                            }
                                        }
                                        it12 = arrayList17.iterator();
                                        if (it12.hasNext()) {
                                            throw new NoSuchElementException();
                                        }
                                        i12 = ((OcrData.LineInfo) it12.next()).getRect().right;
                                        while (it12.hasNext()) {
                                            i13 = ((OcrData.LineInfo) it12.next()).getRect().right;
                                            if (i12 > i13) {
                                                i12 = i13;
                                            }
                                        }
                                        if (i11 - i12 > width) {
                                            arrayList6.add(obj9);
                                        }
                                    }
                                }
                                size = list.size() - arrayList6.size();
                                loggerBase = f17634b;
                                loggerBase.mo6511c(AbstractC6317a.m14163g(list.size(), arrayList6.size(), "app labels: ", ", in a list: "), new Object[0]);
                                if (size < 1) {
                                    fM20595b = 0.0f;
                                } else {
                                    f12 = size / 8;
                                    if (f12 > f11) {
                                        f13 = f11;
                                    } else {
                                        f13 = f12;
                                    }
                                    try {
                                        width2 = bitmap.getWidth() * 0.1f;
                                        arrayList9 = new ArrayList();
                                        for (Object obj11 : arrayList5) {
                                            boundaryType = ((BoundaryEntity) obj11).f16662c;
                                            if (boundaryType != BoundaryType.ICON) {
                                            }
                                            arrayList9.add(obj11);
                                        }
                                        arrayList10 = new ArrayList(AbstractC7333p.m15774d(arrayList9, 10));
                                        it3 = arrayList9.iterator();
                                        while (it3.hasNext()) {
                                            arrayList10.add(((BoundaryEntity) it3.next()).f16660a);
                                        }
                                        arrayList11 = new ArrayList();
                                        while (r4.hasNext()) {
                                            Rect rect2 = (Rect) obj;
                                            int i15 = (int) width2;
                                            iWidth = rect2.width();
                                            if (1 > iWidth) {
                                            }
                                        }
                                        if (arrayList11.isEmpty()) {
                                            f14 = 0.0f;
                                            fFloatValue = 0.0f;
                                        } else {
                                            if (bitmap.getConfig() == Bitmap.Config.HARDWARE) {
                                                bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, false);
                                            } else {
                                                bitmapCopy = bitmap;
                                            }
                                            arrayList12 = new ArrayList();
                                            for (Rect rect3 : arrayList11) {
                                                AbstractC6405j.m14275c(bitmapCopy);
                                                iArrM8296c = m8296c(bitmapCopy, rect3);
                                                if (iArrM8296c != null) {
                                                    it9 = SearchIcon.m8297b().iterator();
                                                    do {
                                                        if (it9.hasNext()) {
                                                            next = null;
                                                            break;
                                                        }
                                                        next = it9.next();
                                                        signature = ((SearchIcon) next).getSignature();
                                                        f14 = 0.0f;
                                                        try {
                                                            it10 = new C5479h(0, iArrM8296c.length - 1, 1).iterator();
                                                            iAbs = 0;
                                                            while (it10.f25227c) {
                                                                int iNextInt = it10.nextInt();
                                                                iAbs += Math.abs(iArrM8296c[iNextInt] - signature[iNextInt]);
                                                            }
                                                        } catch (Throwable th4) {
                                                            th = th4;
                                                            objM20541a2 = AbstractC11267qe.m20541a(th);
                                                            thM14262a2 = Result.m14262a(objM20541a2);
                                                            if (thM14262a2 != null) {
                                                                loggerBase.mo6510b(AbstractC2834b.m8492i("getSearchBarConfidence failed ", thM14262a2.getMessage()), new Object[0]);
                                                            }
                                                            fValueOf = Float.valueOf(f14);
                                                            if (objM20541a2 instanceof C6864m) {
                                                                objM20541a2 = fValueOf;
                                                            }
                                                            float fFloatValue2 = ((Number) objM20541a2).floatValue();
                                                            float height2 = bitmap.getHeight();
                                                            f15 = 0.78f * height2;
                                                            float f17 = height2 * 0.94f;
                                                            arrayList7 = new ArrayList();
                                                            while (r5.hasNext()) {
                                                                fExactCenterY = ((OcrData.LineInfo) obj).getRect().exactCenterY();
                                                                if (f15 > fExactCenterY) {
                                                                }
                                                            }
                                                            if (!arrayList7.isEmpty()) {
                                                                LoggerBase loggerBase3 = f17634b;
                                                                arrayList8 = new ArrayList(AbstractC7333p.m15774d(arrayList7, 10));
                                                                it2 = arrayList7.iterator();
                                                                while (it2.hasNext()) {
                                                                    arrayList8.add(((OcrData.LineInfo) it2.next()).getRect());
                                                                }
                                                                loggerBase3.mo6511c("bottom texts: " + arrayList8, new Object[0]);
                                                            }
                                                            if (arrayList7.isEmpty()) {
                                                                f16 = f14;
                                                            } else {
                                                                f16 = 0.3f;
                                                            }
                                                            fM20595b = AbstractC11346v1.m20595b((f13 + fFloatValue2) - f16, f14, f11);
                                                            if (fM20595b >= 0.5f) {
                                                                z11 = true;
                                                            } else {
                                                                z11 = false;
                                                            }
                                                            f17634b.mo6511c("confidence: " + fM20595b + " -> isHomeScreen: " + z11, new Object[0]);
                                                            return z11;
                                                        }
                                                    } while (iAbs / iArrM8296c.length > 10.0f);
                                                    SearchIcon searchIcon = (SearchIcon) next;
                                                    pair3 = searchIcon != null ? new Pair(rect3, searchIcon) : null;
                                                    if (pair3 != null) {
                                                        arrayList12.add(pair3);
                                                    }
                                                }
                                                if (pair3 != null) {
                                                    arrayList12.add(pair3);
                                                }
                                            }
                                            f14 = 0.0f;
                                            if (bitmapCopy != bitmap) {
                                                bitmapCopy.recycle();
                                            }
                                            arrayList13 = new ArrayList();
                                            for (Object obj12 : arrayList12) {
                                                if (((Pair) obj12).f28132b == SearchIcon.GOOGLE) {
                                                    arrayList13.add(obj12);
                                                }
                                            }
                                            it4 = arrayList13.iterator();
                                            if (it4.hasNext()) {
                                                Rect rect4 = (Rect) ((Pair) it4.next()).f28131a;
                                                ArrayList arrayList23 = new ArrayList();
                                                while (r8.hasNext()) {
                                                    pair2 = (Pair) obj;
                                                    Rect rect5 = (Rect) pair2.f28131a;
                                                    if (((SearchIcon) pair2.f28132b) == SearchIcon.GOOGLE) {
                                                    }
                                                }
                                                arrayList14 = new ArrayList(AbstractC7333p.m15774d(arrayList23, 10));
                                                it5 = arrayList23.iterator();
                                                while (it5.hasNext()) {
                                                    arrayList14.add((SearchIcon) ((Pair) it5.next()).f28132b);
                                                }
                                                Set setM15711A0 = AbstractC7332o.m15711A0(arrayList14);
                                                float confidence3 = SearchIcon.GOOGLE.getConfidence();
                                                it6 = setM15711A0.iterator();
                                                confidence = 0.0d;
                                                while (it6.hasNext()) {
                                                    confidence += (double) ((SearchIcon) it6.next()).getConfidence();
                                                }
                                                fMax = confidence3 + ((float) confidence);
                                                while (it4.hasNext()) {
                                                    Rect rect6 = (Rect) ((Pair) it4.next()).f28131a;
                                                    ArrayList arrayList24 = new ArrayList();
                                                    while (r13.hasNext()) {
                                                        pair = (Pair) obj;
                                                        Rect rect7 = (Rect) pair.f28131a;
                                                        if (((SearchIcon) pair.f28132b) == SearchIcon.GOOGLE) {
                                                        }
                                                    }
                                                    arrayList15 = new ArrayList(AbstractC7333p.m15774d(arrayList24, 10));
                                                    it7 = arrayList24.iterator();
                                                    while (it7.hasNext()) {
                                                        arrayList15.add((SearchIcon) ((Pair) it7.next()).f28132b);
                                                    }
                                                    Set setM15711A1 = AbstractC7332o.m15711A0(arrayList15);
                                                    float confidence4 = SearchIcon.GOOGLE.getConfidence();
                                                    it8 = setM15711A1.iterator();
                                                    confidence2 = 0.0d;
                                                    while (it8.hasNext()) {
                                                        confidence2 += (double) ((SearchIcon) it8.next()).getConfidence();
                                                    }
                                                    fMax = Math.max(fMax, confidence4 + ((float) confidence2));
                                                }
                                                fValueOf2 = Float.valueOf(fMax);
                                            } else {
                                                fValueOf2 = null;
                                            }
                                            if (fValueOf2 != null) {
                                                fFloatValue = fValueOf2.floatValue();
                                            } else {
                                                fFloatValue = 0.0f;
                                            }
                                            arrayList16 = new ArrayList(AbstractC7333p.m15774d(arrayList12, 10));
                                            for (Pair pair4 : arrayList12) {
                                                Object obj13 = pair4.f28132b;
                                                Object obj14 = pair4.f28131a;
                                                StringBuilder sb2 = new StringBuilder();
                                                sb2.append(obj13);
                                                sb2.append(obj14);
                                                arrayList16.add(sb2.toString());
                                            }
                                            loggerBase.mo6511c("search icons: " + arrayList16 + ", confidence: " + fFloatValue, new Object[0]);
                                        }
                                        objM20541a2 = Float.valueOf(fFloatValue);
                                    } catch (Throwable th5) {
                                        th = th5;
                                        f14 = 0.0f;
                                    }
                                    thM14262a2 = Result.m14262a(objM20541a2);
                                    if (thM14262a2 != null) {
                                        loggerBase.mo6510b(AbstractC2834b.m8492i("getSearchBarConfidence failed ", thM14262a2.getMessage()), new Object[0]);
                                    }
                                    fValueOf = Float.valueOf(f14);
                                    if (objM20541a2 instanceof C6864m) {
                                        objM20541a2 = fValueOf;
                                    }
                                    float fFloatValue3 = ((Number) objM20541a2).floatValue();
                                    float height3 = bitmap.getHeight();
                                    f15 = 0.78f * height3;
                                    float f18 = height3 * 0.94f;
                                    arrayList7 = new ArrayList();
                                    while (r5.hasNext()) {
                                        fExactCenterY = ((OcrData.LineInfo) obj).getRect().exactCenterY();
                                        if (f15 > fExactCenterY) {
                                        }
                                    }
                                    if (!arrayList7.isEmpty()) {
                                        LoggerBase loggerBase4 = f17634b;
                                        arrayList8 = new ArrayList(AbstractC7333p.m15774d(arrayList7, 10));
                                        it2 = arrayList7.iterator();
                                        while (it2.hasNext()) {
                                            arrayList8.add(((OcrData.LineInfo) it2.next()).getRect());
                                        }
                                        loggerBase4.mo6511c("bottom texts: " + arrayList8, new Object[0]);
                                    }
                                    if (arrayList7.isEmpty()) {
                                        f16 = 0.3f;
                                    } else {
                                        f16 = f14;
                                    }
                                    fM20595b = AbstractC11346v1.m20595b((f13 + fFloatValue3) - f16, f14, f11);
                                }
                                if (fM20595b >= 0.5f) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                f17634b.mo6511c("confidence: " + fM20595b + " -> isHomeScreen: " + z11, new Object[0]);
                                return z11;
                            }
                        }
                        f11 = 1.0f;
                        boolean zIsEmpty = arrayList22.isEmpty();
                        objM20541a = arrayList22;
                        if (!zIsEmpty) {
                            loggerBase2.mo6511c("freeform windows: " + arrayList22, new Object[0]);
                            objM20541a = arrayList22;
                        }
                    }
                } else {
                    objM20541a = list;
                    f11 = 1.0f;
                }
            } catch (Throwable th6) {
                th = th6;
                f11 = 1.0f;
            }
            thM14262a = Result.m14262a(objM20541a);
            if (thM14262a != null) {
                loggerBase2.mo6510b(AbstractC2834b.m8492i("getFreeformWindowRectList failed ", thM14262a.getMessage()), new Object[0]);
            }
            z9 = objM20541a instanceof C6864m;
            obj = objM20541a;
            if (z9) {
                obj = list;
            }
            c4003a = new C4003a(2, (List) obj);
            arrayList = new ArrayList();
            while (r6.hasNext()) {
                if (obj2 instanceof TextEntity) {
                    arrayList.add(obj2);
                }
            }
            textEntity = (TextEntity) AbstractC7332o.m15722J(arrayList);
            if (textEntity != null || (ocrData = textEntity.f16755b) == null) {
                blockList = null;
            } else {
                blockList = ocrData.getBlockList();
            }
            if (blockList == null) {
                blockList = list;
            }
            arrayList2 = new ArrayList();
            it = blockList.iterator();
            while (it.hasNext()) {
                AbstractC7337t.m15788r(arrayList2, ((OcrData.BlockInfo) it.next()).getLineList());
            }
            arrayList3 = new ArrayList();
            while (r6.hasNext()) {
                if (((Boolean) c4003a.invoke(((OcrData.LineInfo) obj3).getRect())).booleanValue()) {
                    arrayList3.add(obj3);
                }
            }
            arrayList4 = new ArrayList();
            while (r4.hasNext()) {
                if (obj4 instanceof BoundaryEntity) {
                    arrayList4.add(obj4);
                }
            }
            arrayList5 = new ArrayList();
            while (r6.hasNext()) {
                if (((Boolean) c4003a.invoke(((BoundaryEntity) obj5).f16660a)).booleanValue()) {
                    arrayList5.add(obj5);
                }
            }
            if (!arrayList3.isEmpty()) {
                set = f17635c;
                if (set == null) {
                    packageManager = context.getPackageManager();
                    Intent intentAddCategory2 = new Intent("android.intent.action.MAIN").addCategory("android.intent.category.LAUNCHER");
                    AbstractC6405j.m14277e(intentAddCategory2, "addCategory(...)");
                    List<ResolveInfo> listQueryIntentActivities2 = packageManager.queryIntentActivities(intentAddCategory2, 0);
                    AbstractC6405j.m14277e(listQueryIntentActivities2, "queryIntentActivities(...)");
                    arrayList18 = new ArrayList(AbstractC7333p.m15774d(listQueryIntentActivities2, 10));
                    it13 = listQueryIntentActivities2.iterator();
                    while (it13.hasNext()) {
                        arrayList18.add(m8295b(((ResolveInfo) it13.next()).loadLabel(packageManager).toString()));
                    }
                    arrayList19 = new ArrayList();
                    while (r2.hasNext()) {
                        if (((String) obj6).length() > 0) {
                            arrayList19.add(obj6);
                        }
                    }
                    objM20541a3 = AbstractC7332o.m15711A0(arrayList19);
                    thM14262a3 = Result.m14262a(objM20541a3);
                    if (thM14262a3 != null) {
                        f17634b.mo6510b(AbstractC2834b.m8492i("loadAppLabelSet failed ", thM14262a3.getMessage()), new Object[0]);
                    }
                    c7341x = C7341x.f30923a;
                    if (objM20541a3 instanceof C6864m) {
                        objM20541a3 = c7341x;
                    }
                    set = (Set) objM20541a3;
                    f17635c = set;
                }
                arrayList20 = new ArrayList();
                while (r3.hasNext()) {
                    HomeScreenDetector homeScreenDetector3 = f17633a;
                    String string3 = ((OcrData.LineInfo) obj7).toString();
                    homeScreenDetector3.getClass();
                    strM8295b = m8295b(string3);
                    if (strM8295b.length() != 0) {
                        if (set.contains(strM8295b)) {
                            it14 = f17637e.iterator();
                            do {
                                if (it14.hasNext()) {
                                    next2 = null;
                                    break;
                                }
                                next2 = it14.next();
                            } while (!AbstractC12172v.m21686g(strM8295b, (String) next2, false));
                            str = (String) next2;
                            if (str != null) {
                                strM21656K = AbstractC12165o.m21656K(strM8295b, str);
                                if (strM21656K.length() >= 3) {
                                    set2 = set;
                                    if ((set2 instanceof Collection) || !set2.isEmpty()) {
                                        it15 = set2.iterator();
                                        while (it15.hasNext()) {
                                            if (AbstractC12172v.m21694o((String) it15.next(), strM21656K, false)) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        arrayList20.add(obj7);
                        break;
                        break;
                    }
                }
                hashSet = new HashSet();
                arrayList21 = new ArrayList();
                while (r2.hasNext()) {
                    HomeScreenDetector homeScreenDetector4 = f17633a;
                    string = ((OcrData.LineInfo) obj8).toString();
                    homeScreenDetector4.getClass();
                    if (hashSet.add(m8295b(string))) {
                        arrayList21.add(obj8);
                    }
                }
                list = arrayList21;
            }
            width = bitmap.getWidth() * 0.02f;
            arrayList6 = new ArrayList();
            while (r8.hasNext()) {
                lineInfo = (OcrData.LineInfo) obj9;
                arrayList17 = new ArrayList();
                while (r13.hasNext()) {
                    if (Math.abs(((OcrData.LineInfo) obj10).getRect().left - lineInfo.getRect().left) <= width) {
                        arrayList17.add(obj10);
                    }
                }
                if (arrayList17.size() >= 3) {
                    it11 = arrayList17.iterator();
                    if (it11.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    i11 = ((OcrData.LineInfo) it11.next()).getRect().right;
                    while (it11.hasNext()) {
                        i14 = ((OcrData.LineInfo) it11.next()).getRect().right;
                        if (i11 < i14) {
                            i11 = i14;
                        }
                    }
                    it12 = arrayList17.iterator();
                    if (it12.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    i12 = ((OcrData.LineInfo) it12.next()).getRect().right;
                    while (it12.hasNext()) {
                        i13 = ((OcrData.LineInfo) it12.next()).getRect().right;
                        if (i12 > i13) {
                            i12 = i13;
                        }
                    }
                    if (i11 - i12 > width) {
                        arrayList6.add(obj9);
                    }
                }
            }
            size = list.size() - arrayList6.size();
            loggerBase = f17634b;
            loggerBase.mo6511c(AbstractC6317a.m14163g(list.size(), arrayList6.size(), "app labels: ", ", in a list: "), new Object[0]);
            if (size < 1) {
                fM20595b = 0.0f;
            } else {
                f12 = size / 8;
                if (f12 > f11) {
                    f13 = f11;
                } else {
                    f13 = f12;
                }
                width2 = bitmap.getWidth() * 0.1f;
                arrayList9 = new ArrayList();
                while (r4.hasNext()) {
                    boundaryType = ((BoundaryEntity) obj11).f16662c;
                    if (boundaryType != BoundaryType.ICON || boundaryType == BoundaryType.IMAGE) {
                        arrayList9.add(obj11);
                    }
                }
                arrayList10 = new ArrayList(AbstractC7333p.m15774d(arrayList9, 10));
                it3 = arrayList9.iterator();
                while (it3.hasNext()) {
                    arrayList10.add(((BoundaryEntity) it3.next()).f16660a);
                }
                arrayList11 = new ArrayList();
                for (Object obj15 : arrayList10) {
                    Rect rect8 = (Rect) obj15;
                    int i16 = (int) width2;
                    iWidth = rect8.width();
                    if (1 > iWidth && iWidth <= i16 && rect8.height() > 0) {
                        arrayList11.add(obj15);
                    }
                }
                if (arrayList11.isEmpty()) {
                    f14 = 0.0f;
                    fFloatValue = 0.0f;
                } else {
                    if (bitmap.getConfig() == Bitmap.Config.HARDWARE) {
                        bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, false);
                    } else {
                        bitmapCopy = bitmap;
                    }
                    arrayList12 = new ArrayList();
                    while (r7.hasNext()) {
                        AbstractC6405j.m14275c(bitmapCopy);
                        iArrM8296c = m8296c(bitmapCopy, rect3);
                        if (iArrM8296c != null) {
                            it9 = SearchIcon.m8297b().iterator();
                            do {
                                if (it9.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it9.next();
                                signature = ((SearchIcon) next).getSignature();
                                f14 = 0.0f;
                                it10 = new C5479h(0, iArrM8296c.length - 1, 1).iterator();
                                iAbs = 0;
                                while (it10.f25227c) {
                                    int iNextInt2 = it10.nextInt();
                                    iAbs += Math.abs(iArrM8296c[iNextInt2] - signature[iNextInt2]);
                                }
                            } while (iAbs / iArrM8296c.length > 10.0f);
                            SearchIcon searchIcon2 = (SearchIcon) next;
                            if (searchIcon2 != null) {
                            }
                            if (pair3 != null) {
                                arrayList12.add(pair3);
                            }
                        }
                        if (pair3 != null) {
                            arrayList12.add(pair3);
                        }
                    }
                    f14 = 0.0f;
                    if (bitmapCopy != bitmap) {
                        bitmapCopy.recycle();
                    }
                    arrayList13 = new ArrayList();
                    while (r2.hasNext()) {
                        if (((Pair) obj12).f28132b == SearchIcon.GOOGLE) {
                            arrayList13.add(obj12);
                        }
                    }
                    it4 = arrayList13.iterator();
                    if (it4.hasNext()) {
                        fValueOf2 = null;
                    } else {
                        Rect rect9 = (Rect) ((Pair) it4.next()).f28131a;
                        ArrayList arrayList25 = new ArrayList();
                        for (Object obj16 : arrayList12) {
                            pair2 = (Pair) obj16;
                            Rect rect10 = (Rect) pair2.f28131a;
                            if (((SearchIcon) pair2.f28132b) == SearchIcon.GOOGLE && rect10.exactCenterX() > rect9.exactCenterX() && Math.abs(rect10.exactCenterY() - rect9.exactCenterY()) <= rect9.height() / 2.0f) {
                                arrayList25.add(obj16);
                            }
                        }
                        arrayList14 = new ArrayList(AbstractC7333p.m15774d(arrayList25, 10));
                        it5 = arrayList25.iterator();
                        while (it5.hasNext()) {
                            arrayList14.add((SearchIcon) ((Pair) it5.next()).f28132b);
                        }
                        Set setM15711A2 = AbstractC7332o.m15711A0(arrayList14);
                        float confidence5 = SearchIcon.GOOGLE.getConfidence();
                        it6 = setM15711A2.iterator();
                        confidence = 0.0d;
                        while (it6.hasNext()) {
                            confidence += (double) ((SearchIcon) it6.next()).getConfidence();
                        }
                        fMax = confidence5 + ((float) confidence);
                        while (it4.hasNext()) {
                            Rect rect11 = (Rect) ((Pair) it4.next()).f28131a;
                            ArrayList arrayList26 = new ArrayList();
                            for (Object obj17 : arrayList12) {
                                pair = (Pair) obj17;
                                Rect rect12 = (Rect) pair.f28131a;
                                if (((SearchIcon) pair.f28132b) == SearchIcon.GOOGLE && rect12.exactCenterX() > rect11.exactCenterX() && Math.abs(rect12.exactCenterY() - rect11.exactCenterY()) <= rect11.height() / 2.0f) {
                                    arrayList26.add(obj17);
                                }
                            }
                            arrayList15 = new ArrayList(AbstractC7333p.m15774d(arrayList26, 10));
                            it7 = arrayList26.iterator();
                            while (it7.hasNext()) {
                                arrayList15.add((SearchIcon) ((Pair) it7.next()).f28132b);
                            }
                            Set setM15711A3 = AbstractC7332o.m15711A0(arrayList15);
                            float confidence6 = SearchIcon.GOOGLE.getConfidence();
                            it8 = setM15711A3.iterator();
                            confidence2 = 0.0d;
                            while (it8.hasNext()) {
                                confidence2 += (double) ((SearchIcon) it8.next()).getConfidence();
                            }
                            fMax = Math.max(fMax, confidence6 + ((float) confidence2));
                        }
                        fValueOf2 = Float.valueOf(fMax);
                    }
                    if (fValueOf2 != null) {
                        fFloatValue = fValueOf2.floatValue();
                    } else {
                        fFloatValue = 0.0f;
                    }
                    arrayList16 = new ArrayList(AbstractC7333p.m15774d(arrayList12, 10));
                    while (r4.hasNext()) {
                        Object obj18 = pair4.f28132b;
                        Object obj19 = pair4.f28131a;
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(obj18);
                        sb3.append(obj19);
                        arrayList16.add(sb3.toString());
                    }
                    loggerBase.mo6511c("search icons: " + arrayList16 + ", confidence: " + fFloatValue, new Object[0]);
                }
                objM20541a2 = Float.valueOf(fFloatValue);
                thM14262a2 = Result.m14262a(objM20541a2);
                if (thM14262a2 != null) {
                    loggerBase.mo6510b(AbstractC2834b.m8492i("getSearchBarConfidence failed ", thM14262a2.getMessage()), new Object[0]);
                }
                fValueOf = Float.valueOf(f14);
                if (objM20541a2 instanceof C6864m) {
                    objM20541a2 = fValueOf;
                }
                float fFloatValue4 = ((Number) objM20541a2).floatValue();
                float height4 = bitmap.getHeight();
                f15 = 0.78f * height4;
                float f19 = height4 * 0.94f;
                arrayList7 = new ArrayList();
                for (Object obj20 : arrayList3) {
                    fExactCenterY = ((OcrData.LineInfo) obj20).getRect().exactCenterY();
                    if (f15 > fExactCenterY && fExactCenterY <= f19) {
                        arrayList7.add(obj20);
                    }
                }
                if (!arrayList7.isEmpty()) {
                    LoggerBase loggerBase5 = f17634b;
                    arrayList8 = new ArrayList(AbstractC7333p.m15774d(arrayList7, 10));
                    it2 = arrayList7.iterator();
                    while (it2.hasNext()) {
                        arrayList8.add(((OcrData.LineInfo) it2.next()).getRect());
                    }
                    loggerBase5.mo6511c("bottom texts: " + arrayList8, new Object[0]);
                }
                if (arrayList7.isEmpty()) {
                    f16 = 0.3f;
                } else {
                    f16 = f14;
                }
                fM20595b = AbstractC11346v1.m20595b((f13 + fFloatValue4) - f16, f14, f11);
            }
        }
        if (fM20595b >= 0.5f) {
            z11 = true;
        } else {
            z11 = false;
        }
        f17634b.mo6511c("confidence: " + fM20595b + " -> isHomeScreen: " + z11, new Object[0]);
        return z11;
    }

    /* JADX INFO: renamed from: b */
    public static String m8295b(String str) {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < str.length(); i11++) {
            char cCharAt = str.charAt(i11);
            if (!AbstractC12524md.m22042c(cCharAt)) {
                sb2.append(cCharAt);
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: c */
    public static int[] m8296c(Bitmap bitmap, Rect rect) {
        float fWidth = rect.width() * 0.8f;
        float fHeight = rect.height() * 0.8f;
        char c11 = 2;
        float f11 = 2;
        float fExactCenterX = rect.exactCenterX() - (fWidth / f11);
        float fExactCenterY = rect.exactCenterY() - (fHeight / f11);
        if (fExactCenterX < 0.0f || fExactCenterY < 0.0f || fExactCenterX + fWidth > bitmap.getWidth() || fExactCenterY + fHeight > bitmap.getHeight()) {
            return null;
        }
        C5479h c5479hM20600g = AbstractC11346v1.m20600g(0, 16);
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(c5479hM20600g, 10));
        C5478g it = c5479hM20600g.iterator();
        while (it.f25227c) {
            int iNextInt = it.nextInt();
            int i11 = iNextInt / 4;
            int i12 = iNextInt % 4;
            float f12 = 4;
            int i13 = (int) (((i12 * fWidth) / f12) + fExactCenterX);
            int i14 = (int) (((i11 * fHeight) / f12) + fExactCenterY);
            int iMax = Math.max((int) ((((i12 + 1) * fWidth) / f12) + fExactCenterX), i13 + 1) - i13;
            int iMax2 = Math.max((int) ((((i11 + 1) * fHeight) / f12) + fExactCenterY), i14 + 1) - i14;
            int i15 = iMax * iMax2;
            int[] iArr = new int[i15];
            bitmap.getPixels(iArr, 0, iMax, i13, i14, iMax, iMax2);
            ArrayList arrayList2 = new ArrayList(i15);
            for (int i16 = 0; i16 < i15; i16++) {
                arrayList2.add(Integer.valueOf(Color.red(iArr[i16])));
            }
            float fM15769z = (float) AbstractC7332o.m15769z(arrayList2);
            ArrayList arrayList3 = new ArrayList(i15);
            for (int i17 = 0; i17 < i15; i17++) {
                arrayList3.add(Integer.valueOf(Color.green(iArr[i17])));
            }
            float fM15769z2 = (float) AbstractC7332o.m15769z(arrayList3);
            ArrayList arrayList4 = new ArrayList(i15);
            int i18 = 0;
            while (i18 < i15) {
                arrayList4.add(Integer.valueOf(Color.blue(iArr[i18])));
                i18++;
                c11 = c11;
            }
            char c12 = c11;
            float fM15769z3 = (float) AbstractC7332o.m15769z(arrayList4);
            float[] fArr = new float[3];
            fArr[0] = fM15769z;
            fArr[1] = fM15769z2;
            fArr[c12] = fM15769z3;
            arrayList.add(fArr);
            c11 = c12;
        }
        C5479h c5479hM20600g2 = AbstractC11346v1.m20600g(0, 3);
        ArrayList arrayList5 = new ArrayList(AbstractC7333p.m15774d(c5479hM20600g2, 10));
        C5478g it2 = c5479hM20600g2.iterator();
        while (it2.f25227c) {
            int iNextInt2 = it2.nextInt();
            ArrayList arrayList6 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                arrayList6.add(Float.valueOf(((float[]) it3.next())[iNextInt2]));
            }
            arrayList5.add(Float.valueOf((float) AbstractC7332o.m15767y(arrayList6)));
        }
        int size = arrayList.size() * 3;
        int[] iArr2 = new int[size];
        for (int i19 = 0; i19 < size; i19++) {
            int i21 = i19 % 3;
            iArr2[i19] = AbstractC4040a.m11465b(((float[]) arrayList.get(i19 / 3))[i21] - ((Number) arrayList5.get(i21)).floatValue());
        }
        return iArr2;
    }
}
