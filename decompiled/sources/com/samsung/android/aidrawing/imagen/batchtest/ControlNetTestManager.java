package com.samsung.android.aidrawing.imagen.batchtest;

import android.content.Context;
import android.widget.Toast;
import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.imagen.data.param.gemini.GeminiPrompt;
import com.samsung.android.aidrawing.imagen.delegate.ControlNetDelegate;
import com.samsung.android.aidrawing.imagen.delegate.GeminiDelegate;
import com.samsung.android.aidrawing.imagen.prompt.PromptGenerator;
import com.samsung.android.app.smartcapture.R;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.C6414s;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import mu.AbstractC7333p;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/imagen/batchtest/ControlNetTestManager;", "", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ControlNetTestManager {

    /* JADX INFO: renamed from: a */
    public final Context f9047a;

    /* JADX INFO: renamed from: b */
    public final ControlNetDelegate f9048b;

    /* JADX INFO: renamed from: c */
    public final GeminiDelegate f9049c;

    /* JADX INFO: renamed from: d */
    public final String[] f9050d;

    /* JADX INFO: renamed from: e */
    public final List f9051e;

    /* JADX INFO: renamed from: f */
    public final String[] f9052f;

    /* JADX INFO: renamed from: g */
    public final LoggerBase f9053g;

    public ControlNetTestManager(DrawingActivity context, ControlNetDelegate controlNetDelegate, GeminiDelegate geminiDelegate) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(controlNetDelegate, "controlNetDelegate");
        AbstractC6405j.m14278f(geminiDelegate, "geminiDelegate");
        this.f9047a = context;
        this.f9048b = controlNetDelegate;
        this.f9049c = geminiDelegate;
        AbstractC6405j.m14277e(context.getResources().getStringArray(R.array.image_style_array), "getStringArray(...)");
        String[] stringArray = context.getResources().getStringArray(R.array.default_style_array);
        AbstractC6405j.m14277e(stringArray, "getStringArray(...)");
        this.f9050d = stringArray;
        this.f9051e = AbstractC7333p.m15780j(Float.valueOf(0.0f), Float.valueOf(0.2f), Float.valueOf(0.4f), Float.valueOf(0.6f), Float.valueOf(0.8f), Float.valueOf(0.95f), Float.valueOf(1.0f));
        String[] stringArray2 = context.getResources().getStringArray(R.array.default_style_control_scale_array);
        AbstractC6405j.m14277e(stringArray2, "getStringArray(...)");
        this.f9052f = stringArray2;
        Logger.f8663a.getClass();
        this.f9053g = Logger.Companion.m4849a("ControlNetTestManager");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [kotlin.coroutines.CoroutineContext, kotlinx.coroutines.CoroutineStart] */
    /* JADX WARN: Type inference failed for: r13v5, types: [java.lang.String, java.lang.Throwable, java.util.concurrent.CopyOnWriteArrayList, kotlin.coroutines.CoroutineContext, kotlin.jvm.internal.s, kotlinx.coroutines.CoroutineStart] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX INFO: renamed from: a */
    public final Object m4940a(int i11, String str, String str2, String str3, AbstractC9529c abstractC9529c) {
        ControlNetTestManager$doScribbleAutoTest$1 controlNetTestManager$doScribbleAutoTest$1;
        CopyOnWriteArrayList copyOnWriteArrayList;
        Unit unit;
        ?? r13;
        EnumC9174a enumC9174a;
        CopyOnWriteArrayList copyOnWriteArrayList2;
        CopyOnWriteArrayList copyOnWriteArrayList3;
        C6414s c6414s;
        int i12;
        String str4;
        ControlNetTestManager controlNetTestManager = this;
        if (abstractC9529c instanceof ControlNetTestManager$doScribbleAutoTest$1) {
            controlNetTestManager$doScribbleAutoTest$1 = (ControlNetTestManager$doScribbleAutoTest$1) abstractC9529c;
            int i13 = controlNetTestManager$doScribbleAutoTest$1.f9059Y;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                controlNetTestManager$doScribbleAutoTest$1.f9059Y = i13 - Integer.MIN_VALUE;
            } else {
                controlNetTestManager$doScribbleAutoTest$1 = new ControlNetTestManager$doScribbleAutoTest$1(controlNetTestManager, abstractC9529c);
            }
        } else {
            controlNetTestManager$doScribbleAutoTest$1 = new ControlNetTestManager$doScribbleAutoTest$1(controlNetTestManager, abstractC9529c);
        }
        ControlNetTestManager$doScribbleAutoTest$1 controlNetTestManager$doScribbleAutoTest$2 = controlNetTestManager$doScribbleAutoTest$1;
        Object obj = controlNetTestManager$doScribbleAutoTest$2.f9057Q;
        EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
        int i14 = controlNetTestManager$doScribbleAutoTest$2.f9059Y;
        Unit unit2 = Unit.f28134a;
        char c11 = 2;
        int i15 = 0;
        if (i14 == 0) {
            AbstractC11267qe.m20542b(obj);
            copyOnWriteArrayList = new CopyOnWriteArrayList();
            CopyOnWriteArrayList copyOnWriteArrayList4 = new CopyOnWriteArrayList();
            CopyOnWriteArrayList copyOnWriteArrayList5 = new CopyOnWriteArrayList();
            CopyOnWriteArrayList copyOnWriteArrayList6 = new CopyOnWriteArrayList();
            C6414s c6414s2 = new C6414s();
            String[] strArr = controlNetTestManager.f9050d;
            int length = strArr.length;
            ?? r17 = 0;
            int i16 = 0;
            int i17 = 0;
            while (i17 < length) {
                String str5 = strArr[i17];
                C6237f c6237f = AbstractC0899k0.f3948a;
                CopyOnWriteArrayList copyOnWriteArrayList7 = copyOnWriteArrayList6;
                EnumC9174a enumC9174a3 = enumC9174a2;
                ?? r14 = r17;
                copyOnWriteArrayList7.add(AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(ExecutorC6236e.f27668c), r14, r14, new ControlNetTestManager$doScribbleAutoTest$2$job$1(controlNetTestManager, i16, str5, str2, c6414s2, copyOnWriteArrayList4, copyOnWriteArrayList, copyOnWriteArrayList5, i11, str, null), 3));
                i17++;
                controlNetTestManager = this;
                copyOnWriteArrayList6 = copyOnWriteArrayList7;
                length = length;
                i16++;
                unit2 = unit2;
                strArr = strArr;
                c11 = 2;
                r17 = r14;
                enumC9174a2 = enumC9174a3;
            }
            EnumC9174a enumC9174a4 = enumC9174a2;
            unit = unit2;
            r13 = r17;
            controlNetTestManager$doScribbleAutoTest$2.f9061f = str3;
            controlNetTestManager$doScribbleAutoTest$2.f9062s = copyOnWriteArrayList;
            controlNetTestManager$doScribbleAutoTest$2.f9054H = copyOnWriteArrayList4;
            controlNetTestManager$doScribbleAutoTest$2.f9055L = copyOnWriteArrayList5;
            controlNetTestManager$doScribbleAutoTest$2.f9056M = c6414s2;
            controlNetTestManager$doScribbleAutoTest$2.f9060e = i11;
            controlNetTestManager$doScribbleAutoTest$2.f9059Y = 1;
            enumC9174a = enumC9174a4;
            if (AbstractC0878d0.m2343A(copyOnWriteArrayList6, controlNetTestManager$doScribbleAutoTest$2) != enumC9174a) {
                copyOnWriteArrayList2 = copyOnWriteArrayList4;
                copyOnWriteArrayList3 = copyOnWriteArrayList5;
                c6414s = c6414s2;
                i12 = i11;
                str4 = str3;
            }
        }
        if (i14 != 1) {
            if (i14 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            return unit2;
        }
        i12 = controlNetTestManager$doScribbleAutoTest$2.f9060e;
        c6414s = controlNetTestManager$doScribbleAutoTest$2.f9056M;
        copyOnWriteArrayList3 = controlNetTestManager$doScribbleAutoTest$2.f9055L;
        CopyOnWriteArrayList copyOnWriteArrayList8 = controlNetTestManager$doScribbleAutoTest$2.f9054H;
        CopyOnWriteArrayList copyOnWriteArrayList9 = controlNetTestManager$doScribbleAutoTest$2.f9062s;
        String str6 = controlNetTestManager$doScribbleAutoTest$2.f9061f;
        AbstractC11267qe.m20542b(obj);
        copyOnWriteArrayList2 = copyOnWriteArrayList8;
        copyOnWriteArrayList = copyOnWriteArrayList9;
        enumC9174a = enumC9174a2;
        unit = unit2;
        r13 = 0;
        str4 = str6;
        long j11 = c6414s.f28154a;
        controlNetTestManager$doScribbleAutoTest$2.f9061f = r13;
        controlNetTestManager$doScribbleAutoTest$2.f9062s = r13;
        controlNetTestManager$doScribbleAutoTest$2.f9054H = r13;
        controlNetTestManager$doScribbleAutoTest$2.f9055L = r13;
        controlNetTestManager$doScribbleAutoTest$2.f9056M = r13;
        controlNetTestManager$doScribbleAutoTest$2.f9060e = i12;
        controlNetTestManager$doScribbleAutoTest$2.f9059Y = 2;
        CopyOnWriteArrayList copyOnWriteArrayList10 = new CopyOnWriteArrayList();
        Iterator it = copyOnWriteArrayList3.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            int i18 = i15 + 1;
            if (i15 < 0) {
                AbstractC7333p.m15785o();
                throw r13;
            }
            C6237f c6237f2 = AbstractC0899k0.f3948a;
            long j12 = j11;
            CopyOnWriteArrayList copyOnWriteArrayList11 = copyOnWriteArrayList;
            copyOnWriteArrayList10.add(AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(ExecutorC6236e.f27668c), r13, r13, new ControlNetTestManager$setAwaitForAllRequest$2$job$1((Deferred) next, j12, this, str4, copyOnWriteArrayList11, i15, copyOnWriteArrayList2, null), 3));
            it = it;
            j11 = j12;
            copyOnWriteArrayList = copyOnWriteArrayList11;
            i15 = i18;
        }
        Object objM2343A = AbstractC0878d0.m2343A(copyOnWriteArrayList10, controlNetTestManager$doScribbleAutoTest$2);
        if (objM2343A != EnumC9174a.COROUTINE_SUSPENDED) {
            objM2343A = unit;
        }
        return objM2343A == enumC9174a ? enumC9174a : unit;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: b */
    public final Object m4941b(CoroutineScope coroutineScope, String str, String str2, String str3, AbstractC9529c abstractC9529c) throws Throwable {
        ControlNetTestManager$doSketchToImageScribbleAutoTest$1 controlNetTestManager$doSketchToImageScribbleAutoTest$1;
        String str4;
        String str5;
        if (abstractC9529c instanceof ControlNetTestManager$doSketchToImageScribbleAutoTest$1) {
            controlNetTestManager$doSketchToImageScribbleAutoTest$1 = (ControlNetTestManager$doSketchToImageScribbleAutoTest$1) abstractC9529c;
            int i11 = controlNetTestManager$doSketchToImageScribbleAutoTest$1.f9083M;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                controlNetTestManager$doSketchToImageScribbleAutoTest$1.f9083M = i11 - Integer.MIN_VALUE;
            } else {
                controlNetTestManager$doSketchToImageScribbleAutoTest$1 = new ControlNetTestManager$doSketchToImageScribbleAutoTest$1(this, abstractC9529c);
            }
        } else {
            controlNetTestManager$doSketchToImageScribbleAutoTest$1 = new ControlNetTestManager$doSketchToImageScribbleAutoTest$1(this, abstractC9529c);
        }
        ControlNetTestManager$doSketchToImageScribbleAutoTest$1 controlNetTestManager$doSketchToImageScribbleAutoTest$2 = controlNetTestManager$doSketchToImageScribbleAutoTest$1;
        Object objM4955a = controlNetTestManager$doSketchToImageScribbleAutoTest$2.f9081H;
        Object obj = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = controlNetTestManager$doSketchToImageScribbleAutoTest$2.f9083M;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM4955a);
            PromptGenerator.f9301b.getClass();
            PromptGenerator.Companion.m4972a(this.f9047a);
            GeminiPrompt geminiPromptM4968a = PromptGenerator.m4968a();
            controlNetTestManager$doSketchToImageScribbleAutoTest$2.f9084e = str2;
            controlNetTestManager$doSketchToImageScribbleAutoTest$2.f9085f = str3;
            controlNetTestManager$doSketchToImageScribbleAutoTest$2.f9083M = 1;
            objM4955a = this.f9049c.m4955a(coroutineScope, str, geminiPromptM4968a, controlNetTestManager$doSketchToImageScribbleAutoTest$2);
            if (objM4955a != obj) {
            }
            return obj;
        }
        if (i12 == 1) {
            str3 = controlNetTestManager$doSketchToImageScribbleAutoTest$2.f9085f;
            str2 = controlNetTestManager$doSketchToImageScribbleAutoTest$2.f9084e;
            AbstractC11267qe.m20542b(objM4955a);
        } else {
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str4 = controlNetTestManager$doSketchToImageScribbleAutoTest$2.f9086s;
            str5 = controlNetTestManager$doSketchToImageScribbleAutoTest$2.f9085f;
            AbstractC11267qe.m20542b(objM4955a);
        }
        this.f9048b.m4953b(str5, str5 + "_" + str4);
        return Unit.f28134a;
        String str6 = str2;
        String str7 = (String) objM4955a;
        LoggerBase loggerBase = this.f9053g;
        if (str7 != null) {
            loggerBase.m4850a("Success : ".concat(str7), new Object[0]);
            controlNetTestManager$doSketchToImageScribbleAutoTest$2.f9084e = null;
            controlNetTestManager$doSketchToImageScribbleAutoTest$2.f9085f = str3;
            controlNetTestManager$doSketchToImageScribbleAutoTest$2.f9086s = str7;
            controlNetTestManager$doSketchToImageScribbleAutoTest$2.f9083M = 2;
            if (m4940a(4, str6, str7, str3, controlNetTestManager$doSketchToImageScribbleAutoTest$2) != obj) {
                str4 = str7;
                str5 = str3;
                this.f9048b.m4953b(str5, str5 + "_" + str4);
            }
            return obj;
        }
        loggerBase.m4852c("Test Failed", new Object[0]);
        return Unit.f28134a;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: c */
    public final Object m4942c(CoroutineScope coroutineScope, String str, String str2, AbstractC9529c abstractC9529c) throws Throwable {
        ControlNetTestManager$doSketchToImageStyleTest$1 controlNetTestManager$doSketchToImageStyleTest$1;
        if (abstractC9529c instanceof ControlNetTestManager$doSketchToImageStyleTest$1) {
            controlNetTestManager$doSketchToImageStyleTest$1 = (ControlNetTestManager$doSketchToImageStyleTest$1) abstractC9529c;
            int i11 = controlNetTestManager$doSketchToImageStyleTest$1.f9087H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                controlNetTestManager$doSketchToImageStyleTest$1.f9087H = i11 - Integer.MIN_VALUE;
            } else {
                controlNetTestManager$doSketchToImageStyleTest$1 = new ControlNetTestManager$doSketchToImageStyleTest$1(this, abstractC9529c);
            }
        } else {
            controlNetTestManager$doSketchToImageStyleTest$1 = new ControlNetTestManager$doSketchToImageStyleTest$1(this, abstractC9529c);
        }
        ControlNetTestManager$doSketchToImageStyleTest$1 controlNetTestManager$doSketchToImageStyleTest$2 = controlNetTestManager$doSketchToImageStyleTest$1;
        Object objM4955a = controlNetTestManager$doSketchToImageStyleTest$2.f9089f;
        Object obj = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = controlNetTestManager$doSketchToImageStyleTest$2.f9087H;
        Unit unit = Unit.f28134a;
        Context context = this.f9047a;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM4955a);
            PromptGenerator.f9301b.getClass();
            PromptGenerator.Companion.m4972a(context);
            GeminiPrompt geminiPromptM4968a = PromptGenerator.m4968a();
            controlNetTestManager$doSketchToImageStyleTest$2.f9088e = str2;
            controlNetTestManager$doSketchToImageStyleTest$2.f9087H = 1;
            objM4955a = this.f9049c.m4955a(coroutineScope, str, geminiPromptM4968a, controlNetTestManager$doSketchToImageStyleTest$2);
            if (objM4955a != obj) {
            }
        }
        if (i12 != 1) {
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(objM4955a);
            return unit;
        }
        str2 = controlNetTestManager$doSketchToImageStyleTest$2.f9088e;
        AbstractC11267qe.m20542b(objM4955a);
        String str3 = (String) objM4955a;
        if (str3 == null) {
            Toast.makeText(context, "Test Failed", 0).show();
            return unit;
        }
        Toast.makeText(context, "Success : ".concat(str3), 0).show();
        controlNetTestManager$doSketchToImageStyleTest$2.f9088e = null;
        controlNetTestManager$doSketchToImageStyleTest$2.f9087H = 2;
        return m4944e(4, this.f9050d.length + (-1), str2, str3, controlNetTestManager$doSketchToImageStyleTest$2) == obj ? obj : unit;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: d */
    public final Object m4943d(CoroutineScope coroutineScope, String str, String str2, int i11, AbstractC9529c abstractC9529c) throws Throwable {
        ControlNetTestManager$doSketchToImageWeightTest$1 controlNetTestManager$doSketchToImageWeightTest$1;
        if (abstractC9529c instanceof ControlNetTestManager$doSketchToImageWeightTest$1) {
            controlNetTestManager$doSketchToImageWeightTest$1 = (ControlNetTestManager$doSketchToImageWeightTest$1) abstractC9529c;
            int i12 = controlNetTestManager$doSketchToImageWeightTest$1.f9092L;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                controlNetTestManager$doSketchToImageWeightTest$1.f9092L = i12 - Integer.MIN_VALUE;
            } else {
                controlNetTestManager$doSketchToImageWeightTest$1 = new ControlNetTestManager$doSketchToImageWeightTest$1(this, abstractC9529c);
            }
        } else {
            controlNetTestManager$doSketchToImageWeightTest$1 = new ControlNetTestManager$doSketchToImageWeightTest$1(this, abstractC9529c);
        }
        ControlNetTestManager$doSketchToImageWeightTest$1 controlNetTestManager$doSketchToImageWeightTest$2 = controlNetTestManager$doSketchToImageWeightTest$1;
        Object objM4955a = controlNetTestManager$doSketchToImageWeightTest$2.f9095s;
        Object obj = EnumC9174a.COROUTINE_SUSPENDED;
        int i13 = controlNetTestManager$doSketchToImageWeightTest$2.f9092L;
        Unit unit = Unit.f28134a;
        Context context = this.f9047a;
        if (i13 == 0) {
            AbstractC11267qe.m20542b(objM4955a);
            PromptGenerator.f9301b.getClass();
            PromptGenerator.Companion.m4972a(context);
            GeminiPrompt geminiPromptM4968a = PromptGenerator.m4968a();
            controlNetTestManager$doSketchToImageWeightTest$2.f9093e = str2;
            controlNetTestManager$doSketchToImageWeightTest$2.f9094f = i11;
            controlNetTestManager$doSketchToImageWeightTest$2.f9092L = 1;
            objM4955a = this.f9049c.m4955a(coroutineScope, str, geminiPromptM4968a, controlNetTestManager$doSketchToImageWeightTest$2);
            if (objM4955a != obj) {
            }
        }
        if (i13 != 1) {
            if (i13 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(objM4955a);
            return unit;
        }
        i11 = controlNetTestManager$doSketchToImageWeightTest$2.f9094f;
        str2 = controlNetTestManager$doSketchToImageWeightTest$2.f9093e;
        AbstractC11267qe.m20542b(objM4955a);
        int i14 = i11;
        String str3 = (String) objM4955a;
        if (str3 == null) {
            Toast.makeText(context, "Test Failed", 0).show();
            return unit;
        }
        Toast.makeText(context, "Success : ".concat(str3), 0).show();
        controlNetTestManager$doSketchToImageWeightTest$2.f9093e = null;
        controlNetTestManager$doSketchToImageWeightTest$2.f9094f = i14;
        controlNetTestManager$doSketchToImageWeightTest$2.f9092L = 2;
        return m4945f(4, i14, str2, str3, controlNetTestManager$doSketchToImageWeightTest$2) == obj ? obj : unit;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0070 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0071  */
    /* JADX WARN: Code duplicated, block: B:22:0x0074  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0071 -> B:21:0x0072). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: e */
    public final java.lang.Object m4944e(int r13, int r14, java.lang.String r15, java.lang.String r16, su.AbstractC9529c r17) {
        /*
            r12 = this;
            r0 = r17
            boolean r1 = r0 instanceof com.samsung.android.aidrawing.imagen.batchtest.ControlNetTestManager$doStyleTest$1
            if (r1 == 0) goto L15
            r1 = r0
            com.samsung.android.aidrawing.imagen.batchtest.ControlNetTestManager$doStyleTest$1 r1 = (com.samsung.android.aidrawing.imagen.batchtest.ControlNetTestManager$doStyleTest$1) r1
            int r2 = r1.f9100X
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.f9100X = r2
            goto L1a
        L15:
            com.samsung.android.aidrawing.imagen.batchtest.ControlNetTestManager$doStyleTest$1 r1 = new com.samsung.android.aidrawing.imagen.batchtest.ControlNetTestManager$doStyleTest$1
            r1.<init>(r12, r0)
        L1a:
            java.lang.Object r0 = r1.f9098M
            ru.a r2 = ru.EnumC9174a.COROUTINE_SUSPENDED
            int r3 = r1.f9100X
            r4 = 1
            if (r3 == 0) goto L3e
            if (r3 != r4) goto L36
            int r13 = r1.f9103s
            int r14 = r1.f9102f
            int r15 = r1.f9101e
            java.lang.String r3 = r1.f9097L
            java.lang.String r5 = r1.f9096H
            p522w9.AbstractC11267qe.m20542b(r0)
            r9 = r15
            r8 = r3
            r10 = r5
            goto L72
        L36:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L3e:
            p522w9.AbstractC11267qe.m20542b(r0)
            if (r14 < 0) goto L77
            r0 = 0
            r9 = r13
            r10 = r15
            r8 = r16
            r7 = r0
        L49:
            jy.f r13 = p021ay.AbstractC0899k0.f3948a
            jy.e r13 = p252jy.ExecutorC6236e.f27668c
            hy.c r13 = p021ay.AbstractC0878d0.m2361c(r13)
            com.samsung.android.aidrawing.imagen.batchtest.ControlNetTestManager$doStyleTest$job$1 r5 = new com.samsung.android.aidrawing.imagen.batchtest.ControlNetTestManager$doStyleTest$job$1
            r11 = 0
            r6 = r12
            r5.<init>(r6, r7, r8, r9, r10, r11)
            r15 = 3
            r0 = 0
            ay.p1 r13 = p021ay.AbstractC0878d0.m2345C(r13, r0, r0, r5, r15)
            r1.f9096H = r10
            r1.f9097L = r8
            r1.f9101e = r9
            r1.f9102f = r14
            r1.f9103s = r7
            r1.f9100X = r4
            java.lang.Object r13 = r13.mo2426l(r1)
            if (r13 != r2) goto L71
            return r2
        L71:
            r13 = r7
        L72:
            if (r13 == r14) goto L77
            int r7 = r13 + 1
            goto L49
        L77:
            kotlin.Unit r12 = kotlin.Unit.f28134a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.samsung.android.aidrawing.imagen.batchtest.ControlNetTestManager.m4944e(int, int, java.lang.String, java.lang.String, su.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:17:0x005c  */
    /* JADX WARN: Code duplicated, block: B:19:0x0086 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0084 -> B:20:0x0087). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: f */
    public final java.lang.Object m4945f(int r14, int r15, java.lang.String r16, java.lang.String r17, su.AbstractC9529c r18) {
        /*
            r13 = this;
            r0 = r18
            boolean r1 = r0 instanceof com.samsung.android.aidrawing.imagen.batchtest.ControlNetTestManager$doWeightTest$1
            if (r1 == 0) goto L15
            r1 = r0
            com.samsung.android.aidrawing.imagen.batchtest.ControlNetTestManager$doWeightTest$1 r1 = (com.samsung.android.aidrawing.imagen.batchtest.ControlNetTestManager$doWeightTest$1) r1
            int r2 = r1.f9127Z
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.f9127Z = r2
            goto L1a
        L15:
            com.samsung.android.aidrawing.imagen.batchtest.ControlNetTestManager$doWeightTest$1 r1 = new com.samsung.android.aidrawing.imagen.batchtest.ControlNetTestManager$doWeightTest$1
            r1.<init>(r13, r0)
        L1a:
            java.lang.Object r0 = r1.f9125X
            ru.a r2 = ru.EnumC9174a.COROUTINE_SUSPENDED
            int r3 = r1.f9127Z
            r4 = 1
            if (r3 == 0) goto L44
            if (r3 != r4) goto L3c
            int r14 = r1.f9130s
            int r3 = r1.f9129f
            int r5 = r1.f9128e
            java.lang.String r6 = r1.f9124Q
            java.lang.String r7 = r1.f9123M
            java.lang.String r8 = r1.f9122L
            java.lang.String r9 = r1.f9121H
            p522w9.AbstractC11267qe.m20542b(r0)
            r0 = r3
            r10 = r6
            r11 = r9
            r6 = r5
            r9 = r7
            goto L87
        L3c:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L44:
            p522w9.AbstractC11267qe.m20542b(r0)
            java.lang.String[] r0 = r13.f9050d
            r0 = r0[r15]
            java.lang.String[] r3 = r13.f9052f
            r3 = r3[r15]
            r6 = r14
            r11 = r16
            r8 = r17
            r9 = r0
            r10 = r3
            r14 = r4
            r0 = r15
        L58:
            r3 = 11
            if (r14 >= r3) goto L89
            jy.f r3 = p021ay.AbstractC0899k0.f3948a
            jy.e r3 = p252jy.ExecutorC6236e.f27668c
            hy.c r3 = p021ay.AbstractC0878d0.m2361c(r3)
            com.samsung.android.aidrawing.imagen.batchtest.ControlNetTestManager$doWeightTest$job$1 r5 = new com.samsung.android.aidrawing.imagen.batchtest.ControlNetTestManager$doWeightTest$job$1
            r12 = 0
            r7 = r13
            r5.<init>(r6, r7, r8, r9, r10, r11, r12)
            r7 = 3
            ay.p1 r3 = p021ay.AbstractC0878d0.m2345C(r3, r12, r12, r5, r7)
            r1.f9121H = r11
            r1.f9122L = r8
            r1.f9123M = r9
            r1.f9124Q = r10
            r1.f9128e = r6
            r1.f9129f = r0
            r1.f9130s = r14
            r1.f9127Z = r4
            java.lang.Object r3 = r3.mo2426l(r1)
            if (r3 != r2) goto L87
            return r2
        L87:
            int r14 = r14 + r4
            goto L58
        L89:
            kotlin.Unit r13 = kotlin.Unit.f28134a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.samsung.android.aidrawing.imagen.batchtest.ControlNetTestManager.m4945f(int, int, java.lang.String, java.lang.String, su.c):java.lang.Object");
    }
}
