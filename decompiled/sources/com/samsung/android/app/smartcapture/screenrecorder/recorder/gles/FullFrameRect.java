package com.samsung.android.app.smartcapture.screenrecorder.recorder.gles;

import android.opengl.GLES20;
import java.nio.Buffer;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes.dex */
public class FullFrameRect {

    /* JADX INFO: renamed from: a */
    public Drawable2d f14419a;

    /* JADX INFO: renamed from: b */
    public Texture2dProgram f14420b;

    /* JADX INFO: renamed from: a */
    public final void m7161a(int i11, float[] fArr) {
        Texture2dProgram texture2dProgram = this.f14420b;
        float[] fArr2 = GlUtil.f14421a;
        Drawable2d drawable2d = this.f14419a;
        FloatBuffer floatBuffer = drawable2d.f14407a;
        int i12 = drawable2d.f14409c;
        int i13 = drawable2d.f14410d;
        int i14 = drawable2d.f14411e;
        FloatBuffer floatBufferMo7158a = drawable2d.mo7158a();
        int i15 = this.f14419a.f14412f;
        texture2dProgram.getClass();
        GlUtil.m7162a("draw start");
        GLES20.glUseProgram(texture2dProgram.f14425a);
        GlUtil.m7162a("glUseProgram");
        GLES20.glActiveTexture(33984);
        int i16 = texture2dProgram.f14433i;
        GLES20.glBindTexture(i16, i11);
        GLES20.glUniformMatrix4fv(texture2dProgram.f14426b, 1, false, fArr2, 0);
        GlUtil.m7162a("glUniformMatrix4fv");
        GLES20.glUniformMatrix4fv(texture2dProgram.f14427c, 1, false, fArr, 0);
        GlUtil.m7162a("glUniformMatrix4fv");
        int i17 = texture2dProgram.f14431g;
        GLES20.glEnableVertexAttribArray(i17);
        GlUtil.m7162a("glEnableVertexAttribArray");
        GLES20.glVertexAttribPointer(texture2dProgram.f14431g, i13, 5126, false, i14, (Buffer) floatBuffer);
        GlUtil.m7162a("glVertexAttribPointer");
        int i18 = texture2dProgram.f14432h;
        GLES20.glEnableVertexAttribArray(i18);
        GlUtil.m7162a("glEnableVertexAttribArray");
        GLES20.glVertexAttribPointer(texture2dProgram.f14432h, 2, 5126, false, i15, (Buffer) floatBufferMo7158a);
        GlUtil.m7162a("glVertexAttribPointer");
        int i19 = texture2dProgram.f14428d;
        if (i19 >= 0) {
            GLES20.glUniform1fv(i19, 9, texture2dProgram.f14434j, 0);
            GLES20.glUniform2fv(texture2dProgram.f14429e, 9, texture2dProgram.f14435k, 0);
            GLES20.glUniform1f(texture2dProgram.f14430f, 0.0f);
        }
        GLES20.glDrawArrays(5, 0, i12);
        GlUtil.m7162a("glDrawArrays");
        GLES20.glDisableVertexAttribArray(i17);
        GLES20.glDisableVertexAttribArray(i18);
        GLES20.glBindTexture(i16, 0);
        GLES20.glUseProgram(0);
    }
}
