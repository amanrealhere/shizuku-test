package com.samsung.android.app.smartcapture.smartselect.preview;

import android.graphics.Rect;

/* JADX INFO: renamed from: com.samsung.android.app.smartcapture.smartselect.preview.b */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2597b implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f16099a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ PreviewActivity f16100b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f16101c;

    public /* synthetic */ RunnableC2597b(PreviewActivity previewActivity, Object obj, int i11) {
        this.f16099a = i11;
        this.f16100b = previewActivity;
        this.f16101c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i11 = this.f16099a;
        Object obj = this.f16101c;
        PreviewActivity previewActivity = this.f16100b;
        switch (i11) {
            case 0:
                final GifPreviewActivity gifPreviewActivity = (GifPreviewActivity) previewActivity;
                final Rect rect = (Rect) obj;
                gifPreviewActivity.f15866f3.m6701e(
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0023: INVOKE 
                      (wrap com.samsung.android.app.smartcapture.smartselect.preview.MoveAnimationSet:0x001c: IGET (r3v2 'gifPreviewActivity' com.samsung.android.app.smartcapture.smartselect.preview.GifPreviewActivity) A[WRAPPED] com.samsung.android.app.smartcapture.smartselect.preview.GifPreviewActivity.f3 com.samsung.android.app.smartcapture.smartselect.preview.MoveAnimationSet)
                      (wrap android.animation.Animator$AnimatorListener:0x0020: CONSTRUCTOR 
                      (r3v2 'gifPreviewActivity' com.samsung.android.app.smartcapture.smartselect.preview.GifPreviewActivity A[DONT_INLINE])
                      (r1v1 'rect' android.graphics.Rect A[DONT_INLINE])
                     A[MD:(com.samsung.android.app.smartcapture.smartselect.preview.GifPreviewActivity, android.graphics.Rect):void (m), WRAPPED] call: com.samsung.android.app.smartcapture.smartselect.preview.GifPreviewActivity.1.<init>(com.samsung.android.app.smartcapture.smartselect.preview.GifPreviewActivity, android.graphics.Rect):void type: CONSTRUCTOR)
                     VIRTUAL call: com.samsung.android.app.smartcapture.baseutil.smartclip.SmartClipAnimator.e(android.animation.Animator$AnimatorListener):void A[MD:(android.animation.Animator$AnimatorListener):void (m)] in method: com.samsung.android.app.smartcapture.smartselect.preview.b.run():void, file: classes.dex
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:267)
                    	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.samsung.android.app.smartcapture.smartselect.preview.GifPreviewActivity, state: NOT_LOADED
                    	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:315)
                    	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                    	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                    	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                    	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1143)
                    	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:910)
                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                    	... 21 more
                    */
                /*
                    this = this;
                    int r0 = r3.f16099a
                    java.lang.Object r1 = r3.f16101c
                    com.samsung.android.app.smartcapture.smartselect.preview.PreviewActivity r3 = r3.f16100b
                    switch(r0) {
                        case 0: goto L18;
                        default: goto L9;
                    }
                L9:
                    com.samsung.android.app.smartcapture.smartselect.preview.ShapePreviewActivity r3 = (com.samsung.android.app.smartcapture.smartselect.preview.ShapePreviewActivity) r3
                    com.samsung.android.app.smartcapture.smartselect.preview.MoveAnimationSet r1 = (com.samsung.android.app.smartcapture.smartselect.preview.MoveAnimationSet) r1
                    int r0 = com.samsung.android.app.smartcapture.smartselect.preview.ShapePreviewActivity.f16024W3
                    com.samsung.android.app.smartcapture.smartselect.preview.ShapePreviewActivity$7 r0 = new com.samsung.android.app.smartcapture.smartselect.preview.ShapePreviewActivity$7
                    r0.<init>()
                    r1.m6701e(r0)
                    return
                L18:
                    com.samsung.android.app.smartcapture.smartselect.preview.GifPreviewActivity r3 = (com.samsung.android.app.smartcapture.smartselect.preview.GifPreviewActivity) r3
                    android.graphics.Rect r1 = (android.graphics.Rect) r1
                    com.samsung.android.app.smartcapture.smartselect.preview.MoveAnimationSet r0 = r3.f15866f3
                    com.samsung.android.app.smartcapture.smartselect.preview.GifPreviewActivity$1 r2 = new com.samsung.android.app.smartcapture.smartselect.preview.GifPreviewActivity$1
                    r2.<init>(r3, r1)
                    r0.m6701e(r2)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.samsung.android.app.smartcapture.smartselect.preview.RunnableC2597b.run():void");
            }
        }
