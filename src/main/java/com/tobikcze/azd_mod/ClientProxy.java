package com.tobikcze.azd_mod;


import com.tobikcze.azd_mod.blocks.AZDBlock.RenderTileEntityAZD;
import com.tobikcze.azd_mod.blocks.AZDBlock.TileEntityAZD;
import com.tobikcze.azd_mod.blocks.Barrier.RenderTileEntityBarrier;
import com.tobikcze.azd_mod.blocks.Cross.RenderTileEntityCross;
import com.tobikcze.azd_mod.blocks.Cross.TileEntityCross;
import cpw.mods.fml.client.registry.ClientRegistry;
import cpw.mods.fml.common.Loader;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import cpw.mods.fml.common.registry.GameRegistry;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraftforge.client.MinecraftForgeClient;
import net.minecraftforge.common.MinecraftForge;

import static com.tobikcze.azd_mod.azd_mod.*;

public class ClientProxy extends CommonProxy {

    // Override CommonProxy methods here, if you want a different behaviour on the client (e.g. registering renders).
    // Don't forget to call the super methods as well.
    //create preInit method
    @Override
    public void preInit(FMLPreInitializationEvent event) {
        super.preInit(event);

        GameRegistry.registerTileEntity(com.tobikcze.azd_mod.blocks.Barrier.TileEntityBarrier.class, "tileBarrier0");
        GameRegistry.registerTileEntity(com.tobikcze.azd_mod.blocks.Barrier1.TileEntityBarrier.class, "tileBarrier1");
        GameRegistry.registerTileEntity(com.tobikcze.azd_mod.blocks.Barrier2.TileEntityBarrier.class, "tileBarrier2");
        GameRegistry.registerTileEntity(com.tobikcze.azd_mod.blocks.Barrier3.TileEntityBarrier.class, "tileBarrier3");

        GameRegistry.registerTileEntity(com.tobikcze.azd_mod.blocks.Cross.TileEntityCross.class, "tileCross");
        GameRegistry.registerTileEntity(com.tobikcze.azd_mod.blocks.Cross1.TileEntityCross.class, "tileCross1");
        GameRegistry.registerTileEntity(com.tobikcze.azd_mod.blocks.Cross2.TileEntityCross.class, "tileCross2");
        GameRegistry.registerTileEntity(com.tobikcze.azd_mod.blocks.Cross3.TileEntityCross.class, "tileCross3");

        ClientRegistry.bindTileEntitySpecialRenderer(com.tobikcze.azd_mod.blocks.AZDBlock.TileEntityAZD.class, new com.tobikcze.azd_mod.blocks.AZDBlock.RenderTileEntityAZD());
        ClientRegistry.bindTileEntitySpecialRenderer(com.tobikcze.azd_mod.blocks.AZDBlock1.TileEntityAZD.class, new com.tobikcze.azd_mod.blocks.AZDBlock1.RenderTileEntityAZD());
        ClientRegistry.bindTileEntitySpecialRenderer(com.tobikcze.azd_mod.blocks.AZDBlock2.TileEntityAZD.class, new com.tobikcze.azd_mod.blocks.AZDBlock2.RenderTileEntityAZD());
        ClientRegistry.bindTileEntitySpecialRenderer(com.tobikcze.azd_mod.blocks.AZDBlock3.TileEntityAZD.class, new com.tobikcze.azd_mod.blocks.AZDBlock3.RenderTileEntityAZD());

        ClientRegistry.bindTileEntitySpecialRenderer(com.tobikcze.azd_mod.blocks.Cross.TileEntityCross.class, new com.tobikcze.azd_mod.blocks.Cross.RenderTileEntityCross());
        ClientRegistry.bindTileEntitySpecialRenderer(com.tobikcze.azd_mod.blocks.Cross1.TileEntityCross.class, new com.tobikcze.azd_mod.blocks.Cross1.RenderTileEntityCross());
        ClientRegistry.bindTileEntitySpecialRenderer(com.tobikcze.azd_mod.blocks.Cross2.TileEntityCross.class, new com.tobikcze.azd_mod.blocks.Cross2.RenderTileEntityCross());
        ClientRegistry.bindTileEntitySpecialRenderer(com.tobikcze.azd_mod.blocks.Cross3.TileEntityCross.class, new com.tobikcze.azd_mod.blocks.Cross3.RenderTileEntityCross());

        ClientRegistry.bindTileEntitySpecialRenderer(com.tobikcze.azd_mod.blocks.Barrier3.TileEntityBarrier.class, new com.tobikcze.azd_mod.blocks.Barrier3.RenderTileEntityBarrier());
        ClientRegistry.bindTileEntitySpecialRenderer(com.tobikcze.azd_mod.blocks.Barrier2.TileEntityBarrier.class, new com.tobikcze.azd_mod.blocks.Barrier2.RenderTileEntityBarrier());
        ClientRegistry.bindTileEntitySpecialRenderer(com.tobikcze.azd_mod.blocks.Barrier1.TileEntityBarrier.class, new com.tobikcze.azd_mod.blocks.Barrier1.RenderTileEntityBarrier());
        ClientRegistry.bindTileEntitySpecialRenderer(com.tobikcze.azd_mod.blocks.Barrier.TileEntityBarrier.class, new com.tobikcze.azd_mod.blocks.Barrier.RenderTileEntityBarrier());
        //MinecraftForgeClient.registerItemRenderer(Item.getItemFromBlock(azdBlock), new GenericBlockItemRenderer(new RenderTileEntityAZD(), new TileEntityAZD()));
        //MinecraftForgeClient.registerItemRenderer(Item.getItemFromBlock(crossBlock), new GenericBlockItemRenderer(new RenderTileEntityCross(), new TileEntityCross()));

        itemAzdBarrier.setCreativeTab(CreativeTabs.tabBlock);
        itemAzdBlock.setCreativeTab(CreativeTabs.tabBlock);
        itemCrossBlock.setCreativeTab(CreativeTabs.tabBlock);

        System.out.println("veemo");
    }
    @Override
    public void init(FMLInitializationEvent event) {
        super.init(event);
        hideTechnicalBlocksInNei();
        MinecraftForge.EVENT_BUS.register(new RenderTileEntityAZD());
        MinecraftForge.EVENT_BUS.register(new RenderTileEntityBarrier());
        MinecraftForge.EVENT_BUS.register(new RenderTileEntityCross());
        MinecraftForge.EVENT_BUS.register(new RenderTileEntityBarrier());
        MinecraftForge.EVENT_BUS.register(new RenderTileEntityBarrier());
        MinecraftForge.EVENT_BUS.register(new RenderTileEntityBarrier());
    }

    private void hideTechnicalBlocksInNei() {
        if (!Loader.isModLoaded("NotEnoughItems")) {
            return;
        }

        try {
            // NEI is optional, so avoid a hard dependency on its API.
            java.lang.reflect.Method hideItem = Class.forName("codechicken.nei.api.API")
                    .getMethod("hideItem", ItemStack.class);
            Block[] blocks = {
                    azdBlock, azdBlock1, azdBlock2, azdBlock3,
                    barrierBlock0, barrierBlock1, barrierBlock2, barrierBlock3,
                    crossBlock, crossBlock1, crossBlock2, crossBlock3
            };
            for (Block block : blocks) {
                hideItem.invoke(null, new ItemStack(block, 1, Short.MAX_VALUE));
            }
        } catch (ReflectiveOperationException e) {
            System.err.println("AZD: Could not hide technical blocks in NEI.");
            e.printStackTrace();
        }
    }
}
