package com.samsung.android.sdk.scs.p071ai.asr.tasks;

import ai.C0261d;
import android.graphics.RuntimeShader;
import android.view.View;
import androidx.room.C0624a0;
import cg.C1700b;
import com.samsung.android.app.sdk.deepsky.objectcapture.impl.C2143c;
import com.samsung.android.sdk.scs.p071ai.asr_6_0.tasks.SttRecognitionTask;
import com.samsung.android.sesl.visualeffect.lighteffects.guidinglight.GuidingLightRenderEffect;
import com.samsung.android.sesl.visualeffect.lighteffects.processinglight.ProcessingLightControl;
import com.samsung.android.sesl.visualeffect.lighteffects.processinglight.ProcessingLightRenderEffect;
import com.samsung.android.vexfwk.sdk.docscan.C3233d;
import com.samsung.android.vexfwk.sdk.imagetagger.C3247b;
import com.sec.spac.core.data.local.p075db.dao.C3341b0;
import dj.C3998b;
import dj.C3999c;
import dj.C4000d;
import java.util.function.Consumer;
import p013ah.C0257b;

/* JADX INFO: renamed from: com.samsung.android.sdk.scs.ai.asr.tasks.a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2962a implements Consumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18317a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f18318b;

    public /* synthetic */ C2962a(int i11, Object obj) {
        this.f18317a = i11;
        this.f18318b = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) throws Exception {
        int i11 = this.f18317a;
        Object obj2 = this.f18318b;
        switch (i11) {
            case 0:
                ((SttRecognitionTask) obj2).taskCompleted((String) obj);
                break;
            case 1:
                ((SttRecognitionTask) obj2).taskCompleted((String) obj);
                break;
            case 2:
                GuidingLightRenderEffect._init_$lambda$1((GuidingLightRenderEffect) obj2, (RuntimeShader) obj);
                break;
            case 3:
                ProcessingLightControl.buildAnimation$lambda$6((ProcessingLightControl) obj2, (View) obj);
                break;
            case 4:
                ProcessingLightRenderEffect.setLightMap$lambda$7((ProcessingLightRenderEffect) obj2, (RuntimeShader) obj);
                break;
            case 5:
                ((C0624a0) obj2).invoke(obj);
                break;
            case 6:
                ((C1700b) obj2).invoke(obj);
                break;
            case 7:
                ((C1700b) obj2).invoke(obj);
                break;
            case 8:
                ((C3341b0) obj2).invoke(obj);
                break;
            case 9:
                ((C3341b0) obj2).invoke(obj);
                break;
            case 10:
                ((C0261d) obj2).invoke(obj);
                break;
            case 11:
                ((C3341b0) obj2).invoke(obj);
                break;
            case 12:
                ((C0624a0) obj2).invoke(obj);
                break;
            case 13:
                ((C3341b0) obj2).invoke(obj);
                break;
            case 14:
                ((C3233d) obj2).invoke(obj);
                break;
            case 15:
                ((C3341b0) obj2).invoke(obj);
                break;
            case 16:
                ((C3233d) obj2).invoke(obj);
                break;
            case 17:
                ((C2143c) obj2).invoke(obj);
                break;
            case 18:
                ((C3341b0) obj2).invoke(obj);
                break;
            case 19:
                ((C0624a0) obj2).invoke(obj);
                break;
            case 20:
                ((C3998b) obj2).invoke(obj);
                break;
            case 21:
                ((C3999c) obj2).invoke(obj);
                break;
            case 22:
                ((C3999c) obj2).invoke(obj);
                break;
            case 23:
                ((C0257b) obj2).invoke(obj);
                break;
            case 24:
                ((C3998b) obj2).invoke(obj);
                break;
            case 25:
                ((C3341b0) obj2).invoke(obj);
                break;
            case 26:
                ((C0624a0) obj2).invoke(obj);
                break;
            case 27:
                ((C4000d) obj2).invoke(obj);
                break;
            case 28:
                ((C4000d) obj2).invoke(obj);
                break;
            default:
                ((C3247b) obj2).invoke(obj);
                break;
        }
    }
}
