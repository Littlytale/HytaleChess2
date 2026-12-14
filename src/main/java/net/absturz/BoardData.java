package net.absturz;

import com.hypixel.hytale.codec.Codec;
import com.hypixel.hytale.codec.KeyedCodec;
import com.hypixel.hytale.codec.builder.BuilderCodec;
import com.hypixel.hytale.component.Component;
import com.hypixel.hytale.component.ComponentType;
import com.hypixel.hytale.server.core.universe.world.storage.ChunkStore;

public class BoardData implements Component<ChunkStore> {

    public static final BuilderCodec<BoardData> CODEC = BuilderCodec.builder(BoardData.class, BoardData::new)
            .append(new KeyedCodec<>("Owner", Codec.STRING), (d, v) -> d.owner = v, d -> d.owner)
            .add()
            .append(new KeyedCodec<>("Counter", Codec.INTEGER), (d, v) -> d.counter = v, d -> d.counter)
            .add()
            .build();

    static ComponentType<ChunkStore, BoardData> TYPE;
    public static ComponentType<ChunkStore, BoardData> getComponentType() { return TYPE; }

    private String owner = "";
    private int counter;

    public BoardData() {};
    public BoardData(String owner, int counter) { this.owner =  owner; this.counter = counter; }

    public int getCounter() { return counter; }
    public String getOwner() { return owner; }

    public void setCounter(int counter) {
        this.counter = counter;
    }
    public void setOwner(String owner) {
        this.owner = owner;
    }

    @Override
    public Component<ChunkStore> clone() {
        return new BoardData(owner, counter);
    }
}
