package com.samsung.android.lvmmanager.p065ai.direct.scs;

import com.google.protobuf.AbstractC1752a;
import com.google.protobuf.ByteString;
import com.google.protobuf.C1859i9;
import com.google.protobuf.GeneratedMessageV3;
import com.samsung.android.lvmmanager.p065ai.AIDelegate;
import com.samsung.android.lvmmanager.p065ai.direct.SCSAccessServer;
import com.samsung.android.lvmmanager.p065ai.type.SketchGuidedEditingRequestContent;
import com.samsung.android.lvmmanager.utils.LogFilter;
import com.samsung.android.lvmmanager.utils.Utils;
import com.samsung.scs.vision.Image;
import p291ln.C6762g0;
import p291ln.C6764h0;
import p291ln.EnumC6783t;

/* JADX INFO: loaded from: classes.dex */
public class SketchGuidedEditingRequestMaker {
    private static final int COMPRESSION_QUALITY_BASE = 100;
    private static final int COMPRESSION_QUALITY_DEFAULT = 100;
    private static final int COMPRESSION_QUALITY_MASK = 100;
    private static final int COMPRESSION_QUALITY_SKETCH = 100;
    private static final int COMPRESSION_QUALITY_SKETCH_BASE_COMBINED = 100;
    private static final String TAG = "SketchGuidedEditingRequestMaker";

    public static GeneratedMessageV3 make(SCSAccessServer.REQUEST_DATA_TYPE dataType, AIDelegate.RequestContent requestContent, String description) {
        ImageTypeInterface imageTypeInterfaceBuild;
        LogFilter.m8460i(TAG, "@make");
        SketchGuidedEditingRequestContent sketchGuidedEditingRequestContent = (SketchGuidedEditingRequestContent) requestContent;
        if (sketchGuidedEditingRequestContent.getImageToPromptRequestContent().inputImages == null || sketchGuidedEditingRequestContent.getImageToPromptRequestContent().inputImages.size() == 0) {
            LogFilter.m8459e(TAG, "@make, inputImages are null or empty");
            return null;
        }
        ImageTypeInterface imageTypeInterfaceBuild2 = ImageTypeBuilder.build(sketchGuidedEditingRequestContent.getImageToPromptRequestContent().inputImages.get(0), dataType, 100);
        if (sketchGuidedEditingRequestContent.getImageToPromptRequestContent().inputImages.size() < 2) {
            LogFilter.m8461w(TAG, "@make, inputImages.size is less than 2. no use sketchBaseCombined image " + sketchGuidedEditingRequestContent.getImageToPromptRequestContent().inputImages.size());
            imageTypeInterfaceBuild = null;
        } else {
            LogFilter.m8460i(TAG, "@make, inputImages.size is bigger than 2. use sketchBaseCombined image " + sketchGuidedEditingRequestContent.getImageToPromptRequestContent().inputImages.size());
            imageTypeInterfaceBuild = ImageTypeBuilder.build(sketchGuidedEditingRequestContent.getImageToPromptRequestContent().inputImages.get(1), dataType, 100);
        }
        ImageTypeInterface imageTypeInterfaceBuild3 = ImageTypeBuilder.build(sketchGuidedEditingRequestContent.baseImage, dataType, 100);
        ImageTypeInterface imageTypeInterfaceBuild4 = ImageTypeBuilder.build(sketchGuidedEditingRequestContent.maskImage, dataType, 100);
        if (imageTypeInterfaceBuild2 == null) {
            LogFilter.m8459e(TAG, "@make, sketch is null");
            return null;
        }
        if (imageTypeInterfaceBuild == null) {
            LogFilter.m8461w(TAG, "@make, sketch based combined is null, but no return.");
        }
        if (imageTypeInterfaceBuild3 == null) {
            LogFilter.m8459e(TAG, "@make, base is null");
            return null;
        }
        if (imageTypeInterfaceBuild4 == null) {
            LogFilter.m8459e(TAG, "@make, mask is null");
            return null;
        }
        printImageInfo(dataType, sketchGuidedEditingRequestContent, imageTypeInterfaceBuild2, imageTypeInterfaceBuild, imageTypeInterfaceBuild3, imageTypeInterfaceBuild4);
        LogFilter.m8460i(TAG, "@make, sample " + sketchGuidedEditingRequestContent.sampleCount);
        LogFilter.m8460i(TAG, "@make, prompt " + description);
        C6762g0 c6762g0Mo3883d = C6764h0.f29425Y.mo3883d();
        c6762g0Mo3883d.f29415j2 = sketchGuidedEditingRequestContent.sampleCount;
        c6762g0Mo3883d.f29417s |= 32;
        c6762g0Mo3883d.m4634Z();
        Image imageAsImage = imageTypeInterfaceBuild2.asImage();
        C1859i9 c1859i9 = c6762g0Mo3883d.f29406L;
        if (c1859i9 == null) {
            imageAsImage.getClass();
            c6762g0Mo3883d.f29405H = imageAsImage;
        } else {
            c1859i9.m4142k(imageAsImage);
        }
        c6762g0Mo3883d.f29417s |= 1;
        c6762g0Mo3883d.m4634Z();
        Image imageAsImage2 = imageTypeInterfaceBuild3.asImage();
        C1859i9 c1859i10 = c6762g0Mo3883d.f29408Q;
        if (c1859i10 == null) {
            imageAsImage2.getClass();
            c6762g0Mo3883d.f29407M = imageAsImage2;
        } else {
            c1859i10.m4142k(imageAsImage2);
        }
        c6762g0Mo3883d.f29417s |= 2;
        c6762g0Mo3883d.m4634Z();
        Image imageAsImage3 = imageTypeInterfaceBuild4.asImage();
        C1859i9 c1859i11 = c6762g0Mo3883d.f29411Y;
        if (c1859i11 == null) {
            imageAsImage3.getClass();
            c6762g0Mo3883d.f29410X = imageAsImage3;
        } else {
            c1859i11.m4142k(imageAsImage3);
        }
        c6762g0Mo3883d.f29417s |= 4;
        c6762g0Mo3883d.m4634Z();
        EnumC6783t enumC6783t = EnumC6783t.IN_DETAIL;
        enumC6783t.getClass();
        c6762g0Mo3883d.f29417s |= 64;
        c6762g0Mo3883d.f29416k2 = enumC6783t.mo3888a();
        c6762g0Mo3883d.m4634Z();
        if (imageTypeInterfaceBuild != null) {
            LogFilter.m8460i(TAG, "@make, add sketchBaseCombined image");
            Image imageAsImage4 = imageTypeInterfaceBuild.asImage();
            C1859i9 c1859i12 = c6762g0Mo3883d.f29409V1;
            if (c1859i12 == null) {
                imageAsImage4.getClass();
                c6762g0Mo3883d.f29412Z = imageAsImage4;
            } else {
                c1859i12.m4142k(imageAsImage4);
            }
            c6762g0Mo3883d.f29417s |= 8;
            c6762g0Mo3883d.m4634Z();
        }
        C6764h0 c6764h0Mo3894t = c6762g0Mo3883d.mo3894t();
        if (c6764h0Mo3894t.mo3882b()) {
            return c6764h0Mo3894t;
        }
        throw AbstractC1752a.m3854N(c6764h0Mo3894t);
    }

