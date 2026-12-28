package com.samsung.android.lvmmanager.p065ai.direct.scs;

import com.google.protobuf.ByteString;
import com.samsung.android.lvmmanager.p065ai.direct.SCSAccessServer;
import com.samsung.android.lvmmanager.utils.StringUtil;
import com.samsung.scs.vision.Image;
import p291ln.C6781r;

/* JADX INFO: loaded from: classes.dex */
public class ImageTypeByteString extends ImageTypeAbs {
    private ByteString data;

    public ImageTypeByteString(ByteString input) {
        this.type = SCSAccessServer.REQUEST_DATA_TYPE.BYTE_STRING;
        this.data = input;
    }

    @Override // com.samsung.android.lvmmanager.p065ai.direct.scs.ImageTypeInterface
    public Image asImage() {
        if (StringUtil.isNullOrEmpty(this.data)) {
            return null;
        }
        C6781r c6781rMo3883d = Image.f18786M.mo3883d();
        ByteString byteString = this.data;
        byteString.getClass();
        c6781rMo3883d.f29498s = 4;
        c6781rMo3883d.f29494H = byteString;
        c6781rMo3883d.m4634Z();
        return c6781rMo3883d.build();
    }

    @Override // com.samsung.android.lvmmanager.p065ai.direct.scs.ImageTypeInterface
    public Object getRaw() {
        return this.data;
    }
}
