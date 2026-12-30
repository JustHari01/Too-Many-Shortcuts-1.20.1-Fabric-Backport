package probe;
import net.minecraft.client.option.KeyBinding;
import dev.kingtux.tms.mlayout.IKeyBinding;
public class Check implements net.fabricmc.loader.api.entrypoint.PreLaunchEntrypoint {
 public void onPreLaunch(){try{
 net.minecraft.SharedConstants.createGameVersion();
 net.minecraft.Bootstrap.initialize();
 for(String cl:new String[]{"MinecraftClient","Mouse","Keyboard","option.GameOptions","option.KeyBinding","gui.screen.option.KeybindsScreen"})
 Class.forName("net.minecraft.client."+cl,false,getClass().getClassLoader());
 var uf=sun.misc.Unsafe.class.getDeclaredField("theUnsafe");uf.setAccessible(true);
 var u=(sun.misc.Unsafe)uf.get(null);
 var mc=net.minecraft.client.MinecraftClient.class;
 var instance=mc.getDeclaredField("instance");instance.setAccessible(true);
 instance.set(null,u.allocateInstance(mc));
 dev.kingtux.tms.shortcuts.TmsShortcuts_1_20_6.INSTANCE.onInitializeClient();
 var a=new KeyBinding("test.a",65,"key.categories.misc");
 var b=new KeyBinding("test.b",66,"key.categories.misc");
 var pa=(IKeyBinding)a; var pb=(IKeyBinding)b;
 pa.tms$setKeyModifiers(new dev.kingtux.tms.api.modifiers.BindingModifiers(true,true,false));
 if(!pa.tms$getKeyModifiers().getShift()||!pa.tms$getKeyModifiers().getCtrl()||pa.tms$getKeyModifiers().getAlt())throw new AssertionError("modifiers");
 pa.tms$addAlternative(b);pb.tms$setParent(a);
 if(pa.tms$getAlternativesCount()!=1||a.isDefault())throw new AssertionError("alternative");
 pb.tms$incrementTimesPressed();
 if(!a.wasPressed()||a.wasPressed())throw new AssertionError("propagation");
 var path=java.nio.file.Files.createTempFile(java.nio.file.Path.of("."),"bindings",".json");
 java.nio.file.Files.writeString(path,"{\"keybindings\":{}}");
 new dev.kingtux.tms.config.ConfigManager(path).saveBindings(new KeyBinding[]{a,b});
 var cfg=new dev.kingtux.tms.config.ConfigManager(path);
 var saved=cfg.getConfig().getKeybindings().get("test.a");
 if(saved==null||!saved.hasAlternatives()||!saved.doesPrimaryHaveModifiers())throw new AssertionError("save");
 pa.tms$removeAlternative(b);
 if(pa.tms$getAlternativesCount()!=0)throw new AssertionError("remove");
 pa.tms$getKeyModifiers().unset();
 if(cfg.loadBindings(new KeyBinding[]{a}).length!=2||!pa.tms$getKeyModifiers().getCtrl())throw new AssertionError("load");
 java.nio.file.Files.delete(path);
 System.out.println("PASS configuration roundtrip and TMS mixins, shortcuts registration, alternate binding propagation and removal");
 Runtime.getRuntime().halt(0);
 }catch(Throwable e){e.printStackTrace();Runtime.getRuntime().halt(3);}}
}
