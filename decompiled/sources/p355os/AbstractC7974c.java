package p355os;

import com.samsung.android.sdk.ocr.service.OCRServiceConstant;
import mu.C7339v;

/* JADX INFO: renamed from: os.c */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7974c {

    /* JADX INFO: renamed from: a */
    public static final C7978e f33859a;

    /* JADX INFO: renamed from: b */
    public static final C7978e f33860b;

    static {
        C7339v c7339v = C7339v.f30921a;
        new C7978e("application", "*", c7339v);
        new C7978e("application", "atom+xml", c7339v);
        new C7978e("application", "cbor", c7339v);
        f33859a = new C7978e("application", OCRServiceConstant.KEY_PARAM_JSON, c7339v);
        new C7978e("application", "hal+json", c7339v);
        new C7978e("application", "javascript", c7339v);
        f33860b = new C7978e("application", "octet-stream", c7339v);
        new C7978e("application", "rss+xml", c7339v);
        new C7978e("application", "xml", c7339v);
        new C7978e("application", "xml-dtd", c7339v);
        new C7978e("application", "zip", c7339v);
        new C7978e("application", "gzip", c7339v);
        new C7978e("application", "x-www-form-urlencoded", c7339v);
        new C7978e("application", "pdf", c7339v);
        new C7978e("application", "vnd.openxmlformats-officedocument.spreadsheetml.sheet", c7339v);
        new C7978e("application", "vnd.openxmlformats-officedocument.wordprocessingml.document", c7339v);
        new C7978e("application", "vnd.openxmlformats-officedocument.presentationml.presentation", c7339v);
        new C7978e("application", "protobuf", c7339v);
        new C7978e("application", "wasm", c7339v);
        new C7978e("application", "problem+json", c7339v);
        new C7978e("application", "problem+xml", c7339v);
    }
}
