package com.samsung.android.sdk.routines.p070v3.internal;

import android.os.ParcelFileDescriptor;
import com.samsung.android.sdk.routines.p070v3.data.ActionValidity;
import com.samsung.android.sdk.routines.p070v3.data.ConditionValidity;
import com.samsung.android.sdk.routines.p070v3.data.ParameterValues;
import com.samsung.android.sdk.routines.p070v3.data.SatisfactionStatus;
import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import com.samsung.android.sdk.routines.p070v3.interfaces.ResponseCallback;

/* JADX INFO: renamed from: com.samsung.android.sdk.routines.v3.internal.b */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2922b implements ResponseCallback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18091a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ResumeCallback f18092b;

    public /* synthetic */ C2922b(ResumeCallback resumeCallback, int i11) {
        this.f18091a = i11;
        this.f18092b = resumeCallback;
    }

    @Override // com.samsung.android.sdk.routines.p070v3.interfaces.ResponseCallback
    public final void setResponse(Object obj) {
        int i11 = this.f18091a;
        ResumeCallback resumeCallback = this.f18092b;
        switch (i11) {
            case 0:
                ActionDispatcher.m8608a(resumeCallback, (ParameterValues) obj);
                break;
            case 1:
                ActionDispatcher.m8609a(resumeCallback, (ParameterRepresentation) obj);
                break;
            case 2:
                ActionDispatcher.m8607a(resumeCallback, (ActionValidity) obj);
                break;
            case 3:
                ActionDispatcher.m8606a(resumeCallback, (ParcelFileDescriptor) obj);
                break;
            case 4:
                ActionDispatcher.m8610a(resumeCallback, (String) obj);
                break;
            case 5:
                ConditionDispatcher.m8627a(resumeCallback, (String) obj);
                break;
            case 6:
                ConditionDispatcher.m8625a(resumeCallback, (ConditionValidity) obj);
                break;
            default:
                ConditionDispatcher.m8626a(resumeCallback, (SatisfactionStatus) obj);
                break;
        }
    }
}
