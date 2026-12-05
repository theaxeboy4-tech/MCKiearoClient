package com.kiearo.client.utils;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/**
 * Draws wireframe boxes through walls (ESP). This is the single riskiest file in the whole
 * project: the exact vertex-builder method names (addVertex/setColor) move around between
 * Minecraft versions more than almost any other API. If ESP modules fail to compile or render
 * wrong, this is the file to fix first.
 */
public class RenderUtil {
    public static void box(WorldRenderContext ctx, AABB box, float r, float g, float b, float a) {
        Vec3 cam = ctx.camera().getPosition();
        PoseStack pose = ctx.matrixStack();
        if (pose == null) return;
        pose.pushPose();
        pose.translate(-cam.x, -cam.y, -cam.z);
        var matrix = pose.last().pose();
        MultiBufferSource.BufferSource src = (MultiBufferSource.BufferSource) ctx.consumers();
        if (src == null) { pose.popPose(); return; }
        VertexConsumer vc = src.getBuffer(RenderType.lines());

        double x0 = box.minX, y0 = box.minY, z0 = box.minZ;
        double x1 = box.maxX, y1 = box.maxY, z1 = box.maxZ;
        double[][] edges = {
            {x0,y0,z0,x1,y0,z0},{x1,y0,z0,x1,y0,z1},{x1,y0,z1,x0,y0,z1},{x0,y0,z1,x0,y0,z0},
            {x0,y1,z0,x1,y1,z0},{x1,y1,z0,x1,y1,z1},{x1,y1,z1,x0,y1,z1},{x0,y1,z1,x0,y1,z0},
            {x0,y0,z0,x0,y1,z0},{x1,y0,z0,x1,y1,z0},{x1,y0,z1,x1,y1,z1},{x0,y0,z1,x0,y1,z1}
        };
        for (double[] e : edges) {
            float nx = (float)(e[3]-e[0]), ny = (float)(e[4]-e[1]), nz = (float)(e[5]-e[2]);
            vc.addVertex(matrix, (float)e[0], (float)e[1], (float)e[2]).setColor(r, g, b, a).setNormal(nx, ny, nz);
            vc.addVertex(matrix, (float)e[3], (float)e[4], (float)e[5]).setColor(r, g, b, a).setNormal(nx, ny, nz);
        }
        src.endBatch(RenderType.lines());
        pose.popPose();
    }
}
