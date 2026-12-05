package net.cupellation.compat;

import io.wispforest.lavender.book.Book;
import io.wispforest.lavender.book.BookLoader;
import io.wispforest.lavender.client.LavenderBookScreen;
import net.cupellation.CupellationMain;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;

@Environment(EnvType.CLIENT)
public class LavenderCompat {

    public static boolean openBook() {
        Book book = BookLoader.get(CupellationMain.identifierOf("cupellation"));
        if (book == null) {
            return false;
        }
        MinecraftClient.getInstance().setScreen(new LavenderBookScreen(book));
        return true;
    }
}
