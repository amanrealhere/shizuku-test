package com.samsung.android.lvmmanager.p065ai.direct.scs;

import com.google.protobuf.AbstractC1752a;
import com.google.protobuf.ByteString;
import com.google.protobuf.C1859i9;
import com.google.protobuf.GeneratedMessageV3;
import com.samsung.android.lvmmanager.p065ai.AIDelegate;
import com.samsung.android.lvmmanager.p065ai.direct.SCSAccessServer;
import com.samsung.android.lvmmanager.p065ai.type.EditImageRequestContent;
import com.samsung.android.lvmmanager.utils.LogFilter;
import com.samsung.android.lvmmanager.utils.Utils;
import com.samsung.scs.vision.Image;
import p291ln.C6763h;
import p291ln.C6765i;

/* JADX INFO: loaded from: classes.dex */
public class EditDataRequestMaker {
    private static final String TAG = "EditDataRequestMaker";

    public static GeneratedMessageV3 make(SCSAccessServer.REQUEST_DATA_TYPE dataType, AIDelegate.RequestContent requestContent) {
        LogFilter.m8460i(TAG, "@make");
        EditImageRequestContent editImageRequestContent = (EditImageRequestContent) requestContent;
        ImageTypeInterface imageTypeInterfaceBuild = ImageTypeBuilder.build(editImageRequestContent.baseImage, dataType);
        ImageTypeInterface imageTypeInterfaceBuild2 = ImageTypeBuilder.build(editImageRequestContent.maskImage, dataType);
        if (imageTypeInterfaceBuild == null) {
            LogFilter.m8459e(TAG, "@make, base is null");
            return null;
        }
        if (imageTypeInterfaceBuild2 == null) {
            LogFilter.m8459e(TAG, "@make, mask is null");
            return null;
        }
        printImageInfo(dataType, editImageRequestContent, imageTypeInterfaceBuild, imageTypeInterfaceBuild2);
        LogFilter.m8460i(TAG, "@make, sample " + editImageRequestContent.sampleCount);
        C6763h c6763hMo3883d = C6765i.f29436M.mo3883d();
        c6763hMo3883d.f29422X = editImageRequestContent.sampleCount;
        c6763hMo3883d.f29424s |= 4;
        c6763hMo3883d.m4634Z();
        Image imageAsImage = imageTypeInterfaceBuild.asImage();
        C1859i9 c1859i9 = c6763hMo3883d.f29419L;
        if (c1859i9 == null) {
            imageAsImage.getClass();
            c6763hMo3883d.f29418H = imageAsImage;
        } else {
            c1859i9.m4142k(imageAsImage);
        }
        c6763hMo3883d.f29424s |= 1;
        c6763hMo3883d.m4634Z();
        Image imageAsImage2 = imageTypeInterfaceBuild2.asImage();
        C1859i9 c1859i10 = c6763hMo3883d.f29421Q;
        if (c1859i10 == null) {
            imageAsImage2.getClass();
            c6763hMo3883d.f29420M = imageAsImage2;
        } else {
            c1859i10.m4142k(imageAsImage2);
        }
        c6763hMo3883d.f29424s |= 2;
        c6763hMo3883d.m4634Z();
        C6765i c6765iMo3894t = c6763hMo3883d.mo3894t();
        if (c6765iMo3894t.mo3882b()) {
            return c6765iMo3894t;
        }
        throw AbstractC1752a.m3854N(c6765iMo3894t);
    }

    private static void printImageInfo(SCSAccessServer.REQUEST_DATA_TYPE dataType, EditImageRequestContent content, ImageTypeInterface base, ImageTypeInterface mask) {
        if (dataType == SCSAccessServer.REQUEST_DATA_TYPE.BYTE_STRING) {
            LogFilter.m8460i(TAG, "@make, Generative Edit Input");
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
