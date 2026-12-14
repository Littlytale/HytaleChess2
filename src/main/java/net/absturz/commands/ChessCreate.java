package net.absturz.commands;

import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.server.core.modules.block.BlockModule;
import net.absturz.BoardData;
import net.absturz.BoardDataUtil;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.basecommands.AbstractPlayerCommand;
import com.hypixel.hytale.server.core.modules.entity.component.TransformComponent;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;


import javax.annotation.Nonnull;

public class ChessCreate extends AbstractPlayerCommand {

    public ChessCreate(String name, String description) {
        super(name, description);
    }

    @Override
    protected void execute(@Nonnull CommandContext commandContext, @Nonnull Store<EntityStore> store, @Nonnull Ref<EntityStore> ref, @Nonnull PlayerRef playerRef, @Nonnull World world) {

        var playerTransform = store.getComponent(ref, TransformComponent.getComponentType());
        if (playerTransform == null) return;

        var playerPos = playerTransform.getPosition();
        var x = (int) Math.floor(playerPos.x);
        var y = (int) Math.floor(playerPos.y);
        var z = (int) Math.floor(playerPos.z);

        var boardStore = world.getChunkStore().getStore();
        var boardRef = BoardDataUtil.getOrCreateBlockEntity(world, x, y-1, z);
        if (boardRef == null) return;

        var data = boardStore.getComponent(boardRef, BoardData.getComponentType());
        if (data == null) {
            data = new BoardData();
            boardStore.addComponent(boardRef, BoardData.getComponentType(), data);
        }

        data.setOwner(playerRef.getUsername());
        data.setCounter(data.getCounter() + 1);
        data.setBoardId();

        commandContext.sendMessage(Message.raw("Ref: " + boardRef));

        var rData = BlockModule.getComponent(BoardData.getComponentType(), world, x, y-1, z);
        if (rData != null) {
            commandContext.sendMessage(Message.raw("Owner: " + rData.getOwner() + ", Counter: " + rData.getCounter()));
        }

        // Erstellt einen Hologramm
        //Ref<EntityStore> prefabPreviewRef = PersistentPrefabPreview.spawn(store, new Vector3d(store.getComponent(ref, TransformComponent.getComponentType()).getPosition()), new Rotation3f(), "Cave/Hive/Poisoned/Hive_Poisoned_001", Integer.MAX_VALUE);
    }
}
