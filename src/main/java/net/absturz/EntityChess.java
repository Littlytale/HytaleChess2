package net.absturz;

import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import net.absturz.commands.ChessCreate;
import net.absturz.commands.ChessDelete;
import org.checkerframework.checker.nullness.compatqual.NonNullDecl;

public class EntityChess extends JavaPlugin{

    public EntityChess(@NonNullDecl JavaPluginInit init) {
        super(init);
    }

    @Override
    protected void setup() {
        BoardData.TYPE = getChunkStoreRegistry()
                .registerComponent(BoardData.class, "EntityChess_BoardData", BoardData.CODEC);


        this.getCommandRegistry().registerCommand(new ChessCreate("ChessCreate", "Create a chessboard"));
        this.getCommandRegistry().registerCommand(new ChessDelete("ChessDelete", "Delete a chessboard"));

    }
}