    private static void printImageInfo(SCSAccessServer.REQUEST_DATA_TYPE dataType, SketchGuidedEditingRequestContent content, ImageTypeInterface sketch, ImageTypeInterface sketchBaseCombined, ImageTypeInterface base, ImageTypeInterface mask) {
        if (dataType != SCSAccessServer.REQUEST_DATA_TYPE.BYTE_STRING) {
            if (dataType == SCSAccessServer.REQUEST_DATA_TYPE.BASE64) {
                LogFilter.m8460i(TAG, "@printImageInfo, not supported");
                return;
            }
            LogFilter.m8461w(TAG, "@make, not supported data type " + dataType);
            return;
        }
        LogFilter.m8460i(TAG, "@make, Sketch Guided Edit Input");
        Utils.printSize(TAG, "make", "SketchImage", content.getImageToPromptRequestContent().inputImages.get(0), (ByteString) sketch.getRaw(), 100);
        if (sketchBaseCombined != null && content.getImageToPromptRequestContent().inputImages.size() > 1 && content.getImageToPromptRequestContent().inputImages.get(1) != null) {
            Utils.printSize(TAG, "make", "SketchBaseImage", content.getImageToPromptRequestContent().inputImages.get(1), (ByteString) sketchBaseCombined.getRaw(), 100);
        }
        Utils.printSize(TAG, "make", "BaseImage", content.baseImage, (ByteString) base.getRaw(), 100);
        Utils.printSize(TAG, "make", "MaskImage", content.maskImage, (ByteString) mask.getRaw(), 100);
    }
}
