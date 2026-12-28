package com.samsung.android.lvmmanager.p065ai.type;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.samsung.android.lvmmanager.p065ai.AIDelegate;

/* JADX INFO: loaded from: classes.dex */
public class EditImageRequestContent extends AIDelegate.RequestContent {
    private static final int SAMPLE_COUNT_DEFAULT = 1;
    public Bitmap baseImage;
    public Rect baseImageRect;
    public Rect innerRect;
    public Bitmap maskImage;
    public AIDelegate.RESPONSE_IMAGE_TYPE responseImageType;
    public int sampleCount;
    public boolean useAnchorMask;
    public boolean useConvert128ToWhite;
    public boolean useHumanFilterPostProcessing;
    public boolean useHumanFilterPreProcessing;
    public boolean useMirrorPadding;
    public boolean useObjectRemoval;

    public EditImageRequestContent(Bitmap baseImage, Bitmap maskImage, Rect baseImageRect, Rect innerRect, boolean useHumanFilterPreProcessing, boolean useObjectRemoval, boolean useMirrorPadding, boolean useHumanFilterPostProcessing, boolean useAnchorMask, boolean useConvert128ToWhite, int sampleCount, AIDelegate.RESPONSE_IMAGE_TYPE responseImageType) {
        this.sampleCount = 1;
        this.useHumanFilterPreProcessing = false;
        this.useObjectRemoval = true;
        this.useMirrorPadding = false;
        this.useHumanFilterPostProcessing = false;
        this.useAnchorMask = false;
        this.useConvert128ToWhite = false;
        AIDelegate.RESPONSE_IMAGE_TYPE response_image_type = AIDelegate.RESPONSE_IMAGE_TYPE.BASE64;
        this.baseImage = baseImage;
        this.maskImage = maskImage;
        this.baseImageRect = baseImageRect;
        this.innerRect = innerRect;
        this.useHumanFilterPreProcessing = useHumanFilterPreProcessing;
        this.useObjectRemoval = useObjectRemoval;
        this.useMirrorPadding = useMirrorPadding;
        this.useHumanFilterPostProcessing = useHumanFilterPostProcessing;
        this.useAnchorMask = useAnchorMask;
        this.useConvert128ToWhite = useConvert128ToWhite;
        this.sampleCount = sampleCount;
        this.responseImageType = responseImageType;
    }

    @Override // com.samsung.android.lvmmanager.ai.AIDelegate.RequestContent
    /* JADX INFO: renamed from: clone */
    public AIDelegate.RequestContent mo22723clone() {
        return new EditImageRequestContent(this.baseImage, this.maskImage, this.baseImageRect, this.innerRect, this.useHumanFilterPreProcessing, this.useObjectRemoval, this.useMirrorPadding, this.useHumanFilterPostProcessing, this.useAnchorMask, this.useConvert128ToWhite, this.sampleCount, this.responseImageType);
    }
}
