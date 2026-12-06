package com.kiearo.client.utils;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.ShapeRenderer;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/**
 * Draws wireframe boxes through walls (ESP), using Mojang's own ShapeRenderer.renderLineBox
 * helper rather than building vertices by hand - this version of Minecraft requires each line
 * vertex to carry a line-width value (confirmed via FabricMC's public Yarn mappings for 1.21.11),
 * and ShapeRenderer already handles that internally.
 */
public class RenderUtil {
    public static void box(WorldRenderContext ctx, AABB box, float r, float g, float b, float a) {
        Vec3 cam = Minecraft.getInstance().gameRenderer.getMainCamera().position();
        PoseStack pose = ctx.matrices();
        if (pose == null) return;
        pose.pushPose();
        pose.translate(-cam.x, -cam.y, -cam.z);
        MultiBufferSource.BufferSource src = (MultiBufferSource.BufferSource) ctx.consumers();
        if (src == null) { pose.popPose(); return; }
        VertexConsumer vc = src.getBuffer(RenderTypes.LINES);
        ShapeRenderer.renderLineBox(pose.last(), vc, box, r, g, b, a);
        src.endBatch(RenderTypes.LINES);
        pose.popPose();
    }
}
