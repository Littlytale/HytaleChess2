package net.absturz;

import com.hypixel.hytale.component.AddReason;
import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.RemoveReason;
import com.hypixel.hytale.math.util.ChunkUtil;
import com.hypixel.hytale.server.core.modules.block.BlockModule;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.chunk.section.BlockComponentSection;
import com.hypixel.hytale.server.core.universe.world.storage.ChunkStore;

import javax.annotation.Nullable;
import java.util.ArrayList;

public class BoardDataUtil {

    @Nullable
    public static Ref<ChunkStore> getOrCreateBlockEntity(World world, int x, int y, int z) {
        var chunkStore = world.getChunkStore();
        var store = chunkStore.getStore();

        var sectionRef = chunkStore.getChunkSectionReferenceAtBlock(x, y ,z);
        if (sectionRef == null || !sectionRef.isValid()) return null; // Chunk nicht geladen

        var section = store.getComponent(sectionRef, BlockComponentSection.getComponentType());
        if (section == null) return null;

        int index = ChunkUtil.indexBlock(x, y, z);
        var ref = section.getBlockReference(index);
        if (ref != null && ref.isValid()) return ref; // existiert schon
        if (section.getBlockHolder(index) != null) return null; // Section nicht aktiv

        var holder = ChunkStore.REGISTRY.newHolder();
        holder.putComponent(BlockModule.BlockStateInfo.getComponentType(),
                new BlockModule.BlockStateInfo(index, sectionRef));
        return store.addEntity(holder, AddReason.SPAWN);
    }

    public static boolean deleteBlockEntity(World world, int x, int y, int z) {
        var chunkStore = world.getChunkStore();
        var store = chunkStore.getStore();

        var sectionRef = chunkStore.getChunkSectionReferenceAtBlock(x, y, z);
        if (sectionRef == null || !sectionRef.isValid()) return false;

        var section = store.getComponent(sectionRef, BlockComponentSection.getComponentType());
        if (section == null) return false;

        int index = ChunkUtil.indexBlock(x, y, z);
        var ref = section.getBlockReference(index);
        if (ref == null || !ref.isValid()) return false;

        // Löscht den BlockEntity
        store.removeEntity(ref, RemoveReason.REMOVE);
        return true;
    }

}
