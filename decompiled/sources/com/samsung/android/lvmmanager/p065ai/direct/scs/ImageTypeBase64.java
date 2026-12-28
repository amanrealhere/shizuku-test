package com.samsung.android.lvmmanager.p065ai.direct.scs;

import com.samsung.android.lvmmanager.p065ai.direct.SCSAccessServer;
import com.samsung.android.lvmmanager.utils.StringUtil;
import com.samsung.scs.vision.Image;
import p291ln.C6781r;

/* JADX INFO: loaded from: classes.dex */
public class ImageTypeBase64 extends ImageTypeAbs {
    private String data;

    public ImageTypeBase64(String input) {
        this.type = SCSAccessServer.REQUEST_DATA_TYPE.BASE64;
        this.data = input;
    }

    @Override // com.samsung.android.lvmmanager.p065ai.direct.scs.ImageTypeInterface
    public Image asImage() {
        if (StringUtil.isNullOrEmpty(this.data)) {
            return null;
        }
        C6781r c6781rMo3883d = Image.f18786M.mo3883d();
        String str = this.data;
        str.getClass();
        c6781rMo3883d.f29498s = 1;
        c6781rMo3883d.f29494H = str;
        c6781rMo3883d.m4634Z();
        return c6781rMo3883d.build();
    }

    @Override // com.samsung.android.lvmmanager.p065ai.direct.scs.ImageTypeInterface
    public Object getRaw() {
        return this.data;
    }
}
