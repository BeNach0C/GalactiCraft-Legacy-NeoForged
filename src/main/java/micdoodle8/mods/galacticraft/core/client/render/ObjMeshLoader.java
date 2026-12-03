/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import java.io.BufferedReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import micdoodle8.mods.galacticraft.core.GalacticraftCore;
import net.minecraft.client.Minecraft;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.resources.ResourceLocation;

/**
 * Lightweight cached Wavefront OBJ mesh loader for rendering Legacy .obj entities/models.
 */
public final class ObjMeshLoader {
    private record Mesh(float[] vertices) {
        // Packed stride of 8 floats per vertex: px, py, pz, u, v, nx, ny, nz
        void render(PoseStack poseStack, VertexConsumer consumer, int packedLight, int packedOverlay) {
            PoseStack.Pose pose = poseStack.last();
            for (int i = 0; i < vertices.length; i += 8) {
                consumer.addVertex(pose, vertices[i], vertices[i + 1], vertices[i + 2])
                        .setColor(255, 255, 255, 255)
                        .setUv(vertices[i + 3], vertices[i + 4])
                        .setOverlay(packedOverlay)
                        .setLight(packedLight)
                        .setNormal(pose, vertices[i + 5], vertices[i + 6], vertices[i + 7]);
            }
        }
    }

    private static final Map<ResourceLocation, Mesh> CACHE = new ConcurrentHashMap<>();

    private ObjMeshLoader() {
    }

    public static void render(
            ResourceLocation objLocation,
            PoseStack poseStack,
            VertexConsumer consumer,
            int packedLight,
            int packedOverlay) {
        Mesh mesh = CACHE.computeIfAbsent(objLocation, ObjMeshLoader::loadMesh);
        if (mesh != null && mesh.vertices().length > 0) {
            mesh.render(poseStack, consumer, packedLight, packedOverlay);
        }
    }

    private static Mesh loadMesh(ResourceLocation location) {
        try {
            Resource res = Minecraft.getInstance().getResourceManager().getResourceOrThrow(location);
            List<float[]> positions = new ArrayList<>();
            List<float[]> uvs = new ArrayList<>();
            List<float[]> normals = new ArrayList<>();
            List<Float> flat = new ArrayList<>();

            try (BufferedReader reader = res.openAsReader()) {
                String line;
                while ((line = reader.readLine()) != null) {
                    line = line.trim();
                    if (line.isEmpty() || line.startsWith("#")) {
                        continue;
                    }
                    String[] parts = line.split("\\s+");
                    switch (parts[0]) {
                        case "v" -> {
                            if (parts.length >= 4) {
                                positions.add(new float[]{
                                        Float.parseFloat(parts[1]),
                                        Float.parseFloat(parts[2]),
                                        Float.parseFloat(parts[3])});
                            }
                        }
                        case "vt" -> {
                            if (parts.length >= 3) {
                                uvs.add(new float[]{
                                        Float.parseFloat(parts[1]),
                                        1.0F - Float.parseFloat(parts[2])});
                            }
                        }
                        case "vn" -> {
                            if (parts.length >= 4) {
                                normals.add(new float[]{
                                        Float.parseFloat(parts[1]),
                                        Float.parseFloat(parts[2]),
                                        Float.parseFloat(parts[3])});
                            }
                        }
                        case "f" -> {
                            if (parts.length >= 4) {
                                // Fan-triangulate polygon faces as degenerate quads (v0, v1, v2, v2)
                                // so standard QUADS-backed entity RenderTypes render triangles cleanly
                                for (int i = 2; i < parts.length - 1; i++) {
                                    emitVertex(parts[1], positions, uvs, normals, flat);
                                    emitVertex(parts[i], positions, uvs, normals, flat);
                                    emitVertex(parts[i + 1], positions, uvs, normals, flat);
                                    emitVertex(parts[i + 1], positions, uvs, normals, flat);
                                }
                            }
                        }
                        default -> {
                        }
                    }
                }
            }

            float[] array = new float[flat.size()];
            for (int i = 0; i < flat.size(); i++) {
                array[i] = flat.get(i);
            }
            return new Mesh(array);
        } catch (Exception e) {
            GalacticraftCore.LOGGER.warn("Failed to load OBJ mesh {}: {}", location, e.getMessage());
            return new Mesh(new float[0]);
        }
    }

    private static void emitVertex(
            String token,
            List<float[]> positions,
            List<float[]> uvs,
            List<float[]> normals,
            List<Float> flat) {
        String[] segs = token.split("/");
        int posIdx = parseIndex(segs[0], positions.size());
        int uvIdx = segs.length > 1 && !segs[1].isEmpty() ? parseIndex(segs[1], uvs.size()) : -1;
        int normIdx = segs.length > 2 && !segs[2].isEmpty() ? parseIndex(segs[2], normals.size()) : -1;

        float[] pos = posIdx >= 0 && posIdx < positions.size() ? positions.get(posIdx) : new float[]{0, 0, 0};
        float[] uv = uvIdx >= 0 && uvIdx < uvs.size() ? uvs.get(uvIdx) : new float[]{0, 0};
        float[] norm = normIdx >= 0 && normIdx < normals.size() ? normals.get(normIdx) : new float[]{0, 1, 0};

        flat.add(pos[0]);
        flat.add(pos[1]);
        flat.add(pos[2]);
        flat.add(uv[0]);
        flat.add(uv[1]);
        flat.add(norm[0]);
        flat.add(norm[1]);
        flat.add(norm[2]);
    }

    private static int parseIndex(String s, int size) {
        int raw = Integer.parseInt(s);
        return raw > 0 ? raw - 1 : size + raw;
    }
}
