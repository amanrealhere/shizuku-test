package com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button;

import android.content.Context;
import android.graphics.Bitmap;
import com.samsung.android.app.smartcapture.aiassist.util.CommonUtil;
import com.samsung.android.app.smartcapture.aiassist.util.InvisibleWatermarkEmbedder;
import com.samsung.android.app.smartcapture.baseutil.content.SmartClipDataExtractor;
import com.samsung.android.app.smartcapture.baseutil.image.C2paProvenance;
import cy.C3583d;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p203hy.AbstractC5528m;
import p252jy.C6237f;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.ToolbarSaveButton$invoke$1", m18691f = "ToolbarSaveButton.kt", m18692l = {117}, m18693m = "invokeSuspend", m18694v = 1)
final class ToolbarSaveButton$invoke$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C2288a f11180H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ SmartClipDataExtractor.WebData f11181L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ C2paProvenance f11182M;

    /* JADX INFO: renamed from: e */
    public int f11183e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ ToolbarSaveButton f11184f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Bitmap f11185s;

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.ToolbarSaveButton$invoke$1$1 */
    @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.ToolbarSaveButton$invoke$1$1", m18691f = "ToolbarSaveButton.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
    final class C22871 extends AbstractC9534h implements Function2 {

        /* JADX INFO: renamed from: H */
        public final /* synthetic */ SmartClipDataExtractor.WebData f11186H;

        /* JADX INFO: renamed from: L */
        public final /* synthetic */ C2paProvenance f11187L;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ToolbarSaveButton f11188e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ Bitmap f11189f;

        /* JADX INFO: renamed from: s */
        public final /* synthetic */ C2288a f11190s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22871(ToolbarSaveButton toolbarSaveButton, Bitmap bitmap, C2288a c2288a, SmartClipDataExtractor.WebData webData, C2paProvenance c2paProvenance, Continuation continuation) {
            super(2, continuation);
            this.f11188e = toolbarSaveButton;
            this.f11189f = bitmap;
            this.f11190s = c2288a;
            this.f11186H = webData;
            this.f11187L = c2paProvenance;
        }

        @Override // su.AbstractC9527a
        public final Continuation create(Object obj, Continuation continuation) {
            return new C22871(this.f11188e, this.f11189f, this.f11190s, this.f11186H, this.f11187L, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            C22871 c22871 = (C22871) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.f28134a;
            c22871.invokeSuspend(unit);
            return unit;
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            AbstractC11267qe.m20542b(obj);
            CommonUtil commonUtil = CommonUtil.f12429a;
            ToolbarSaveButton toolbarSaveButton = this.f11188e;
            Context context = toolbarSaveButton.f11169b;
            boolean z9 = toolbarSaveButton.f11175h;
            commonUtil.getClass();
            CommonUtil.m6085f(context, this.f11189f, this.f11190s, z9, this.f11186H, this.f11187L);
            return Unit.f28134a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ToolbarSaveButton$invoke$1(ToolbarSaveButton toolbarSaveButton, Bitmap bitmap, C2288a c2288a, SmartClipDataExtractor.WebData webData, C2paProvenance c2paProvenance, Continuation continuation) {
        super(2, continuation);
        this.f11184f = toolbarSaveButton;
        this.f11185s = bitmap;
        this.f11180H = c2288a;
        this.f11181L = webData;
        this.f11182M = c2paProvenance;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ToolbarSaveButton$invoke$1(this.f11184f, this.f11185s, this.f11180H, this.f11181L, this.f11182M, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ToolbarSaveButton$invoke$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f11183e;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            InvisibleWatermarkEmbedder invisibleWatermarkEmbedder = InvisibleWatermarkEmbedder.f12438a;
            ToolbarSaveButton toolbarSaveButton = this.f11184f;
            Context context = toolbarSaveButton.f11169b;
            Bitmap bitmap = this.f11185s;
            Bitmap bitmapM6093a = invisibleWatermarkEmbedder.m6093a(context, bitmap);
            Bitmap bitmap2 = bitmapM6093a == null ? bitmap : bitmapM6093a;
            C6237f c6237f = AbstractC0899k0.f3948a;
            C3583d c3583d = AbstractC5528m.f25392a;
            C22871 c22871 = new C22871(toolbarSaveButton, bitmap2, this.f11180H, this.f11181L, this.f11182M, null);
            this.f11183e = 1;
            if (AbstractC0878d0.m2355M(c3583d, c22871, this) == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
        }
        return Unit.f28134a;
    }
}
