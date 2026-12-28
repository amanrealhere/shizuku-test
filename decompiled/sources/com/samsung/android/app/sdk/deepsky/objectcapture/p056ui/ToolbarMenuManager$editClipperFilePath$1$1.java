package com.samsung.android.app.sdk.deepsky.objectcapture.p056ui;

import android.app.Activity;
import android.graphics.Bitmap;
import android.net.Uri;
import com.samsung.android.app.sdk.deepsky.objectcapture.controller.PhotoEditorServiceManager;
import com.samsung.android.app.sdk.deepsky.objectcapture.logger.LibLogger;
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
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.sdk.deepsky.objectcapture.ui.ToolbarMenuManager$editClipperFilePath$1$1", m18691f = "ToolbarMenuManager.kt", m18692l = {166}, m18693m = "invokeSuspend")
public final class ToolbarMenuManager$editClipperFilePath$1$1 extends AbstractC9534h implements Function2 {
    final /* synthetic */ Bitmap $bitmap;
    final /* synthetic */ PhotoEditorServiceManager $it;
    final /* synthetic */ Uri $sourceUri;
    int label;
    final /* synthetic */ ToolbarMenuManager this$0;

    /* JADX INFO: renamed from: com.samsung.android.app.sdk.deepsky.objectcapture.ui.ToolbarMenuManager$editClipperFilePath$1$1$1 */
    @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.app.sdk.deepsky.objectcapture.ui.ToolbarMenuManager$editClipperFilePath$1$1$1", m18691f = "ToolbarMenuManager.kt", m18692l = {}, m18693m = "invokeSuspend")
    public static final class C21511 extends AbstractC9534h implements Function2 {
        final /* synthetic */ PhotoEditorServiceManager $it;
        final /* synthetic */ String $path;
        int label;
        final /* synthetic */ ToolbarMenuManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C21511(ToolbarMenuManager toolbarMenuManager, PhotoEditorServiceManager photoEditorServiceManager, String str, Continuation<? super C21511> continuation) {
            super(2, continuation);
            this.this$0 = toolbarMenuManager;
            this.$it = photoEditorServiceManager;
            this.$path = str;
        }

        @Override // su.AbstractC9527a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C21511(this.this$0, this.$it, this.$path, continuation);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            String originalFilePath;
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            boolean z9 = this.this$0.context instanceof Activity;
            Unit unit = Unit.f28134a;
            if (z9 && (((Activity) this.this$0.context).isFinishing() || ((Activity) this.this$0.context).isDestroyed())) {
                LibLogger.m5253w(ToolbarMenuManager.TAG, "editClipperFilePath: activity is finishing or destroyed");
                return unit;
            }
            PhotoEditorServiceManager photoEditorServiceManager = this.$it;
            String str = this.$path;
            ToolbarMenu toolbarMenu = this.this$0.toolbarMenu;
            if (toolbarMenu == null || (originalFilePath = toolbarMenu.getOriginalFilePath()) == null) {
                originalFilePath = "";
            }
            photoEditorServiceManager.editClippedImage(str, originalFilePath);
            return unit;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C21511) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ToolbarMenuManager$editClipperFilePath$1$1(ToolbarMenuManager toolbarMenuManager, Bitmap bitmap, Uri uri, PhotoEditorServiceManager photoEditorServiceManager, Continuation<? super ToolbarMenuManager$editClipperFilePath$1$1> continuation) {
        super(2, continuation);
        this.this$0 = toolbarMenuManager;
        this.$bitmap = bitmap;
        this.$sourceUri = uri;
        this.$it = photoEditorServiceManager;
    }

    @Override // su.AbstractC9527a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ToolbarMenuManager$editClipperFilePath$1$1(this.this$0, this.$bitmap, this.$sourceUri, this.$it, continuation);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.label;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            String strWriteClippedImage = this.this$0.writeClippedImage(this.$bitmap, this.$sourceUri);
            C6237f c6237f = AbstractC0899k0.f3948a;
            C3583d c3583d = AbstractC5528m.f25392a;
            C21511 c21511 = new C21511(this.this$0, this.$it, strWriteClippedImage, null);
            this.label = 1;
            if (AbstractC0878d0.m2355M(c3583d, c21511, this) == enumC9174a) {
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

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ToolbarMenuManager$editClipperFilePath$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
    }
}
