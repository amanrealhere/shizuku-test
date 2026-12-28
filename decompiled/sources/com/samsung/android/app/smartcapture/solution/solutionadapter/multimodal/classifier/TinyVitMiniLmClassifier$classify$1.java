package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.baseutil.textextraction.OcrDataUtils;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContext;
import com.samsung.android.app.smartcapture.solution.model.Classification;
import com.samsung.android.app.smartcapture.solution.model.MultimodalEntity;
import com.samsung.android.app.smartcapture.solution.model.TextEntity;
import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.NShotPolicy;
import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.ScreenClassificationConfig;
import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.SolutionConfig;
import com.samsung.android.app.smartcapture.solution.solutionadapter.embedding.FindSemanticTextRect;
import com.samsung.android.app.smartcapture.solution.solutionadapter.embedding.clip.ClipImageEncoder;
import com.samsung.android.app.smartcapture.solution.solutionadapter.embedding.minilm.MiniLmTextEncoder;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.NShotTinyVit;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import my.C7414b;
import org.tensorflow.lite.Interpreter;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p252jy.C6237f;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, m14256d2 = {"<anonymous>", "", "Lcom/samsung/android/app/smartcapture/solution/model/MultimodalEntity;", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.TinyVitMiniLmClassifier$classify$1", m18691f = "TinyVitMiniLmClassifier.kt", m18692l = {296, 113}, m18693m = "invokeSuspend", m18694v = 1)
final class TinyVitMiniLmClassifier$classify$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public Object f17249H;

    /* JADX INFO: renamed from: L */
    public Object f17250L;

    /* JADX INFO: renamed from: M */
    public Bitmap f17251M;

    /* JADX INFO: renamed from: Q */
    public MiniLmTextEncoder f17252Q;

    /* JADX INFO: renamed from: V1 */
    public final /* synthetic */ TinyVitMiniLmClassifier f17253V1;

    /* JADX INFO: renamed from: X */
    public int f17254X;

    /* JADX INFO: renamed from: Y */
    public long f17255Y;

    /* JADX INFO: renamed from: Z */
    public int f17256Z;

    /* JADX INFO: renamed from: e */
    public Mutex f17257e;

    /* JADX INFO: renamed from: f */
    public TinyVitMiniLmClassifier f17258f;

    /* JADX INFO: renamed from: h2 */
    public final /* synthetic */ Context f17259h2;

    /* JADX INFO: renamed from: i2 */
    public final /* synthetic */ ScreenAiContext f17260i2;

    /* JADX INFO: renamed from: j2 */
    public final /* synthetic */ List f17261j2;

    /* JADX INFO: renamed from: k2 */
    public final /* synthetic */ Bitmap f17262k2;

    /* JADX INFO: renamed from: s */
    public Object f17263s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TinyVitMiniLmClassifier$classify$1(TinyVitMiniLmClassifier tinyVitMiniLmClassifier, Context context, ScreenAiContext screenAiContext, List list, Bitmap bitmap, Continuation continuation) {
        super(2, continuation);
        this.f17253V1 = tinyVitMiniLmClassifier;
        this.f17259h2 = context;
        this.f17260i2 = screenAiContext;
        this.f17261j2 = list;
        this.f17262k2 = bitmap;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new TinyVitMiniLmClassifier$classify$1(this.f17253V1, this.f17259h2, this.f17260i2, this.f17261j2, this.f17262k2, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TinyVitMiniLmClassifier$classify$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0221 A[Catch: all -> 0x01ce, TryCatch #3 {all -> 0x01ce, blocks: (B:35:0x0116, B:39:0x0132, B:40:0x013b, B:46:0x014d, B:52:0x015c, B:55:0x0162, B:57:0x0168, B:59:0x016e, B:62:0x0175, B:65:0x017c, B:66:0x0180, B:68:0x0186, B:78:0x01b2, B:86:0x01c1, B:88:0x01c6, B:91:0x01d2, B:95:0x01df, B:97:0x01e7, B:99:0x01f1, B:100:0x01fd, B:101:0x0202, B:103:0x0221, B:104:0x0224, B:106:0x0229, B:108:0x0230, B:110:0x0238, B:114:0x0242, B:117:0x0251, B:118:0x0272, B:119:0x0276, B:121:0x0281, B:122:0x028a, B:124:0x029b, B:126:0x02b0, B:133:0x02bf, B:129:0x02b5, B:134:0x02e8, B:135:0x02eb, B:139:0x0314, B:142:0x0321, B:143:0x0339, B:145:0x033f, B:146:0x034d, B:156:0x0383, B:158:0x0389, B:168:0x03bf, B:170:0x03c5, B:180:0x03fb, B:182:0x0401, B:192:0x0437, B:194:0x043d, B:198:0x0448, B:201:0x0450, B:204:0x0458, B:205:0x0461, B:207:0x0467, B:209:0x049f, B:212:0x04b5, B:185:0x040d, B:186:0x041a, B:188:0x0420, B:173:0x03d1, B:174:0x03de, B:176:0x03e4, B:161:0x0395, B:162:0x03a2, B:164:0x03a8, B:149:0x0359, B:150:0x0366, B:152:0x036c), top: B:226:0x0116 }] */
    /* JADX WARN: Code duplicated, block: B:106:0x0229 A[Catch: all -> 0x01ce, TryCatch #3 {all -> 0x01ce, blocks: (B:35:0x0116, B:39:0x0132, B:40:0x013b, B:46:0x014d, B:52:0x015c, B:55:0x0162, B:57:0x0168, B:59:0x016e, B:62:0x0175, B:65:0x017c, B:66:0x0180, B:68:0x0186, B:78:0x01b2, B:86:0x01c1, B:88:0x01c6, B:91:0x01d2, B:95:0x01df, B:97:0x01e7, B:99:0x01f1, B:100:0x01fd, B:101:0x0202, B:103:0x0221, B:104:0x0224, B:106:0x0229, B:108:0x0230, B:110:0x0238, B:114:0x0242, B:117:0x0251, B:118:0x0272, B:119:0x0276, B:121:0x0281, B:122:0x028a, B:124:0x029b, B:126:0x02b0, B:133:0x02bf, B:129:0x02b5, B:134:0x02e8, B:135:0x02eb, B:139:0x0314, B:142:0x0321, B:143:0x0339, B:145:0x033f, B:146:0x034d, B:156:0x0383, B:158:0x0389, B:168:0x03bf, B:170:0x03c5, B:180:0x03fb, B:182:0x0401, B:192:0x0437, B:194:0x043d, B:198:0x0448, B:201:0x0450, B:204:0x0458, B:205:0x0461, B:207:0x0467, B:209:0x049f, B:212:0x04b5, B:185:0x040d, B:186:0x041a, B:188:0x0420, B:173:0x03d1, B:174:0x03de, B:176:0x03e4, B:161:0x0395, B:162:0x03a2, B:164:0x03a8, B:149:0x0359, B:150:0x0366, B:152:0x036c), top: B:226:0x0116 }] */
    /* JADX WARN: Code duplicated, block: B:111:0x023d  */
    /* JADX WARN: Code duplicated, block: B:114:0x0242 A[Catch: all -> 0x01ce, TryCatch #3 {all -> 0x01ce, blocks: (B:35:0x0116, B:39:0x0132, B:40:0x013b, B:46:0x014d, B:52:0x015c, B:55:0x0162, B:57:0x0168, B:59:0x016e, B:62:0x0175, B:65:0x017c, B:66:0x0180, B:68:0x0186, B:78:0x01b2, B:86:0x01c1, B:88:0x01c6, B:91:0x01d2, B:95:0x01df, B:97:0x01e7, B:99:0x01f1, B:100:0x01fd, B:101:0x0202, B:103:0x0221, B:104:0x0224, B:106:0x0229, B:108:0x0230, B:110:0x0238, B:114:0x0242, B:117:0x0251, B:118:0x0272, B:119:0x0276, B:121:0x0281, B:122:0x028a, B:124:0x029b, B:126:0x02b0, B:133:0x02bf, B:129:0x02b5, B:134:0x02e8, B:135:0x02eb, B:139:0x0314, B:142:0x0321, B:143:0x0339, B:145:0x033f, B:146:0x034d, B:156:0x0383, B:158:0x0389, B:168:0x03bf, B:170:0x03c5, B:180:0x03fb, B:182:0x0401, B:192:0x0437, B:194:0x043d, B:198:0x0448, B:201:0x0450, B:204:0x0458, B:205:0x0461, B:207:0x0467, B:209:0x049f, B:212:0x04b5, B:185:0x040d, B:186:0x041a, B:188:0x0420, B:173:0x03d1, B:174:0x03de, B:176:0x03e4, B:161:0x0395, B:162:0x03a2, B:164:0x03a8, B:149:0x0359, B:150:0x0366, B:152:0x036c), top: B:226:0x0116 }] */
    /* JADX WARN: Code duplicated, block: B:116:0x024f  */
    /* JADX WARN: Code duplicated, block: B:121:0x0281 A[Catch: all -> 0x01ce, LOOP:6: B:120:0x027f->B:121:0x0281, LOOP_END, TryCatch #3 {all -> 0x01ce, blocks: (B:35:0x0116, B:39:0x0132, B:40:0x013b, B:46:0x014d, B:52:0x015c, B:55:0x0162, B:57:0x0168, B:59:0x016e, B:62:0x0175, B:65:0x017c, B:66:0x0180, B:68:0x0186, B:78:0x01b2, B:86:0x01c1, B:88:0x01c6, B:91:0x01d2, B:95:0x01df, B:97:0x01e7, B:99:0x01f1, B:100:0x01fd, B:101:0x0202, B:103:0x0221, B:104:0x0224, B:106:0x0229, B:108:0x0230, B:110:0x0238, B:114:0x0242, B:117:0x0251, B:118:0x0272, B:119:0x0276, B:121:0x0281, B:122:0x028a, B:124:0x029b, B:126:0x02b0, B:133:0x02bf, B:129:0x02b5, B:134:0x02e8, B:135:0x02eb, B:139:0x0314, B:142:0x0321, B:143:0x0339, B:145:0x033f, B:146:0x034d, B:156:0x0383, B:158:0x0389, B:168:0x03bf, B:170:0x03c5, B:180:0x03fb, B:182:0x0401, B:192:0x0437, B:194:0x043d, B:198:0x0448, B:201:0x0450, B:204:0x0458, B:205:0x0461, B:207:0x0467, B:209:0x049f, B:212:0x04b5, B:185:0x040d, B:186:0x041a, B:188:0x0420, B:173:0x03d1, B:174:0x03de, B:176:0x03e4, B:161:0x0395, B:162:0x03a2, B:164:0x03a8, B:149:0x0359, B:150:0x0366, B:152:0x036c), top: B:226:0x0116 }] */
    /* JADX WARN: Code duplicated, block: B:124:0x029b A[Catch: all -> 0x01ce, TryCatch #3 {all -> 0x01ce, blocks: (B:35:0x0116, B:39:0x0132, B:40:0x013b, B:46:0x014d, B:52:0x015c, B:55:0x0162, B:57:0x0168, B:59:0x016e, B:62:0x0175, B:65:0x017c, B:66:0x0180, B:68:0x0186, B:78:0x01b2, B:86:0x01c1, B:88:0x01c6, B:91:0x01d2, B:95:0x01df, B:97:0x01e7, B:99:0x01f1, B:100:0x01fd, B:101:0x0202, B:103:0x0221, B:104:0x0224, B:106:0x0229, B:108:0x0230, B:110:0x0238, B:114:0x0242, B:117:0x0251, B:118:0x0272, B:119:0x0276, B:121:0x0281, B:122:0x028a, B:124:0x029b, B:126:0x02b0, B:133:0x02bf, B:129:0x02b5, B:134:0x02e8, B:135:0x02eb, B:139:0x0314, B:142:0x0321, B:143:0x0339, B:145:0x033f, B:146:0x034d, B:156:0x0383, B:158:0x0389, B:168:0x03bf, B:170:0x03c5, B:180:0x03fb, B:182:0x0401, B:192:0x0437, B:194:0x043d, B:198:0x0448, B:201:0x0450, B:204:0x0458, B:205:0x0461, B:207:0x0467, B:209:0x049f, B:212:0x04b5, B:185:0x040d, B:186:0x041a, B:188:0x0420, B:173:0x03d1, B:174:0x03de, B:176:0x03e4, B:161:0x0395, B:162:0x03a2, B:164:0x03a8, B:149:0x0359, B:150:0x0366, B:152:0x036c), top: B:226:0x0116 }] */
    /* JADX WARN: Code duplicated, block: B:137:0x030e  */
    /* JADX WARN: Code duplicated, block: B:139:0x0314 A[Catch: all -> 0x01ce, TryCatch #3 {all -> 0x01ce, blocks: (B:35:0x0116, B:39:0x0132, B:40:0x013b, B:46:0x014d, B:52:0x015c, B:55:0x0162, B:57:0x0168, B:59:0x016e, B:62:0x0175, B:65:0x017c, B:66:0x0180, B:68:0x0186, B:78:0x01b2, B:86:0x01c1, B:88:0x01c6, B:91:0x01d2, B:95:0x01df, B:97:0x01e7, B:99:0x01f1, B:100:0x01fd, B:101:0x0202, B:103:0x0221, B:104:0x0224, B:106:0x0229, B:108:0x0230, B:110:0x0238, B:114:0x0242, B:117:0x0251, B:118:0x0272, B:119:0x0276, B:121:0x0281, B:122:0x028a, B:124:0x029b, B:126:0x02b0, B:133:0x02bf, B:129:0x02b5, B:134:0x02e8, B:135:0x02eb, B:139:0x0314, B:142:0x0321, B:143:0x0339, B:145:0x033f, B:146:0x034d, B:156:0x0383, B:158:0x0389, B:168:0x03bf, B:170:0x03c5, B:180:0x03fb, B:182:0x0401, B:192:0x0437, B:194:0x043d, B:198:0x0448, B:201:0x0450, B:204:0x0458, B:205:0x0461, B:207:0x0467, B:209:0x049f, B:212:0x04b5, B:185:0x040d, B:186:0x041a, B:188:0x0420, B:173:0x03d1, B:174:0x03de, B:176:0x03e4, B:161:0x0395, B:162:0x03a2, B:164:0x03a8, B:149:0x0359, B:150:0x0366, B:152:0x036c), top: B:226:0x0116 }] */
    /* JADX WARN: Code duplicated, block: B:141:0x031f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:142:0x0321 A[Catch: all -> 0x01ce, TryCatch #3 {all -> 0x01ce, blocks: (B:35:0x0116, B:39:0x0132, B:40:0x013b, B:46:0x014d, B:52:0x015c, B:55:0x0162, B:57:0x0168, B:59:0x016e, B:62:0x0175, B:65:0x017c, B:66:0x0180, B:68:0x0186, B:78:0x01b2, B:86:0x01c1, B:88:0x01c6, B:91:0x01d2, B:95:0x01df, B:97:0x01e7, B:99:0x01f1, B:100:0x01fd, B:101:0x0202, B:103:0x0221, B:104:0x0224, B:106:0x0229, B:108:0x0230, B:110:0x0238, B:114:0x0242, B:117:0x0251, B:118:0x0272, B:119:0x0276, B:121:0x0281, B:122:0x028a, B:124:0x029b, B:126:0x02b0, B:133:0x02bf, B:129:0x02b5, B:134:0x02e8, B:135:0x02eb, B:139:0x0314, B:142:0x0321, B:143:0x0339, B:145:0x033f, B:146:0x034d, B:156:0x0383, B:158:0x0389, B:168:0x03bf, B:170:0x03c5, B:180:0x03fb, B:182:0x0401, B:192:0x0437, B:194:0x043d, B:198:0x0448, B:201:0x0450, B:204:0x0458, B:205:0x0461, B:207:0x0467, B:209:0x049f, B:212:0x04b5, B:185:0x040d, B:186:0x041a, B:188:0x0420, B:173:0x03d1, B:174:0x03de, B:176:0x03e4, B:161:0x0395, B:162:0x03a2, B:164:0x03a8, B:149:0x0359, B:150:0x0366, B:152:0x036c), top: B:226:0x0116 }] */
    /* JADX WARN: Code duplicated, block: B:145:0x033f A[Catch: all -> 0x01ce, LOOP:8: B:143:0x0339->B:145:0x033f, LOOP_END, TryCatch #3 {all -> 0x01ce, blocks: (B:35:0x0116, B:39:0x0132, B:40:0x013b, B:46:0x014d, B:52:0x015c, B:55:0x0162, B:57:0x0168, B:59:0x016e, B:62:0x0175, B:65:0x017c, B:66:0x0180, B:68:0x0186, B:78:0x01b2, B:86:0x01c1, B:88:0x01c6, B:91:0x01d2, B:95:0x01df, B:97:0x01e7, B:99:0x01f1, B:100:0x01fd, B:101:0x0202, B:103:0x0221, B:104:0x0224, B:106:0x0229, B:108:0x0230, B:110:0x0238, B:114:0x0242, B:117:0x0251, B:118:0x0272, B:119:0x0276, B:121:0x0281, B:122:0x028a, B:124:0x029b, B:126:0x02b0, B:133:0x02bf, B:129:0x02b5, B:134:0x02e8, B:135:0x02eb, B:139:0x0314, B:142:0x0321, B:143:0x0339, B:145:0x033f, B:146:0x034d, B:156:0x0383, B:158:0x0389, B:168:0x03bf, B:170:0x03c5, B:180:0x03fb, B:182:0x0401, B:192:0x0437, B:194:0x043d, B:198:0x0448, B:201:0x0450, B:204:0x0458, B:205:0x0461, B:207:0x0467, B:209:0x049f, B:212:0x04b5, B:185:0x040d, B:186:0x041a, B:188:0x0420, B:173:0x03d1, B:174:0x03de, B:176:0x03e4, B:161:0x0395, B:162:0x03a2, B:164:0x03a8, B:149:0x0359, B:150:0x0366, B:152:0x036c), top: B:226:0x0116 }] */
    /* JADX WARN: Code duplicated, block: B:148:0x0357  */
    /* JADX WARN: Code duplicated, block: B:149:0x0359 A[Catch: all -> 0x01ce, TryCatch #3 {all -> 0x01ce, blocks: (B:35:0x0116, B:39:0x0132, B:40:0x013b, B:46:0x014d, B:52:0x015c, B:55:0x0162, B:57:0x0168, B:59:0x016e, B:62:0x0175, B:65:0x017c, B:66:0x0180, B:68:0x0186, B:78:0x01b2, B:86:0x01c1, B:88:0x01c6, B:91:0x01d2, B:95:0x01df, B:97:0x01e7, B:99:0x01f1, B:100:0x01fd, B:101:0x0202, B:103:0x0221, B:104:0x0224, B:106:0x0229, B:108:0x0230, B:110:0x0238, B:114:0x0242, B:117:0x0251, B:118:0x0272, B:119:0x0276, B:121:0x0281, B:122:0x028a, B:124:0x029b, B:126:0x02b0, B:133:0x02bf, B:129:0x02b5, B:134:0x02e8, B:135:0x02eb, B:139:0x0314, B:142:0x0321, B:143:0x0339, B:145:0x033f, B:146:0x034d, B:156:0x0383, B:158:0x0389, B:168:0x03bf, B:170:0x03c5, B:180:0x03fb, B:182:0x0401, B:192:0x0437, B:194:0x043d, B:198:0x0448, B:201:0x0450, B:204:0x0458, B:205:0x0461, B:207:0x0467, B:209:0x049f, B:212:0x04b5, B:185:0x040d, B:186:0x041a, B:188:0x0420, B:173:0x03d1, B:174:0x03de, B:176:0x03e4, B:161:0x0395, B:162:0x03a2, B:164:0x03a8, B:149:0x0359, B:150:0x0366, B:152:0x036c), top: B:226:0x0116 }] */
    /* JADX WARN: Code duplicated, block: B:152:0x036c A[Catch: all -> 0x01ce, TryCatch #3 {all -> 0x01ce, blocks: (B:35:0x0116, B:39:0x0132, B:40:0x013b, B:46:0x014d, B:52:0x015c, B:55:0x0162, B:57:0x0168, B:59:0x016e, B:62:0x0175, B:65:0x017c, B:66:0x0180, B:68:0x0186, B:78:0x01b2, B:86:0x01c1, B:88:0x01c6, B:91:0x01d2, B:95:0x01df, B:97:0x01e7, B:99:0x01f1, B:100:0x01fd, B:101:0x0202, B:103:0x0221, B:104:0x0224, B:106:0x0229, B:108:0x0230, B:110:0x0238, B:114:0x0242, B:117:0x0251, B:118:0x0272, B:119:0x0276, B:121:0x0281, B:122:0x028a, B:124:0x029b, B:126:0x02b0, B:133:0x02bf, B:129:0x02b5, B:134:0x02e8, B:135:0x02eb, B:139:0x0314, B:142:0x0321, B:143:0x0339, B:145:0x033f, B:146:0x034d, B:156:0x0383, B:158:0x0389, B:168:0x03bf, B:170:0x03c5, B:180:0x03fb, B:182:0x0401, B:192:0x0437, B:194:0x043d, B:198:0x0448, B:201:0x0450, B:204:0x0458, B:205:0x0461, B:207:0x0467, B:209:0x049f, B:212:0x04b5, B:185:0x040d, B:186:0x041a, B:188:0x0420, B:173:0x03d1, B:174:0x03de, B:176:0x03e4, B:161:0x0395, B:162:0x03a2, B:164:0x03a8, B:149:0x0359, B:150:0x0366, B:152:0x036c), top: B:226:0x0116 }] */
    /* JADX WARN: Code duplicated, block: B:156:0x0383 A[Catch: all -> 0x01ce, TryCatch #3 {all -> 0x01ce, blocks: (B:35:0x0116, B:39:0x0132, B:40:0x013b, B:46:0x014d, B:52:0x015c, B:55:0x0162, B:57:0x0168, B:59:0x016e, B:62:0x0175, B:65:0x017c, B:66:0x0180, B:68:0x0186, B:78:0x01b2, B:86:0x01c1, B:88:0x01c6, B:91:0x01d2, B:95:0x01df, B:97:0x01e7, B:99:0x01f1, B:100:0x01fd, B:101:0x0202, B:103:0x0221, B:104:0x0224, B:106:0x0229, B:108:0x0230, B:110:0x0238, B:114:0x0242, B:117:0x0251, B:118:0x0272, B:119:0x0276, B:121:0x0281, B:122:0x028a, B:124:0x029b, B:126:0x02b0, B:133:0x02bf, B:129:0x02b5, B:134:0x02e8, B:135:0x02eb, B:139:0x0314, B:142:0x0321, B:143:0x0339, B:145:0x033f, B:146:0x034d, B:156:0x0383, B:158:0x0389, B:168:0x03bf, B:170:0x03c5, B:180:0x03fb, B:182:0x0401, B:192:0x0437, B:194:0x043d, B:198:0x0448, B:201:0x0450, B:204:0x0458, B:205:0x0461, B:207:0x0467, B:209:0x049f, B:212:0x04b5, B:185:0x040d, B:186:0x041a, B:188:0x0420, B:173:0x03d1, B:174:0x03de, B:176:0x03e4, B:161:0x0395, B:162:0x03a2, B:164:0x03a8, B:149:0x0359, B:150:0x0366, B:152:0x036c), top: B:226:0x0116 }] */
    /* JADX WARN: Code duplicated, block: B:157:0x0388  */
    /* JADX WARN: Code duplicated, block: B:160:0x0393  */
    /* JADX WARN: Code duplicated, block: B:161:0x0395 A[Catch: all -> 0x01ce, TryCatch #3 {all -> 0x01ce, blocks: (B:35:0x0116, B:39:0x0132, B:40:0x013b, B:46:0x014d, B:52:0x015c, B:55:0x0162, B:57:0x0168, B:59:0x016e, B:62:0x0175, B:65:0x017c, B:66:0x0180, B:68:0x0186, B:78:0x01b2, B:86:0x01c1, B:88:0x01c6, B:91:0x01d2, B:95:0x01df, B:97:0x01e7, B:99:0x01f1, B:100:0x01fd, B:101:0x0202, B:103:0x0221, B:104:0x0224, B:106:0x0229, B:108:0x0230, B:110:0x0238, B:114:0x0242, B:117:0x0251, B:118:0x0272, B:119:0x0276, B:121:0x0281, B:122:0x028a, B:124:0x029b, B:126:0x02b0, B:133:0x02bf, B:129:0x02b5, B:134:0x02e8, B:135:0x02eb, B:139:0x0314, B:142:0x0321, B:143:0x0339, B:145:0x033f, B:146:0x034d, B:156:0x0383, B:158:0x0389, B:168:0x03bf, B:170:0x03c5, B:180:0x03fb, B:182:0x0401, B:192:0x0437, B:194:0x043d, B:198:0x0448, B:201:0x0450, B:204:0x0458, B:205:0x0461, B:207:0x0467, B:209:0x049f, B:212:0x04b5, B:185:0x040d, B:186:0x041a, B:188:0x0420, B:173:0x03d1, B:174:0x03de, B:176:0x03e4, B:161:0x0395, B:162:0x03a2, B:164:0x03a8, B:149:0x0359, B:150:0x0366, B:152:0x036c), top: B:226:0x0116 }] */
    /* JADX WARN: Code duplicated, block: B:164:0x03a8 A[Catch: all -> 0x01ce, TryCatch #3 {all -> 0x01ce, blocks: (B:35:0x0116, B:39:0x0132, B:40:0x013b, B:46:0x014d, B:52:0x015c, B:55:0x0162, B:57:0x0168, B:59:0x016e, B:62:0x0175, B:65:0x017c, B:66:0x0180, B:68:0x0186, B:78:0x01b2, B:86:0x01c1, B:88:0x01c6, B:91:0x01d2, B:95:0x01df, B:97:0x01e7, B:99:0x01f1, B:100:0x01fd, B:101:0x0202, B:103:0x0221, B:104:0x0224, B:106:0x0229, B:108:0x0230, B:110:0x0238, B:114:0x0242, B:117:0x0251, B:118:0x0272, B:119:0x0276, B:121:0x0281, B:122:0x028a, B:124:0x029b, B:126:0x02b0, B:133:0x02bf, B:129:0x02b5, B:134:0x02e8, B:135:0x02eb, B:139:0x0314, B:142:0x0321, B:143:0x0339, B:145:0x033f, B:146:0x034d, B:156:0x0383, B:158:0x0389, B:168:0x03bf, B:170:0x03c5, B:180:0x03fb, B:182:0x0401, B:192:0x0437, B:194:0x043d, B:198:0x0448, B:201:0x0450, B:204:0x0458, B:205:0x0461, B:207:0x0467, B:209:0x049f, B:212:0x04b5, B:185:0x040d, B:186:0x041a, B:188:0x0420, B:173:0x03d1, B:174:0x03de, B:176:0x03e4, B:161:0x0395, B:162:0x03a2, B:164:0x03a8, B:149:0x0359, B:150:0x0366, B:152:0x036c), top: B:226:0x0116 }] */
    /* JADX WARN: Code duplicated, block: B:168:0x03bf A[Catch: all -> 0x01ce, TryCatch #3 {all -> 0x01ce, blocks: (B:35:0x0116, B:39:0x0132, B:40:0x013b, B:46:0x014d, B:52:0x015c, B:55:0x0162, B:57:0x0168, B:59:0x016e, B:62:0x0175, B:65:0x017c, B:66:0x0180, B:68:0x0186, B:78:0x01b2, B:86:0x01c1, B:88:0x01c6, B:91:0x01d2, B:95:0x01df, B:97:0x01e7, B:99:0x01f1, B:100:0x01fd, B:101:0x0202, B:103:0x0221, B:104:0x0224, B:106:0x0229, B:108:0x0230, B:110:0x0238, B:114:0x0242, B:117:0x0251, B:118:0x0272, B:119:0x0276, B:121:0x0281, B:122:0x028a, B:124:0x029b, B:126:0x02b0, B:133:0x02bf, B:129:0x02b5, B:134:0x02e8, B:135:0x02eb, B:139:0x0314, B:142:0x0321, B:143:0x0339, B:145:0x033f, B:146:0x034d, B:156:0x0383, B:158:0x0389, B:168:0x03bf, B:170:0x03c5, B:180:0x03fb, B:182:0x0401, B:192:0x0437, B:194:0x043d, B:198:0x0448, B:201:0x0450, B:204:0x0458, B:205:0x0461, B:207:0x0467, B:209:0x049f, B:212:0x04b5, B:185:0x040d, B:186:0x041a, B:188:0x0420, B:173:0x03d1, B:174:0x03de, B:176:0x03e4, B:161:0x0395, B:162:0x03a2, B:164:0x03a8, B:149:0x0359, B:150:0x0366, B:152:0x036c), top: B:226:0x0116 }] */
    /* JADX WARN: Code duplicated, block: B:169:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:172:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:173:0x03d1 A[Catch: all -> 0x01ce, TryCatch #3 {all -> 0x01ce, blocks: (B:35:0x0116, B:39:0x0132, B:40:0x013b, B:46:0x014d, B:52:0x015c, B:55:0x0162, B:57:0x0168, B:59:0x016e, B:62:0x0175, B:65:0x017c, B:66:0x0180, B:68:0x0186, B:78:0x01b2, B:86:0x01c1, B:88:0x01c6, B:91:0x01d2, B:95:0x01df, B:97:0x01e7, B:99:0x01f1, B:100:0x01fd, B:101:0x0202, B:103:0x0221, B:104:0x0224, B:106:0x0229, B:108:0x0230, B:110:0x0238, B:114:0x0242, B:117:0x0251, B:118:0x0272, B:119:0x0276, B:121:0x0281, B:122:0x028a, B:124:0x029b, B:126:0x02b0, B:133:0x02bf, B:129:0x02b5, B:134:0x02e8, B:135:0x02eb, B:139:0x0314, B:142:0x0321, B:143:0x0339, B:145:0x033f, B:146:0x034d, B:156:0x0383, B:158:0x0389, B:168:0x03bf, B:170:0x03c5, B:180:0x03fb, B:182:0x0401, B:192:0x0437, B:194:0x043d, B:198:0x0448, B:201:0x0450, B:204:0x0458, B:205:0x0461, B:207:0x0467, B:209:0x049f, B:212:0x04b5, B:185:0x040d, B:186:0x041a, B:188:0x0420, B:173:0x03d1, B:174:0x03de, B:176:0x03e4, B:161:0x0395, B:162:0x03a2, B:164:0x03a8, B:149:0x0359, B:150:0x0366, B:152:0x036c), top: B:226:0x0116 }] */
    /* JADX WARN: Code duplicated, block: B:176:0x03e4 A[Catch: all -> 0x01ce, TryCatch #3 {all -> 0x01ce, blocks: (B:35:0x0116, B:39:0x0132, B:40:0x013b, B:46:0x014d, B:52:0x015c, B:55:0x0162, B:57:0x0168, B:59:0x016e, B:62:0x0175, B:65:0x017c, B:66:0x0180, B:68:0x0186, B:78:0x01b2, B:86:0x01c1, B:88:0x01c6, B:91:0x01d2, B:95:0x01df, B:97:0x01e7, B:99:0x01f1, B:100:0x01fd, B:101:0x0202, B:103:0x0221, B:104:0x0224, B:106:0x0229, B:108:0x0230, B:110:0x0238, B:114:0x0242, B:117:0x0251, B:118:0x0272, B:119:0x0276, B:121:0x0281, B:122:0x028a, B:124:0x029b, B:126:0x02b0, B:133:0x02bf, B:129:0x02b5, B:134:0x02e8, B:135:0x02eb, B:139:0x0314, B:142:0x0321, B:143:0x0339, B:145:0x033f, B:146:0x034d, B:156:0x0383, B:158:0x0389, B:168:0x03bf, B:170:0x03c5, B:180:0x03fb, B:182:0x0401, B:192:0x0437, B:194:0x043d, B:198:0x0448, B:201:0x0450, B:204:0x0458, B:205:0x0461, B:207:0x0467, B:209:0x049f, B:212:0x04b5, B:185:0x040d, B:186:0x041a, B:188:0x0420, B:173:0x03d1, B:174:0x03de, B:176:0x03e4, B:161:0x0395, B:162:0x03a2, B:164:0x03a8, B:149:0x0359, B:150:0x0366, B:152:0x036c), top: B:226:0x0116 }] */
    /* JADX WARN: Code duplicated, block: B:180:0x03fb A[Catch: all -> 0x01ce, TryCatch #3 {all -> 0x01ce, blocks: (B:35:0x0116, B:39:0x0132, B:40:0x013b, B:46:0x014d, B:52:0x015c, B:55:0x0162, B:57:0x0168, B:59:0x016e, B:62:0x0175, B:65:0x017c, B:66:0x0180, B:68:0x0186, B:78:0x01b2, B:86:0x01c1, B:88:0x01c6, B:91:0x01d2, B:95:0x01df, B:97:0x01e7, B:99:0x01f1, B:100:0x01fd, B:101:0x0202, B:103:0x0221, B:104:0x0224, B:106:0x0229, B:108:0x0230, B:110:0x0238, B:114:0x0242, B:117:0x0251, B:118:0x0272, B:119:0x0276, B:121:0x0281, B:122:0x028a, B:124:0x029b, B:126:0x02b0, B:133:0x02bf, B:129:0x02b5, B:134:0x02e8, B:135:0x02eb, B:139:0x0314, B:142:0x0321, B:143:0x0339, B:145:0x033f, B:146:0x034d, B:156:0x0383, B:158:0x0389, B:168:0x03bf, B:170:0x03c5, B:180:0x03fb, B:182:0x0401, B:192:0x0437, B:194:0x043d, B:198:0x0448, B:201:0x0450, B:204:0x0458, B:205:0x0461, B:207:0x0467, B:209:0x049f, B:212:0x04b5, B:185:0x040d, B:186:0x041a, B:188:0x0420, B:173:0x03d1, B:174:0x03de, B:176:0x03e4, B:161:0x0395, B:162:0x03a2, B:164:0x03a8, B:149:0x0359, B:150:0x0366, B:152:0x036c), top: B:226:0x0116 }] */
    /* JADX WARN: Code duplicated, block: B:181:0x0400  */
    /* JADX WARN: Code duplicated, block: B:184:0x040b  */
    /* JADX WARN: Code duplicated, block: B:185:0x040d A[Catch: all -> 0x01ce, TryCatch #3 {all -> 0x01ce, blocks: (B:35:0x0116, B:39:0x0132, B:40:0x013b, B:46:0x014d, B:52:0x015c, B:55:0x0162, B:57:0x0168, B:59:0x016e, B:62:0x0175, B:65:0x017c, B:66:0x0180, B:68:0x0186, B:78:0x01b2, B:86:0x01c1, B:88:0x01c6, B:91:0x01d2, B:95:0x01df, B:97:0x01e7, B:99:0x01f1, B:100:0x01fd, B:101:0x0202, B:103:0x0221, B:104:0x0224, B:106:0x0229, B:108:0x0230, B:110:0x0238, B:114:0x0242, B:117:0x0251, B:118:0x0272, B:119:0x0276, B:121:0x0281, B:122:0x028a, B:124:0x029b, B:126:0x02b0, B:133:0x02bf, B:129:0x02b5, B:134:0x02e8, B:135:0x02eb, B:139:0x0314, B:142:0x0321, B:143:0x0339, B:145:0x033f, B:146:0x034d, B:156:0x0383, B:158:0x0389, B:168:0x03bf, B:170:0x03c5, B:180:0x03fb, B:182:0x0401, B:192:0x0437, B:194:0x043d, B:198:0x0448, B:201:0x0450, B:204:0x0458, B:205:0x0461, B:207:0x0467, B:209:0x049f, B:212:0x04b5, B:185:0x040d, B:186:0x041a, B:188:0x0420, B:173:0x03d1, B:174:0x03de, B:176:0x03e4, B:161:0x0395, B:162:0x03a2, B:164:0x03a8, B:149:0x0359, B:150:0x0366, B:152:0x036c), top: B:226:0x0116 }] */
    /* JADX WARN: Code duplicated, block: B:188:0x0420 A[Catch: all -> 0x01ce, TryCatch #3 {all -> 0x01ce, blocks: (B:35:0x0116, B:39:0x0132, B:40:0x013b, B:46:0x014d, B:52:0x015c, B:55:0x0162, B:57:0x0168, B:59:0x016e, B:62:0x0175, B:65:0x017c, B:66:0x0180, B:68:0x0186, B:78:0x01b2, B:86:0x01c1, B:88:0x01c6, B:91:0x01d2, B:95:0x01df, B:97:0x01e7, B:99:0x01f1, B:100:0x01fd, B:101:0x0202, B:103:0x0221, B:104:0x0224, B:106:0x0229, B:108:0x0230, B:110:0x0238, B:114:0x0242, B:117:0x0251, B:118:0x0272, B:119:0x0276, B:121:0x0281, B:122:0x028a, B:124:0x029b, B:126:0x02b0, B:133:0x02bf, B:129:0x02b5, B:134:0x02e8, B:135:0x02eb, B:139:0x0314, B:142:0x0321, B:143:0x0339, B:145:0x033f, B:146:0x034d, B:156:0x0383, B:158:0x0389, B:168:0x03bf, B:170:0x03c5, B:180:0x03fb, B:182:0x0401, B:192:0x0437, B:194:0x043d, B:198:0x0448, B:201:0x0450, B:204:0x0458, B:205:0x0461, B:207:0x0467, B:209:0x049f, B:212:0x04b5, B:185:0x040d, B:186:0x041a, B:188:0x0420, B:173:0x03d1, B:174:0x03de, B:176:0x03e4, B:161:0x0395, B:162:0x03a2, B:164:0x03a8, B:149:0x0359, B:150:0x0366, B:152:0x036c), top: B:226:0x0116 }] */
    /* JADX WARN: Code duplicated, block: B:192:0x0437 A[Catch: all -> 0x01ce, TryCatch #3 {all -> 0x01ce, blocks: (B:35:0x0116, B:39:0x0132, B:40:0x013b, B:46:0x014d, B:52:0x015c, B:55:0x0162, B:57:0x0168, B:59:0x016e, B:62:0x0175, B:65:0x017c, B:66:0x0180, B:68:0x0186, B:78:0x01b2, B:86:0x01c1, B:88:0x01c6, B:91:0x01d2, B:95:0x01df, B:97:0x01e7, B:99:0x01f1, B:100:0x01fd, B:101:0x0202, B:103:0x0221, B:104:0x0224, B:106:0x0229, B:108:0x0230, B:110:0x0238, B:114:0x0242, B:117:0x0251, B:118:0x0272, B:119:0x0276, B:121:0x0281, B:122:0x028a, B:124:0x029b, B:126:0x02b0, B:133:0x02bf, B:129:0x02b5, B:134:0x02e8, B:135:0x02eb, B:139:0x0314, B:142:0x0321, B:143:0x0339, B:145:0x033f, B:146:0x034d, B:156:0x0383, B:158:0x0389, B:168:0x03bf, B:170:0x03c5, B:180:0x03fb, B:182:0x0401, B:192:0x0437, B:194:0x043d, B:198:0x0448, B:201:0x0450, B:204:0x0458, B:205:0x0461, B:207:0x0467, B:209:0x049f, B:212:0x04b5, B:185:0x040d, B:186:0x041a, B:188:0x0420, B:173:0x03d1, B:174:0x03de, B:176:0x03e4, B:161:0x0395, B:162:0x03a2, B:164:0x03a8, B:149:0x0359, B:150:0x0366, B:152:0x036c), top: B:226:0x0116 }] */
    /* JADX WARN: Code duplicated, block: B:193:0x043c  */
    /* JADX WARN: Code duplicated, block: B:195:0x0443  */
    /* JADX WARN: Code duplicated, block: B:197:0x0446 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:198:0x0448 A[Catch: all -> 0x01ce, TryCatch #3 {all -> 0x01ce, blocks: (B:35:0x0116, B:39:0x0132, B:40:0x013b, B:46:0x014d, B:52:0x015c, B:55:0x0162, B:57:0x0168, B:59:0x016e, B:62:0x0175, B:65:0x017c, B:66:0x0180, B:68:0x0186, B:78:0x01b2, B:86:0x01c1, B:88:0x01c6, B:91:0x01d2, B:95:0x01df, B:97:0x01e7, B:99:0x01f1, B:100:0x01fd, B:101:0x0202, B:103:0x0221, B:104:0x0224, B:106:0x0229, B:108:0x0230, B:110:0x0238, B:114:0x0242, B:117:0x0251, B:118:0x0272, B:119:0x0276, B:121:0x0281, B:122:0x028a, B:124:0x029b, B:126:0x02b0, B:133:0x02bf, B:129:0x02b5, B:134:0x02e8, B:135:0x02eb, B:139:0x0314, B:142:0x0321, B:143:0x0339, B:145:0x033f, B:146:0x034d, B:156:0x0383, B:158:0x0389, B:168:0x03bf, B:170:0x03c5, B:180:0x03fb, B:182:0x0401, B:192:0x0437, B:194:0x043d, B:198:0x0448, B:201:0x0450, B:204:0x0458, B:205:0x0461, B:207:0x0467, B:209:0x049f, B:212:0x04b5, B:185:0x040d, B:186:0x041a, B:188:0x0420, B:173:0x03d1, B:174:0x03de, B:176:0x03e4, B:161:0x0395, B:162:0x03a2, B:164:0x03a8, B:149:0x0359, B:150:0x0366, B:152:0x036c), top: B:226:0x0116 }] */
    /* JADX WARN: Code duplicated, block: B:199:0x044d  */
    /* JADX WARN: Code duplicated, block: B:201:0x0450 A[Catch: all -> 0x01ce, TryCatch #3 {all -> 0x01ce, blocks: (B:35:0x0116, B:39:0x0132, B:40:0x013b, B:46:0x014d, B:52:0x015c, B:55:0x0162, B:57:0x0168, B:59:0x016e, B:62:0x0175, B:65:0x017c, B:66:0x0180, B:68:0x0186, B:78:0x01b2, B:86:0x01c1, B:88:0x01c6, B:91:0x01d2, B:95:0x01df, B:97:0x01e7, B:99:0x01f1, B:100:0x01fd, B:101:0x0202, B:103:0x0221, B:104:0x0224, B:106:0x0229, B:108:0x0230, B:110:0x0238, B:114:0x0242, B:117:0x0251, B:118:0x0272, B:119:0x0276, B:121:0x0281, B:122:0x028a, B:124:0x029b, B:126:0x02b0, B:133:0x02bf, B:129:0x02b5, B:134:0x02e8, B:135:0x02eb, B:139:0x0314, B:142:0x0321, B:143:0x0339, B:145:0x033f, B:146:0x034d, B:156:0x0383, B:158:0x0389, B:168:0x03bf, B:170:0x03c5, B:180:0x03fb, B:182:0x0401, B:192:0x0437, B:194:0x043d, B:198:0x0448, B:201:0x0450, B:204:0x0458, B:205:0x0461, B:207:0x0467, B:209:0x049f, B:212:0x04b5, B:185:0x040d, B:186:0x041a, B:188:0x0420, B:173:0x03d1, B:174:0x03de, B:176:0x03e4, B:161:0x0395, B:162:0x03a2, B:164:0x03a8, B:149:0x0359, B:150:0x0366, B:152:0x036c), top: B:226:0x0116 }] */
    /* JADX WARN: Code duplicated, block: B:202:0x0455 A[PHI: r0
      0x0455: PHI (r0v19 android.graphics.Rect) = (r0v18 android.graphics.Rect), (r0v22 android.graphics.Rect), (r0v23 android.graphics.Rect) binds: [B:140:0x031d, B:200:0x044e, B:201:0x0450] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:203:0x0457  */
    /* JADX WARN: Code duplicated, block: B:207:0x0467 A[Catch: all -> 0x01ce, TryCatch #3 {all -> 0x01ce, blocks: (B:35:0x0116, B:39:0x0132, B:40:0x013b, B:46:0x014d, B:52:0x015c, B:55:0x0162, B:57:0x0168, B:59:0x016e, B:62:0x0175, B:65:0x017c, B:66:0x0180, B:68:0x0186, B:78:0x01b2, B:86:0x01c1, B:88:0x01c6, B:91:0x01d2, B:95:0x01df, B:97:0x01e7, B:99:0x01f1, B:100:0x01fd, B:101:0x0202, B:103:0x0221, B:104:0x0224, B:106:0x0229, B:108:0x0230, B:110:0x0238, B:114:0x0242, B:117:0x0251, B:118:0x0272, B:119:0x0276, B:121:0x0281, B:122:0x028a, B:124:0x029b, B:126:0x02b0, B:133:0x02bf, B:129:0x02b5, B:134:0x02e8, B:135:0x02eb, B:139:0x0314, B:142:0x0321, B:143:0x0339, B:145:0x033f, B:146:0x034d, B:156:0x0383, B:158:0x0389, B:168:0x03bf, B:170:0x03c5, B:180:0x03fb, B:182:0x0401, B:192:0x0437, B:194:0x043d, B:198:0x0448, B:201:0x0450, B:204:0x0458, B:205:0x0461, B:207:0x0467, B:209:0x049f, B:212:0x04b5, B:185:0x040d, B:186:0x041a, B:188:0x0420, B:173:0x03d1, B:174:0x03de, B:176:0x03e4, B:161:0x0395, B:162:0x03a2, B:164:0x03a8, B:149:0x0359, B:150:0x0366, B:152:0x036c), top: B:226:0x0116 }] */
    /* JADX WARN: Code duplicated, block: B:209:0x049f A[Catch: all -> 0x01ce, TryCatch #3 {all -> 0x01ce, blocks: (B:35:0x0116, B:39:0x0132, B:40:0x013b, B:46:0x014d, B:52:0x015c, B:55:0x0162, B:57:0x0168, B:59:0x016e, B:62:0x0175, B:65:0x017c, B:66:0x0180, B:68:0x0186, B:78:0x01b2, B:86:0x01c1, B:88:0x01c6, B:91:0x01d2, B:95:0x01df, B:97:0x01e7, B:99:0x01f1, B:100:0x01fd, B:101:0x0202, B:103:0x0221, B:104:0x0224, B:106:0x0229, B:108:0x0230, B:110:0x0238, B:114:0x0242, B:117:0x0251, B:118:0x0272, B:119:0x0276, B:121:0x0281, B:122:0x028a, B:124:0x029b, B:126:0x02b0, B:133:0x02bf, B:129:0x02b5, B:134:0x02e8, B:135:0x02eb, B:139:0x0314, B:142:0x0321, B:143:0x0339, B:145:0x033f, B:146:0x034d, B:156:0x0383, B:158:0x0389, B:168:0x03bf, B:170:0x03c5, B:180:0x03fb, B:182:0x0401, B:192:0x0437, B:194:0x043d, B:198:0x0448, B:201:0x0450, B:204:0x0458, B:205:0x0461, B:207:0x0467, B:209:0x049f, B:212:0x04b5, B:185:0x040d, B:186:0x041a, B:188:0x0420, B:173:0x03d1, B:174:0x03de, B:176:0x03e4, B:161:0x0395, B:162:0x03a2, B:164:0x03a8, B:149:0x0359, B:150:0x0366, B:152:0x036c), top: B:226:0x0116 }] */
    /* JADX WARN: Code duplicated, block: B:210:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:229:0x0149 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:231:0x013b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:243:0x0272 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:251:0x04b5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:254:0x0461 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:257:0x0433 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:259:0x041a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:261:0x03f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:264:0x03de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:267:0x03bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:269:0x03a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:272:0x037f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:274:0x0366 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:37:0x0122 A[Catch: all -> 0x0033, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0033, blocks: (B:7:0x002a, B:37:0x0122, B:42:0x0141, B:44:0x0149, B:48:0x0155, B:71:0x0194, B:73:0x019a, B:75:0x019e, B:80:0x01b6, B:83:0x01bc), top: B:225:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0132 A[Catch: all -> 0x01ce, TRY_ENTER, TryCatch #3 {all -> 0x01ce, blocks: (B:35:0x0116, B:39:0x0132, B:40:0x013b, B:46:0x014d, B:52:0x015c, B:55:0x0162, B:57:0x0168, B:59:0x016e, B:62:0x0175, B:65:0x017c, B:66:0x0180, B:68:0x0186, B:78:0x01b2, B:86:0x01c1, B:88:0x01c6, B:91:0x01d2, B:95:0x01df, B:97:0x01e7, B:99:0x01f1, B:100:0x01fd, B:101:0x0202, B:103:0x0221, B:104:0x0224, B:106:0x0229, B:108:0x0230, B:110:0x0238, B:114:0x0242, B:117:0x0251, B:118:0x0272, B:119:0x0276, B:121:0x0281, B:122:0x028a, B:124:0x029b, B:126:0x02b0, B:133:0x02bf, B:129:0x02b5, B:134:0x02e8, B:135:0x02eb, B:139:0x0314, B:142:0x0321, B:143:0x0339, B:145:0x033f, B:146:0x034d, B:156:0x0383, B:158:0x0389, B:168:0x03bf, B:170:0x03c5, B:180:0x03fb, B:182:0x0401, B:192:0x0437, B:194:0x043d, B:198:0x0448, B:201:0x0450, B:204:0x0458, B:205:0x0461, B:207:0x0467, B:209:0x049f, B:212:0x04b5, B:185:0x040d, B:186:0x041a, B:188:0x0420, B:173:0x03d1, B:174:0x03de, B:176:0x03e4, B:161:0x0395, B:162:0x03a2, B:164:0x03a8, B:149:0x0359, B:150:0x0366, B:152:0x036c), top: B:226:0x0116 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x0141 A[Catch: all -> 0x0033, TRY_ENTER, TryCatch #2 {all -> 0x0033, blocks: (B:7:0x002a, B:37:0x0122, B:42:0x0141, B:44:0x0149, B:48:0x0155, B:71:0x0194, B:73:0x019a, B:75:0x019e, B:80:0x01b6, B:83:0x01bc), top: B:225:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0155 A[Catch: all -> 0x0033, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0033, blocks: (B:7:0x002a, B:37:0x0122, B:42:0x0141, B:44:0x0149, B:48:0x0155, B:71:0x0194, B:73:0x019a, B:75:0x019e, B:80:0x01b6, B:83:0x01bc), top: B:225:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:51:0x015a  */
    /* JADX WARN: Code duplicated, block: B:77:0x01b1 A[EDGE_INSN: B:77:0x01b1->B:78:0x01b2 BREAK  A[LOOP:1: B:66:0x0180->B:235:?]] */
    /* JADX WARN: Code duplicated, block: B:80:0x01b6 A[Catch: all -> 0x0033, TRY_ENTER, TryCatch #2 {all -> 0x0033, blocks: (B:7:0x002a, B:37:0x0122, B:42:0x0141, B:44:0x0149, B:48:0x0155, B:71:0x0194, B:73:0x019a, B:75:0x019e, B:80:0x01b6, B:83:0x01bc), top: B:225:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:81:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:83:0x01bc A[Catch: all -> 0x0033, TRY_LEAVE, TryCatch #2 {all -> 0x0033, blocks: (B:7:0x002a, B:37:0x0122, B:42:0x0141, B:44:0x0149, B:48:0x0155, B:71:0x0194, B:73:0x019a, B:75:0x019e, B:80:0x01b6, B:83:0x01bc), top: B:225:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:85:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:88:0x01c6 A[Catch: all -> 0x01ce, LOOP:2: B:87:0x01c4->B:88:0x01c6, LOOP_END, TryCatch #3 {all -> 0x01ce, blocks: (B:35:0x0116, B:39:0x0132, B:40:0x013b, B:46:0x014d, B:52:0x015c, B:55:0x0162, B:57:0x0168, B:59:0x016e, B:62:0x0175, B:65:0x017c, B:66:0x0180, B:68:0x0186, B:78:0x01b2, B:86:0x01c1, B:88:0x01c6, B:91:0x01d2, B:95:0x01df, B:97:0x01e7, B:99:0x01f1, B:100:0x01fd, B:101:0x0202, B:103:0x0221, B:104:0x0224, B:106:0x0229, B:108:0x0230, B:110:0x0238, B:114:0x0242, B:117:0x0251, B:118:0x0272, B:119:0x0276, B:121:0x0281, B:122:0x028a, B:124:0x029b, B:126:0x02b0, B:133:0x02bf, B:129:0x02b5, B:134:0x02e8, B:135:0x02eb, B:139:0x0314, B:142:0x0321, B:143:0x0339, B:145:0x033f, B:146:0x034d, B:156:0x0383, B:158:0x0389, B:168:0x03bf, B:170:0x03c5, B:180:0x03fb, B:182:0x0401, B:192:0x0437, B:194:0x043d, B:198:0x0448, B:201:0x0450, B:204:0x0458, B:205:0x0461, B:207:0x0467, B:209:0x049f, B:212:0x04b5, B:185:0x040d, B:186:0x041a, B:188:0x0420, B:173:0x03d1, B:174:0x03de, B:176:0x03e4, B:161:0x0395, B:162:0x03a2, B:164:0x03a8, B:149:0x0359, B:150:0x0366, B:152:0x036c), top: B:226:0x0116 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x01da  */
    /* JADX WARN: Code duplicated, block: B:95:0x01df A[Catch: all -> 0x01ce, TryCatch #3 {all -> 0x01ce, blocks: (B:35:0x0116, B:39:0x0132, B:40:0x013b, B:46:0x014d, B:52:0x015c, B:55:0x0162, B:57:0x0168, B:59:0x016e, B:62:0x0175, B:65:0x017c, B:66:0x0180, B:68:0x0186, B:78:0x01b2, B:86:0x01c1, B:88:0x01c6, B:91:0x01d2, B:95:0x01df, B:97:0x01e7, B:99:0x01f1, B:100:0x01fd, B:101:0x0202, B:103:0x0221, B:104:0x0224, B:106:0x0229, B:108:0x0230, B:110:0x0238, B:114:0x0242, B:117:0x0251, B:118:0x0272, B:119:0x0276, B:121:0x0281, B:122:0x028a, B:124:0x029b, B:126:0x02b0, B:133:0x02bf, B:129:0x02b5, B:134:0x02e8, B:135:0x02eb, B:139:0x0314, B:142:0x0321, B:143:0x0339, B:145:0x033f, B:146:0x034d, B:156:0x0383, B:158:0x0389, B:168:0x03bf, B:170:0x03c5, B:180:0x03fb, B:182:0x0401, B:192:0x0437, B:194:0x043d, B:198:0x0448, B:201:0x0450, B:204:0x0458, B:205:0x0461, B:207:0x0467, B:209:0x049f, B:212:0x04b5, B:185:0x040d, B:186:0x041a, B:188:0x0420, B:173:0x03d1, B:174:0x03de, B:176:0x03e4, B:161:0x0395, B:162:0x03a2, B:164:0x03a8, B:149:0x0359, B:150:0x0366, B:152:0x036c), top: B:226:0x0116 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x01e7 A[Catch: all -> 0x01ce, TryCatch #3 {all -> 0x01ce, blocks: (B:35:0x0116, B:39:0x0132, B:40:0x013b, B:46:0x014d, B:52:0x015c, B:55:0x0162, B:57:0x0168, B:59:0x016e, B:62:0x0175, B:65:0x017c, B:66:0x0180, B:68:0x0186, B:78:0x01b2, B:86:0x01c1, B:88:0x01c6, B:91:0x01d2, B:95:0x01df, B:97:0x01e7, B:99:0x01f1, B:100:0x01fd, B:101:0x0202, B:103:0x0221, B:104:0x0224, B:106:0x0229, B:108:0x0230, B:110:0x0238, B:114:0x0242, B:117:0x0251, B:118:0x0272, B:119:0x0276, B:121:0x0281, B:122:0x028a, B:124:0x029b, B:126:0x02b0, B:133:0x02bf, B:129:0x02b5, B:134:0x02e8, B:135:0x02eb, B:139:0x0314, B:142:0x0321, B:143:0x0339, B:145:0x033f, B:146:0x034d, B:156:0x0383, B:158:0x0389, B:168:0x03bf, B:170:0x03c5, B:180:0x03fb, B:182:0x0401, B:192:0x0437, B:194:0x043d, B:198:0x0448, B:201:0x0450, B:204:0x0458, B:205:0x0461, B:207:0x0467, B:209:0x049f, B:212:0x04b5, B:185:0x040d, B:186:0x041a, B:188:0x0420, B:173:0x03d1, B:174:0x03de, B:176:0x03e4, B:161:0x0395, B:162:0x03a2, B:164:0x03a8, B:149:0x0359, B:150:0x0366, B:152:0x036c), top: B:226:0x0116 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x01ee  */
    /* JADX WARN: Instruction removed from duplicated block: B:207:0x0467, please report this as an issue */
    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) throws Throwable {
        TinyVitMiniLmClassifier tinyVitMiniLmClassifier;
        Context context;
        ScreenAiContext screenAiContext;
        List list;
        Bitmap bitmap;
        Mutex mutex;
        int i11;
        List list2;
        Object obj2;
        String strM6708b;
        Object objM2355M;
        long j11;
        OcrData ocrData;
        MiniLmTextEncoder miniLmTextEncoder;
        TinyVitMiniLmClassifier tinyVitMiniLmClassifier2;
        List list3;
        String[] strArr;
        Object obj3;
        Object obj4;
        float[][][] fArr;
        Pair pair;
        ArrayList arrayList;
        TextEntity textEntity;
        List list4;
        SolutionConfig solutionConfig;
        LoggerBase loggerBase;
        LinkedHashMap linkedHashMapM8141a;
        ClipImageEncoder clipImageEncoder;
        int i12;
        int i13;
        float[][] fArr2;
        int i14;
        float[][][] fArr3;
        int i15;
        int i16;
        float[][] fArr4;
        Object[] objArr;
        HashMap map;
        Interpreter interpreter;
        int length;
        int i17;
        int i18;
        int length2;
        Integer[] numArr;
        int length3;
        int i19;
        ArrayList<Pair> arrayList2;
        int i21;
        Rect rectM8085b;
        Rect rect;
        ArrayList arrayList3;
        Object obj5;
        Object obj6;
        Classification classificationM7876a;
        MultimodalEntity multimodalEntity;
        Rect rect2;
        ArrayList arrayList4;
        Iterator it;
        Iterator it2;
        Integer num;
        Integer num2;
        int iIntValue;
        Iterator it3;
        Integer num3;
        Integer num4;
        int iIntValue2;
        Iterator it4;
        Integer num5;
        Integer num6;
        int iIntValue3;
        Iterator it5;
        Integer num7;
        Integer num8;
        int iIntValue4;
        float[] fArr5;
        Integer num9;
        Integer num10;
        String str;
        float fFloatValue;
        float f11;
        Float f12;
        int i22;
        float[] fArr6;
        ScreenClassificationConfig screenClassificationConfig;
        NShotPolicy nShotPolicy;
        List supportedLanguages;
        float[] fArr7;
        NShotTinyVit nShotTinyVit;
        List list5;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i23 = this.f17256Z;
        C7339v c7339v = C7339v.f30921a;
        try {
            if (i23 == 0) {
                AbstractC11267qe.m20542b(obj);
                C7414b c7414b = TinyVitMiniLmClassifier.f17240e;
                this.f17257e = c7414b;
                tinyVitMiniLmClassifier = this.f17253V1;
                this.f17258f = tinyVitMiniLmClassifier;
                context = this.f17259h2;
                this.f17263s = context;
                screenAiContext = this.f17260i2;
                this.f17249H = screenAiContext;
                list = this.f17261j2;
                this.f17250L = list;
                bitmap = this.f17262k2;
                this.f17251M = bitmap;
                this.f17254X = 0;
                this.f17256Z = 1;
                if (c7414b.mo14314a(this) != enumC9174a) {
                    mutex = c7414b;
                    i11 = 0;
                }
                return enumC9174a;
            }
            if (i23 != 1) {
                if (i23 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j11 = this.f17255Y;
                miniLmTextEncoder = this.f17252Q;
                strArr = (String[]) this.f17250L;
                ocrData = (OcrData) this.f17249H;
                list3 = (List) this.f17263s;
                tinyVitMiniLmClassifier2 = this.f17258f;
                mutex = this.f17257e;
                try {
                    AbstractC11267qe.m20542b(obj);
                    objM2355M = obj;
                    try {
                        Pair pair2 = (Pair) objM2355M;
                        fArr = (float[][][]) pair2.f28131a;
                        pair = (Pair) pair2.f28132b;
                        if (fArr == null) {
                            tinyVitMiniLmClassifier2.f17246b.mo6509a("textFeature is null", new Object[0]);
                            obj3 = null;
                            mutex = mutex;
                            obj4 = c7339v;
                        } else {
                            arrayList = new ArrayList();
                            for (Object obj7 : list3) {
                                if (obj7 instanceof TextEntity) {
                                    arrayList.add(obj7);
                                }
                            }
                            textEntity = (TextEntity) AbstractC7332o.m15722J(arrayList);
                            if (textEntity != null) {
                                list5 = textEntity.f16757d;
                                list4 = list5;
                                if (list5 == null) {
                                    list4 = c7339v;
                                }
                            } else {
                                list4 = c7339v;
                            }
                            solutionConfig = tinyVitMiniLmClassifier2.f17245a;
                            loggerBase = tinyVitMiniLmClassifier2.f17246b;
                            if (solutionConfig != null && (screenClassificationConfig = solutionConfig.getScreenClassificationConfig()) != null && (nShotPolicy = screenClassificationConfig.getNShotPolicy()) != null && (supportedLanguages = nShotPolicy.getSupportedLanguages()) != null && !list4.isEmpty()) {
                                Iterator it6 = list4.iterator();
                                while (true) {
                                    if (it6.hasNext()) {
                                        if (supportedLanguages.contains((String) it6.next())) {
                                            if (pair != null && (fArr7 = (float[]) pair.f28132b) != null && (nShotTinyVit = TinyVitMiniLmClassifier.f17243h) != null) {
                                                loggerBase.mo6511c("NShotTinyVit inference started", new Object[0]);
                                                linkedHashMapM8141a = nShotTinyVit.m8141a(TinyVitMiniLmClassifier.f17244i, nShotTinyVit.m8142b(fArr7));
                                                break;
                                            }
                                            break;
                                        }
                                    }
                                    linkedHashMapM8141a = null;
                                    break;
                                }
                            }
                            linkedHashMapM8141a = null;
                            break;
                            clipImageEncoder = TinyVitMiniLmClassifier.f17242g;
                            if (clipImageEncoder != null) {
                                i12 = clipImageEncoder.f17025e;
                            } else {
                                i12 = 0;
                            }
                            if (clipImageEncoder != null) {
                                i13 = clipImageEncoder.f17026f;
                            } else {
                                i13 = 256;
                            }
                            fArr2 = new float[i12][];
                            for (i14 = 0; i14 < i12; i14++) {
                                fArr2[i14] = new float[i13];
                            }
                            fArr3 = new float[][][]{fArr2};
                            i15 = 0;
                            i16 = 0;
                            while (i15 < i12) {
                                long j12 = j11;
                                for (i22 = 0; i22 < i13; i22++) {
                                    float[] fArr8 = fArr3[0][i15];
                                    if (pair != null) {
                                        fArr6 = (float[]) pair.f28131a;
                                    } else {
                                        fArr6 = null;
                                    }
                                    AbstractC6405j.m14275c(fArr6);
                                    fArr8[i22] = fArr6[i16];
                                    i16++;
                                }
                                i15++;
                                j11 = j12;
                            }
                            long j13 = j11;
                            fArr4 = new float[][]{new float[strArr.length]};
                            objArr = new Object[]{fArr3, fArr};
                            map = new HashMap();
                            map.put(new Integer(0), fArr4);
                            interpreter = TinyVitMiniLmClassifier.f17241f;
                            if (interpreter != null) {
                                interpreter.m17012h(objArr, map);
                            }
                            length = strArr.length;
                            i17 = 0;
                            i18 = 0;
                            while (i17 < length) {
                                str = strArr[i17];
                                int i24 = i18 + 1;
                                if (linkedHashMapM8141a != null || (f12 = (Float) linkedHashMapM8141a.get(str)) == null) {
                                    fFloatValue = 0.0f;
                                } else {
                                    fFloatValue = f12.floatValue();
                                }
                                if (fFloatValue > 0.0f) {
                                    float[] fArr9 = fArr4[0];
                                    f11 = fArr9[i18] + fFloatValue;
                                    if (f11 > 1.0f) {
                                        f11 = 1.0f;
                                    }
                                    fArr9[i18] = f11;
                                    loggerBase.mo6511c("Updated " + str + " add nShot score " + fFloatValue, new Object[0]);
                                }
                                i17++;
                                i18 = i24;
                            }
                            final float[] fArr10 = fArr4[0];
                            length2 = fArr10.length;
                            numArr = new Integer[length2];
                            length3 = fArr10.length;
                            for (i19 = 0; i19 < length3; i19++) {
                                numArr[i19] = Integer.valueOf(i19);
                            }
                            Arrays.sort(numArr, new Comparator<Integer>() { // from class: com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.TinyVitMiniLmClassifier$sortIndicesDesc$1
                                @Override // java.util.Comparator
                                public final int compare(Integer num11, Integer num12) {
                                    Integer num13 = num11;
                                    Integer num14 = num12;
                                    AbstractC6405j.m14275c(num14);
                                    int iIntValue5 = num14.intValue();
                                    float[] fArr11 = fArr10;
                                    float f13 = fArr11[iIntValue5];
                                    AbstractC6405j.m14275c(num13);
                                    return Float.compare(f13, fArr11[num13.intValue()]);
                                }
                            });
                            arrayList2 = new ArrayList();
                            int i25 = 0;
                            for (i21 = 0; i21 < length2; i21++) {
                                fArr5 = fArr4[0];
                                num9 = numArr[i21];
                                AbstractC6405j.m14275c(num9);
                                if (fArr5[num9.intValue()] <= tinyVitMiniLmClassifier2.f17248d && ((num10 = numArr[i21]) == null || num10.intValue() != 6)) {
                                    if (i25 < 3) {
                                        Integer num11 = numArr[i21];
                                        AbstractC6405j.m14275c(num11);
                                        String str2 = strArr[num11.intValue()];
                                        float[] fArr11 = fArr4[0];
                                        Integer num12 = numArr[i21];
                                        AbstractC6405j.m14275c(num12);
                                        arrayList2.add(new Pair(str2, new Float(fArr11[num12.intValue()])));
                                        i25++;
                                    }
                                }
                            }
                            loggerBase.mo6511c("total time taken: " + (System.currentTimeMillis() - j13), new Object[0]);
                            if (arrayList2.isEmpty()) {
                                obj5 = c7339v;
                            } else {
                                rectM8085b = new FindSemanticTextRect(miniLmTextEncoder).m8085b(ocrData);
                                if (rectM8085b != null) {
                                    rect = rectM8085b;
                                } else {
                                    if (ocrData != null) {
                                        OcrDataUtils.f13439a.getClass();
                                        List listM6707a = OcrDataUtils.m6707a(ocrData);
                                        arrayList4 = new ArrayList(AbstractC7333p.m15774d(listM6707a, 10));
                                        it = listM6707a.iterator();
                                        while (it.hasNext()) {
                                            arrayList4.add(((OcrData.BlockInfo) it.next()).getRect());
                                        }
                                        it2 = arrayList4.iterator();
                                        if (it2.hasNext()) {
                                            num = new Integer(((Rect) it2.next()).left);
                                            while (it2.hasNext()) {
                                                num2 = new Integer(((Rect) it2.next()).left);
                                                if (num.compareTo(num2) > 0) {
                                                    num = num2;
                                                }
                                            }
                                        } else {
                                            num = null;
                                        }
                                        if (num != null) {
                                            iIntValue = num.intValue();
                                        } else {
                                            iIntValue = 0;
                                        }
                                        it3 = arrayList4.iterator();
                                        if (it3.hasNext()) {
                                            num3 = new Integer(((Rect) it3.next()).top);
                                            while (it3.hasNext()) {
                                                num4 = new Integer(((Rect) it3.next()).top);
                                                if (num3.compareTo(num4) > 0) {
                                                    num3 = num4;
                                                }
                                            }
                                        } else {
                                            num3 = null;
                                        }
                                        if (num3 != null) {
                                            iIntValue2 = num3.intValue();
                                        } else {
                                            iIntValue2 = 0;
                                        }
                                        it4 = arrayList4.iterator();
                                        if (it4.hasNext()) {
                                            num5 = new Integer(((Rect) it4.next()).right);
                                            while (it4.hasNext()) {
                                                num6 = new Integer(((Rect) it4.next()).right);
                                                if (num5.compareTo(num6) < 0) {
                                                    num5 = num6;
                                                }
                                            }
                                        } else {
                                            num5 = null;
                                        }
                                        if (num5 != null) {
                                            iIntValue3 = num5.intValue();
                                        } else {
                                            iIntValue3 = 0;
                                        }
                                        it5 = arrayList4.iterator();
                                        if (it5.hasNext()) {
                                            num7 = new Integer(((Rect) it5.next()).bottom);
                                            while (it5.hasNext()) {
                                                num8 = new Integer(((Rect) it5.next()).bottom);
                                                if (num7.compareTo(num8) < 0) {
                                                    num7 = num8;
                                                }
                                            }
                                        } else {
                                            num7 = null;
                                        }
                                        if (num7 != null) {
                                            iIntValue4 = num7.intValue();
                                        } else {
                                            iIntValue4 = 0;
                                        }
                                        rect2 = new Rect(iIntValue, iIntValue2, iIntValue3, iIntValue4);
                                    } else {
                                        rect2 = null;
                                    }
                                    if (rect2 == null) {
                                        if (ocrData != null) {
                                            rectM8085b = ocrData.getValidRect();
                                        } else {
                                            rectM8085b = null;
                                        }
                                        if (rectM8085b == null) {
                                            rectM8085b = new Rect();
                                        }
                                        rect = rectM8085b;
                                    } else {
                                        rect = rect2;
                                    }
                                }
                                arrayList3 = new ArrayList();
                                for (Pair pair3 : arrayList2) {
                                    Object obj8 = pair3.f28131a;
                                    obj6 = pair3.f28132b;
                                    loggerBase.mo6511c("category: " + obj8 + ", confidence " + obj6, new Object[0]);
                                    Classification.Companion companion = Classification.INSTANCE;
                                    String str3 = (String) pair3.f28131a;
                                    companion.getClass();
                                    classificationM7876a = Classification.Companion.m7876a(str3);
                                    if (classificationM7876a != null) {
                                        multimodalEntity = new MultimodalEntity(rect, ((Number) obj6).floatValue(), classificationM7876a, false, null, null, 440);
                                    } else {
                                        multimodalEntity = null;
                                    }
                                    if (multimodalEntity != null) {
                                        arrayList3.add(multimodalEntity);
                                    }
                                }
                                obj5 = arrayList3;
                            }
                            obj3 = null;
                            obj4 = obj5;
                        }
                        mutex.mo14315d(obj3);
                        return obj4;
                    } catch (Throwable th2) {
                        th = th2;
                        obj2 = null;
                        mutex.mo14315d(obj2);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    obj2 = null;
                    mutex.mo14315d(obj2);
                    throw th;
                }
            }
            i11 = this.f17254X;
            Bitmap bitmap2 = this.f17251M;
            list = (List) this.f17250L;
            screenAiContext = (ScreenAiContext) this.f17249H;
            context = (Context) this.f17263s;
            tinyVitMiniLmClassifier = this.f17258f;
            Mutex mutex2 = this.f17257e;
            AbstractC11267qe.m20542b(obj);
            mutex = mutex2;
            bitmap = bitmap2;
            if (TinyVitMiniLmClassifier.m8139c(tinyVitMiniLmClassifier, context)) {
                tinyVitMiniLmClassifier.f17246b.mo6511c("TinyVitMiniLmClassifier classify started", new Object[0]);
                long jCurrentTimeMillis = System.currentTimeMillis();
                String[] strArr2 = {"boarding_pass", "coupon", "event", "food", "place", "media", "none", "recipe", "reservation", "shopping", "transport"};
                OcrData ocrDataM8138b = TinyVitMiniLmClassifier.m8138b(tinyVitMiniLmClassifier, screenAiContext.f16480c);
                if (ocrDataM8138b == null) {
                    try {
                        ocrDataM8138b = TinyVitMiniLmClassifier.m8138b(tinyVitMiniLmClassifier, list2);
                    } catch (Throwable th4) {
                        th = th4;
                        obj2 = null;
                        mutex = mutex;
                        mutex.mo14315d(obj2);
                        throw th;
                    }
                }
                if (ocrDataM8138b != null) {
                    OcrDataUtils.f13439a.getClass();
                    strM6708b = OcrDataUtils.m6708b(ocrDataM8138b);
                    if (strM6708b == null) {
                        strM6708b = "";
                    }
                } else {
                    strM6708b = "";
                }
                MiniLmTextEncoder miniLmTextEncoder2 = new MiniLmTextEncoder(context);
                C6237f c6237f = AbstractC0899k0.f3948a;
                OcrData ocrData2 = ocrDataM8138b;
                TinyVitMiniLmClassifier tinyVitMiniLmClassifier3 = tinyVitMiniLmClassifier;
                TinyVitMiniLmClassifier$classify$1$1$1 tinyVitMiniLmClassifier$classify$1$1$1 = new TinyVitMiniLmClassifier$classify$1$1$1(tinyVitMiniLmClassifier3, miniLmTextEncoder2, strM6708b, bitmap, null);
                this.f17257e = mutex;
                this.f17258f = tinyVitMiniLmClassifier3;
                this.f17263s = list2;
                this.f17249H = ocrData2;
                this.f17250L = strArr2;
                this.f17251M = null;
                this.f17252Q = miniLmTextEncoder2;
                this.f17254X = i11;
                this.f17255Y = jCurrentTimeMillis;
                this.f17256Z = 2;
                objM2355M = AbstractC0878d0.m2355M(c6237f, tinyVitMiniLmClassifier$classify$1$1$1, this);
                if (objM2355M != enumC9174a) {
                    j11 = jCurrentTimeMillis;
                    ocrData = ocrData2;
                    miniLmTextEncoder = miniLmTextEncoder2;
                    mutex = mutex;
                    tinyVitMiniLmClassifier2 = tinyVitMiniLmClassifier3;
                    list3 = list2;
                    strArr = strArr2;
                    Pair pair4 = (Pair) objM2355M;
                    fArr = (float[][][]) pair4.f28131a;
                    pair = (Pair) pair4.f28132b;
                    if (fArr == null) {
                        tinyVitMiniLmClassifier2.f17246b.mo6509a("textFeature is null", new Object[0]);
                        obj3 = null;
                        mutex = mutex;
                        obj4 = c7339v;
                    } else {
                        arrayList = new ArrayList();
                        while (r9.hasNext()) {
                            if (obj7 instanceof TextEntity) {
                                arrayList.add(obj7);
                            }
                        }
                        textEntity = (TextEntity) AbstractC7332o.m15722J(arrayList);
                        if (textEntity != null) {
                            list5 = textEntity.f16757d;
                            list4 = list5;
                            if (list5 == null) {
                                list4 = c7339v;
                            }
                        } else {
                            list4 = c7339v;
                        }
                        solutionConfig = tinyVitMiniLmClassifier2.f17245a;
                        loggerBase = tinyVitMiniLmClassifier2.f17246b;
                        if (solutionConfig != null) {
                            linkedHashMapM8141a = null;
                            break;
                        }
                        linkedHashMapM8141a = null;
                        break;
                        clipImageEncoder = TinyVitMiniLmClassifier.f17242g;
                        if (clipImageEncoder != null) {
                            i12 = clipImageEncoder.f17025e;
                        } else {
                            i12 = 0;
                        }
                        if (clipImageEncoder != null) {
                            i13 = clipImageEncoder.f17026f;
                        } else {
                            i13 = 256;
                        }
                        fArr2 = new float[i12][];
                        while (i14 < i12) {
                            fArr2[i14] = new float[i13];
                        }
                        fArr3 = new float[][][]{fArr2};
                        i15 = 0;
                        i16 = 0;
                        while (i15 < i12) {
                            long j14 = j11;
                            while (i22 < i13) {
                                float[] fArr12 = fArr3[0][i15];
                                if (pair != null) {
                                    fArr6 = (float[]) pair.f28131a;
                                } else {
                                    fArr6 = null;
                                }
                                AbstractC6405j.m14275c(fArr6);
                                fArr12[i22] = fArr6[i16];
                                i16++;
                            }
                            i15++;
                            j11 = j14;
                        }
                        long j15 = j11;
                        fArr4 = new float[][]{new float[strArr.length]};
                        objArr = new Object[]{fArr3, fArr};
                        map = new HashMap();
                        map.put(new Integer(0), fArr4);
                        interpreter = TinyVitMiniLmClassifier.f17241f;
                        if (interpreter != null) {
                            interpreter.m17012h(objArr, map);
                        }
                        length = strArr.length;
                        i17 = 0;
                        i18 = 0;
                        while (i17 < length) {
                            str = strArr[i17];
                            int i26 = i18 + 1;
                            if (linkedHashMapM8141a != null) {
                                fFloatValue = 0.0f;
                            } else {
                                fFloatValue = 0.0f;
                            }
                            if (fFloatValue > 0.0f) {
                                float[] fArr13 = fArr4[0];
                                f11 = fArr13[i18] + fFloatValue;
                                if (f11 > 1.0f) {
                                    f11 = 1.0f;
                                }
                                fArr13[i18] = f11;
                                loggerBase.mo6511c("Updated " + str + " add nShot score " + fFloatValue, new Object[0]);
                            }
                            i17++;
                            i18 = i26;
                        }
                        final float[] fArr14 = fArr4[0];
                        length2 = fArr14.length;
                        numArr = new Integer[length2];
                        length3 = fArr14.length;
                        while (i19 < length3) {
                            numArr[i19] = Integer.valueOf(i19);
                        }
                        Arrays.sort(numArr, new Comparator<Integer>() { // from class: com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.TinyVitMiniLmClassifier$sortIndicesDesc$1
                            @Override // java.util.Comparator
                            public final int compare(Integer num13, Integer num14) {
                                Integer num15 = num13;
                                Integer num16 = num14;
                                AbstractC6405j.m14275c(num16);
                                int iIntValue5 = num16.intValue();
                                float[] fArr15 = fArr14;
                                float f13 = fArr15[iIntValue5];
                                AbstractC6405j.m14275c(num15);
                                return Float.compare(f13, fArr15[num15.intValue()]);
                            }
                        });
                        arrayList2 = new ArrayList();
                        int i27 = 0;
                        while (i21 < length2) {
                            fArr5 = fArr4[0];
                            num9 = numArr[i21];
                            AbstractC6405j.m14275c(num9);
                            if (fArr5[num9.intValue()] <= tinyVitMiniLmClassifier2.f17248d) {
                            }
                        }
                        loggerBase.mo6511c("total time taken: " + (System.currentTimeMillis() - j15), new Object[0]);
                        if (arrayList2.isEmpty()) {
                            obj5 = c7339v;
                        } else {
                            rectM8085b = new FindSemanticTextRect(miniLmTextEncoder).m8085b(ocrData);
                            if (rectM8085b != null) {
                                rect = rectM8085b;
                            } else {
                                if (ocrData != null) {
                                    OcrDataUtils.f13439a.getClass();
                                    List listM6707a2 = OcrDataUtils.m6707a(ocrData);
                                    arrayList4 = new ArrayList(AbstractC7333p.m15774d(listM6707a2, 10));
                                    it = listM6707a2.iterator();
                                    while (it.hasNext()) {
                                        arrayList4.add(((OcrData.BlockInfo) it.next()).getRect());
                                    }
                                    it2 = arrayList4.iterator();
                                    if (it2.hasNext()) {
                                        num = null;
                                    } else {
                                        num = new Integer(((Rect) it2.next()).left);
                                        while (it2.hasNext()) {
                                            num2 = new Integer(((Rect) it2.next()).left);
                                            if (num.compareTo(num2) > 0) {
                                                num = num2;
                                            }
                                        }
                                    }
                                    if (num != null) {
                                        iIntValue = num.intValue();
                                    } else {
                                        iIntValue = 0;
                                    }
                                    it3 = arrayList4.iterator();
                                    if (it3.hasNext()) {
                                        num3 = null;
                                    } else {
                                        num3 = new Integer(((Rect) it3.next()).top);
                                        while (it3.hasNext()) {
                                            num4 = new Integer(((Rect) it3.next()).top);
                                            if (num3.compareTo(num4) > 0) {
                                                num3 = num4;
                                            }
                                        }
                                    }
                                    if (num3 != null) {
                                        iIntValue2 = num3.intValue();
                                    } else {
                                        iIntValue2 = 0;
                                    }
                                    it4 = arrayList4.iterator();
                                    if (it4.hasNext()) {
                                        num5 = null;
                                    } else {
                                        num5 = new Integer(((Rect) it4.next()).right);
                                        while (it4.hasNext()) {
                                            num6 = new Integer(((Rect) it4.next()).right);
                                            if (num5.compareTo(num6) < 0) {
                                                num5 = num6;
                                            }
                                        }
                                    }
                                    if (num5 != null) {
                                        iIntValue3 = num5.intValue();
                                    } else {
                                        iIntValue3 = 0;
                                    }
                                    it5 = arrayList4.iterator();
                                    if (it5.hasNext()) {
                                        num7 = null;
                                    } else {
                                        num7 = new Integer(((Rect) it5.next()).bottom);
                                        while (it5.hasNext()) {
                                            num8 = new Integer(((Rect) it5.next()).bottom);
                                            if (num7.compareTo(num8) < 0) {
                                                num7 = num8;
                                            }
                                        }
                                    }
                                    if (num7 != null) {
                                        iIntValue4 = num7.intValue();
                                    } else {
                                        iIntValue4 = 0;
                                    }
                                    rect2 = new Rect(iIntValue, iIntValue2, iIntValue3, iIntValue4);
                                } else {
                                    rect2 = null;
                                }
                                if (rect2 == null) {
                                    if (ocrData != null) {
                                        rectM8085b = ocrData.getValidRect();
                                    } else {
                                        rectM8085b = null;
                                    }
                                    if (rectM8085b == null) {
                                        rectM8085b = new Rect();
                                    }
                                    rect = rectM8085b;
                                } else {
                                    rect = rect2;
                                }
                            }
                            arrayList3 = new ArrayList();
                            while (r9.hasNext()) {
                                Object obj9 = pair3.f28131a;
                                obj6 = pair3.f28132b;
                                loggerBase.mo6511c("category: " + obj9 + ", confidence " + obj6, new Object[0]);
                                Classification.Companion companion2 = Classification.INSTANCE;
                                String str4 = (String) pair3.f28131a;
                                companion2.getClass();
                                classificationM7876a = Classification.Companion.m7876a(str4);
                                if (classificationM7876a != null) {
                                    multimodalEntity = new MultimodalEntity(rect, ((Number) obj6).floatValue(), classificationM7876a, false, null, null, 440);
                                } else {
                                    multimodalEntity = null;
                                }
                                if (multimodalEntity != null) {
                                    arrayList3.add(multimodalEntity);
                                }
                            }
                            obj5 = arrayList3;
                        }
                        obj3 = null;
                        obj4 = obj5;
                    }
                }
                return enumC9174a;
            }
            obj3 = null;
            obj4 = c7339v;
            mutex.mo14315d(obj3);
            return obj4;
        } catch (Throwable th5) {
            th = th5;
            mutex = mutex;
            obj2 = null;
            mutex.mo14315d(obj2);
            throw th;
        }
        list2 = list;
    }
}
