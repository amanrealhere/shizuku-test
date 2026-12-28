package com.samsung.android.aidrawing.scs;

import android.graphics.Bitmap;
import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.imagen.utils.BitmapProcessingUtil;
import com.samsung.android.aidrawing.imagen.utils.BitmapSaveUtil;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import mu.AbstractC7333p;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.scs.ScsService$sketchToImageForTest$1$1$task$1$1$1$1", m18691f = "ScsService.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class ScsService$sketchToImageForTest$1$1$task$1$1$1$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ ScsService f9441H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ Bitmap f9442L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ String f9443M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ String f9444Q;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ ArrayList f9445e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ ArrayList f9446f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ long f9447s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScsService$sketchToImageForTest$1$1$task$1$1$1$1(ArrayList arrayList, ArrayList arrayList2, long j11, ScsService scsService, Bitmap bitmap, String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.f9445e = arrayList;
        this.f9446f = arrayList2;
        this.f9447s = j11;
        this.f9441H = scsService;
        this.f9442L = bitmap;
        this.f9443M = str;
        this.f9444Q = str2;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ScsService$sketchToImageForTest$1$1$task$1$1$1$1(this.f9445e, this.f9446f, this.f9447s, this.f9441H, this.f9442L, this.f9443M, this.f9444Q, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ScsService$sketchToImageForTest$1$1$task$1$1$1$1 scsService$sketchToImageForTest$1$1$task$1$1$1$1 = (ScsService$sketchToImageForTest$1$1$task$1$1$1$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.f28134a;
        scsService$sketchToImageForTest$1$1$task$1$1$1$1.invokeSuspend(unit);
        return unit;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        ArrayList arrayList;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        ScsService scsService = this.f9441H;
        DrawingActivity drawingActivity = scsService.f9414a;
        Iterator it = this.f9445e.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            arrayList = this.f9446f;
            if (!zHasNext) {
                break;
            }
            Bitmap bitmap = (Bitmap) it.next();
            BitmapProcessingUtil bitmapProcessingUtil = BitmapProcessingUtil.f9315a;
            AbstractC6405j.m14275c(bitmap);
            bitmapProcessingUtil.getClass();
            arrayList.add(BitmapProcessingUtil.m4974a(drawingActivity, bitmap, this.f9442L));
        }
        arrayList.add(0, null);
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f9447s;
        int i11 = 0;
        for (Object obj2 : arrayList) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                AbstractC7333p.m15785o();
                throw null;
            }
            Bitmap bitmap2 = (Bitmap) obj2;
            int i13 = i11;
            BitmapSaveUtil bitmapSaveUtil = BitmapSaveUtil.f9316a;
            String[] strArr = {String.valueOf(jCurrentTimeMillis), this.f9443M, String.valueOf(i13)};
            bitmapSaveUtil.getClass();
            String strM4981a = BitmapSaveUtil.m4981a(false, strArr);
            if (bitmap2 != null) {
                BitmapSaveUtil.m4983c(bitmapSaveUtil, drawingActivity, bitmap2, strM4981a, this.f9444Q, 16);
            }
            i11 = i12;
        }
        ScsService.m5021a(scsService);
        return Unit.f28134a;
    }
}
