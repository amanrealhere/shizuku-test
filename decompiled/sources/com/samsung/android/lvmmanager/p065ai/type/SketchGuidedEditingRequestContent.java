package com.samsung.android.lvmmanager.p065ai.type;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.samsung.android.lvmmanager.p065ai.AIDelegate;

/* JADX INFO: loaded from: classes.dex */
public class SketchGuidedEditingRequestContent extends EditImageRequestContent {
    private ImageToPromptRequestContent imageToPromptRequestContent;
    public boolean useDev;
    public boolean useStg;

    public SketchGuidedEditingRequestContent(Bitmap baseImage, Bitmap maskImage, Rect baseImageRect, Rect innerRect, boolean useHumanFilterPreProcessing, boolean useObjectRemoval, boolean useMirrorPadding, boolean useHumanFilterPostProcessing, boolean useAnchorMask, boolean useConvert128ToWhite, int sampleCount, AIDelegate.RESPONSE_IMAGE_TYPE responseImageType) {
        super(baseImage, maskImage, baseImageRect, innerRect, useHumanFilterPreProcessing, useObjectRemoval, useMirrorPadding, useHumanFilterPostProcessing, useAnchorMask, useConvert128ToWhite, sampleCount, responseImageType);
        this.useDev = false;
        this.useStg = false;
    }

    public ImageToPromptRequestContent getImageToPromptRequestContent() {
        return this.imageToPromptRequestContent;
    }

    public void setImageToPromptRequestContent(ImageToPromptRequestContent requestContent) {
        this.imageToPromptRequestContent = requestContent;
    }

    @Override // com.samsung.android.lvmmanager.p065ai.type.EditImageRequestContent, com.samsung.android.lvmmanager.ai.AIDelegate.RequestContent
    /* JADX INFO: renamed from: clone */
    public AIDelegate.RequestContent mo22723clone() {
        SketchGuidedEditingRequestContent sketchGuidedEditingRequestContent = new SketchGuidedEditingRequestContent(new EditImageRequestContent(this.baseImage, this.maskImage, this.baseImageRect, this.innerRect, this.useHumanFilterPreProcessing, this.useObjectRemoval, this.useMirrorPadding, this.useHumanFilterPostProcessing, this.useAnchorMask, this.useConvert128ToWhite, this.sampleCount, this.responseImageType));
        sketchGuidedEditingRequestContent.setImageToPromptRequestContent((ImageToPromptRequestContent) this.imageToPromptRequestContent.mo22723clone());
        sketchGuidedEditingRequestContent.useDev = this.useDev;
        sketchGuidedEditingRequestContent.useStg = this.useStg;
        return sketchGuidedEditingRequestContent;
    }

    public SketchGuidedEditingRequestContent(EditImageRequestContent content) {
        super(content.baseImage, content.maskImage, content.baseImageRect, content.innerRect, content.useHumanFilterPreProcessing, content.useObjectRemoval, content.useMirrorPadding, content.useHumanFilterPostProcessing, content.useAnchorMask, content.useConvert128ToWhite, content.sampleCount, content.responseImageType);
        this.useDev = false;
        this.useStg = false;
    }
}
