package com.samsung.android.lvmmanager.p065ai.direct.scs;

import com.google.protobuf.AbstractC1752a;
import com.google.protobuf.ByteString;
import com.google.protobuf.C1859i9;
import com.google.protobuf.GeneratedMessageV3;
import com.samsung.android.lvmmanager.p065ai.AIDelegate;
import com.samsung.android.lvmmanager.p065ai.direct.SCSAccessServer;
import com.samsung.android.lvmmanager.p065ai.type.AIDrawingRequestContent;
import com.samsung.android.lvmmanager.p065ai.type.EditImageRequestContent;
import com.samsung.android.lvmmanager.utils.LogFilter;
import com.samsung.android.lvmmanager.utils.Utils;
import com.samsung.scs.vision.Image;
import p291ln.C6757e;
import p291ln.C6759f;

/* JADX INFO: loaded from: classes.dex */
public class AIDrawingDataRequestMaker {
    private static final String TAG = "AIDrawingDataRequestMaker";

    public static GeneratedMessageV3 make(SCSAccessServer.REQUEST_DATA_TYPE dataType, AIDelegate.RequestContent requestContent, String description) {
        LogFilter.m8460i(TAG, "@make");
        AIDrawingRequestContent aIDrawingRequestContent = (AIDrawingRequestContent) requestContent;
        ImageTypeInterface imageTypeInterfaceBuild = ImageTypeBuilder.build(aIDrawingRequestContent.baseImage, dataType);
        ImageTypeInterface imageTypeInterfaceBuild2 = ImageTypeBuilder.build(aIDrawingRequestContent.maskImage, dataType);
        if (imageTypeInterfaceBuild == null) {
            LogFilter.m8459e(TAG, "@make, base is null");
            return null;
        }
        if (imageTypeInterfaceBuild2 == null) {
            LogFilter.m8459e(TAG, "@make, mask is null");
            return null;
        }
        printImageInfo(dataType, aIDrawingRequestContent, imageTypeInterfaceBuild, imageTypeInterfaceBuild2);
        LogFilter.m8460i(TAG, "@make, sample " + aIDrawingRequestContent.sampleCount);
        LogFilter.m8460i(TAG, "@make, prompt " + description);
        C6757e c6757eMo3883d = C6759f.f29396Q.mo3883d();
        c6757eMo3883d.f29390Y = aIDrawingRequestContent.sampleCount;
        c6757eMo3883d.f29392s |= 8;
        c6757eMo3883d.m4634Z();
        description.getClass();
        c6757eMo3883d.f29389X = description;
        c6757eMo3883d.f29392s |= 4;
        c6757eMo3883d.m4634Z();
        Image imageAsImage = imageTypeInterfaceBuild.asImage();
        C1859i9 c1859i9 = c6757eMo3883d.f29386L;
        if (c1859i9 == null) {
            imageAsImage.getClass();
            c6757eMo3883d.f29385H = imageAsImage;
        } else {
            c1859i9.m4142k(imageAsImage);
        }
        c6757eMo3883d.f29392s |= 1;
        c6757eMo3883d.m4634Z();
        Image imageAsImage2 = imageTypeInterfaceBuild2.asImage();
        C1859i9 c1859i10 = c6757eMo3883d.f29388Q;
        if (c1859i10 == null) {
            imageAsImage2.getClass();
            c6757eMo3883d.f29387M = imageAsImage2;
        } else {
            c1859i10.m4142k(imageAsImage2);
        }
        c6757eMo3883d.f29392s |= 2;
        c6757eMo3883d.m4634Z();
        C6759f c6759fMo3894t = c6757eMo3883d.mo3894t();
        if (c6759fMo3894t.mo3882b()) {
            return c6759fMo3894t;
        }
        throw AbstractC1752a.m3854N(c6759fMo3894t);
    }

    private static void printImageInfo(SCSAccessServer.REQUEST_DATA_TYPE dataType, EditImageRequestContent content, ImageTypeInterface base, ImageTypeInterface mask) {
        if (dataType == SCSAccessServer.REQUEST_DATA_TYPE.BYTE_STRING) {
            LogFilter.m8460i(TAG, "@make, AI Drawing Input");
            Utils.printSize(TAG, "make", "BaseImage", content.baseImage, (ByteString) base.getRaw(), 100);
            Utils.printSize(TAG, "make", "MaskImage", content.maskImage, (ByteString) mask.getRaw(), 100);
        } else {
            if (dataType == SCSAccessServer.REQUEST_DATA_TYPE.BASE64) {
                LogFilter.m8460i(TAG, "@printImageInfo, not supported");
                return;
            }
            LogFilter.m8461w(TAG, "@make, not supported data type " + dataType);
        }
    }
}
