/*
 * ModernUI.
 * Copyright (C) 2026 BloCamLimb. All rights reserved.
 *
 * ModernUI is free software; you can redistribute it and/or
 * modify it under the terms of the GNU Lesser General Public
 * License as published by the Free Software Foundation; either
 * version 3 of the License, or (at your option) any later version.
 *
 * ModernUI is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the
 * GNU Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public
 * License along with ModernUI. If not, see <https://www.gnu.org/licenses/>.
 */

package icyllis.modernui.renderer;

import icyllis.arc3d.engine.ImmediateContext;
import icyllis.arc3d.granite.Recording;
import icyllis.modernui.system.Looper;
import org.jspecify.annotations.NonNull;
import org.lwjgl.sdl.SDLVideo;

import static icyllis.modernui.util.Log.LOGGER;

public final class GLRenderPipeline extends RenderPipeline {

    private final EGLManager mEGLManager;

    public GLRenderPipeline(@NonNull Looper renderLooper,
                            @NonNull ImmediateContext immediateContext,
                            EGLManager eglManager) {
        super(renderLooper, immediateContext);
        mEGLManager = eglManager;
    }

    @Override
    public WindowSurface createWindowSurface(long window) {
        return null;
    }

    @Override
    public long getAdditionalWindowFlags() {
        return SDLVideo.SDL_WINDOW_OPENGL;
    }

    @Override
    public void doRender(FrameTask task) {
        ImmediateContext context = mImmediateContext;
        Recording recording = task.recording;
        if (recording != null) {
            boolean added = context.addTask(recording);
            recording.close();
            task.recording = null;
            if (added) {
                context.submit();
            } else {
                LOGGER.error("Failed to add draw commands");
            }
        }
    }
}
