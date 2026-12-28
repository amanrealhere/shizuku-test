package com.samsung.android.aidrawing.scs;

import com.samsung.android.aidrawing.imagen.logger.ServerLogger;
import com.samsung.android.sdk.scs.p071ai.visual.ImageEditorParam;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import p021ay.C0884f0;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.scs.ScsService$sketchToImageForTest$1", m18691f = "ScsService.kt", m18692l = {148}, m18693m = "invokeSuspend", m18694v = 1)
final class ScsService$sketchToImageForTest$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public String f9427H;

    /* JADX INFO: renamed from: L */
    public Iterator f9428L;

    /* JADX INFO: renamed from: M */
    public String f9429M;

    /* JADX INFO: renamed from: Q */
    public ImageEditorParam.BitmapBuilder f9430Q;

    /* JADX INFO: renamed from: V1 */
    public /* synthetic */ Object f9431V1;

    /* JADX INFO: renamed from: X */
    public int f9432X;

    /* JADX INFO: renamed from: Y */
    public int f9433Y;

    /* JADX INFO: renamed from: Z */
    public int f9434Z;

    /* JADX INFO: renamed from: e */
    public ServerLogger f9435e;

    /* JADX INFO: renamed from: f */
    public ScsService f9436f;

    /* JADX INFO: renamed from: h2 */
    public final /* synthetic */ ScsService f9437h2;

    /* JADX INFO: renamed from: i2 */
    public final /* synthetic */ C0884f0 f9438i2;

    /* JADX INFO: renamed from: j2 */
    public final /* synthetic */ String f9439j2;

    /* JADX INFO: renamed from: s */
    public Deferred f9440s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScsService$sketchToImageForTest$1(ScsService scsService, C0884f0 c0884f0, String str, Continuation continuation) {
        super(2, continuation);
        this.f9437h2 = scsService;
        this.f9438i2 = c0884f0;
        this.f9439j2 = str;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        ScsService$sketchToImageForTest$1 scsService$sketchToImageForTest$1 = new ScsService$sketchToImageForTest$1(this.f9437h2, this.f9438i2, this.f9439j2, continuation);
        scsService$sketchToImageForTest$1.f9431V1 = obj;
        return scsService$sketchToImageForTest$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScsService$sketchToImageForTest$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x006a  */
    /* JADX WARN: Code duplicated, block: B:14:0x0072  */
    /* JADX WARN: Code duplicated, block: B:16:0x00b7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:17:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:26:0x010e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x00b8 -> B:6:0x002a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // su.AbstractC9527a
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instruction units count: 307
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.samsung.android.aidrawing.scs.ScsService$sketchToImageForTest$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
