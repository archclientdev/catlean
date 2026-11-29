/*
 * CatLean — open-source Minecraft 1.21.11 client (deobfuscated reconstruction)
 * https://github.com/archclientdev/catlean
 * Copyright (C) 2026 archclientdev
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * Decompiled with CFR 0.152 from catlean_1.21.11-v0.1.2; obfuscated class
 * names have been restored to readable names (see docs/CLASS-MAPPING.md).
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program. If not, see <https://www.gnu.org/licenses/>.
 */
package su.catlean;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.security.Key;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.api.event.events.client.InputEvent;
import su.catlean.ModuleValue;
import su.catlean.ClickGuiScreen;
import su.catlean.gofra.Flow;
import su.catlean.gofra.Gofra;
import su.catlean.ServiceConfig;
import su.catlean.ReflectionUtil80;
import su.catlean.KeyCombiner;
import su.catlean.EntityUtil21;
import su.catlean.LegitStrafe;
import su.catlean.MoveFix;
import su.catlean.Avoid;
import su.catlean.WindHop;
import su.catlean.AntiKnockBack;
import su.catlean.BoatFly;
import su.catlean.ModuleBase;
import su.catlean.AntiPhase;
import su.catlean.Sprint;
import su.catlean.ElytraFreeze;
import su.catlean.WorldUtil03;
import su.catlean.AntiVoid;
import su.catlean.InfiniteElytra;
import su.catlean.ElytraRecast;
import su.catlean.LambdaFn16;
import su.catlean.ReflectionUtil88;
import su.catlean.AutoWeb;
import su.catlean.LambdaFn17;
import su.catlean.Blink;
import su.catlean.NoPush;
import su.catlean.Blocker;
import su.catlean.AntiWeb;
import su.catlean.HoleAnchor;
import su.catlean.HoleFiller;
import su.catlean.AutoSweetBerries;
import su.catlean.GuiMove;
import su.catlean.PopChams;
import su.catlean.PearlPhaseEsp;
import su.catlean.ProjectilePredict;
import su.catlean.BreakEsp;
import su.catlean.Aspect;
import su.catlean.Tracers;
import su.catlean.Search;
import su.catlean.DamageTint;
import su.catlean.HandChams;
import su.catlean.SkyLanterns;
import su.catlean.StorageEsp;
import su.catlean.NoCameraClip;
import su.catlean.WorldRenderer;
import su.catlean.VoidEsp;
import su.catlean.CrystalChams;
import su.catlean.NameTags;
import su.catlean.BuffEffect;
import su.catlean.HoleEsp;
import su.catlean.ViewModel;
import su.catlean.Particles;
import su.catlean.ThrowPetard;
import su.catlean.SwingAnimations;
import su.catlean.DamageParticles;
import su.catlean.FreeLook;
import su.catlean.Dismemberment;
import su.catlean.HitFx;
import su.catlean.PlayerEsp;
import su.catlean.Trajectories;
import su.catlean.XRay;
import su.catlean.FullBright;
import su.catlean.LogoutSpots;
import su.catlean.TotemAnimation;
import su.catlean.Test;
import su.catlean.ItemEsp;
import su.catlean.Speed;
import su.catlean.Criticals;
import su.catlean.MaceKiller;
import su.catlean.AutoDripstope;
import su.catlean.FlightEngine;
import su.catlean.AutoBuff;
import su.catlean.AutoCrystal;
import su.catlean.LevitationControl;
import su.catlean.LegitTotem;
import su.catlean.NoSlow;
import su.catlean.Spider;
import su.catlean.AnchorBind;
import su.catlean.Reach;
import su.catlean.ReverseStep;
import su.catlean.Aura;
import su.catlean.BowMinecart;
import su.catlean.Flight;
import su.catlean.AttributeSwap;
import su.catlean.EntitySpeed;
import su.catlean.AutoMine;
import su.catlean.Scaffold;
import su.catlean.Timer;
import su.catlean.Step;
import su.catlean.HighJump;
import su.catlean.MaceElytraTarget;
import su.catlean.CrystalBind;
import su.catlean.Phase;
import su.catlean.MoreKnockback;
import su.catlean.WaterSpeed;
import su.catlean.BowSpam;
import su.catlean.NoFall;
import su.catlean.TridentBoost;
import su.catlean.ElytraTarget;
import su.catlean.AutoNetheriteScrap;
import su.catlean.ReflectionInterop;
import su.catlean.ReflectionUtil129;
import su.catlean.Mc;
import su.catlean.InventoryManager;
import su.catlean.MessageAppend;
import su.catlean.NameProtect;
import su.catlean.AutoLeave;
import su.catlean.RPC;
import su.catlean.AutoEz;
import su.catlean.Offhand;
import su.catlean.Translator;
import su.catlean.ChestStealer;
import su.catlean.ItemScroller;
import su.catlean.PingSpoof;
import su.catlean.UI;
import su.catlean.ElytraReplace;
import su.catlean.Assistant;
import su.catlean.Spammer;
import su.catlean.Burrow;
import su.catlean.FastLatency;
import su.catlean.AutoGapple;
import su.catlean.AutoPotionBrew;
import su.catlean.AntiResourcePack;
import su.catlean.ElytraSwap;
import su.catlean.ReFiller;
import su.catlean.MiddleClick;
import su.catlean.MainhandTotem;
import su.catlean.AutoArmor;
import su.catlean.TeamCommunication;
import su.catlean.Quiver;
import su.catlean.EcExploit;
import su.catlean.Notifier;
import su.catlean.XCarry;
import su.catlean.TapeMouse;
import su.catlean.AutoTool;
import su.catlean.ExtraTab;
import su.catlean.ToolSaver;
import su.catlean.NoServerSlot;
import su.catlean.AutoTrader;
import su.catlean.ReflectionUtil167;
import su.catlean.BoxShrinker;
import su.catlean.FakePlayer;
import su.catlean.FreeCam;
import su.catlean.AutoBoneMeal;
import su.catlean.ActionRecorder;
import su.catlean.Nuker;
import su.catlean.SpeedMine;
import su.catlean.AntiHunger;
import su.catlean.Zoom;
import su.catlean.AutoMend;
import su.catlean.ChorusDelay;
import su.catlean.NoRender;
import su.catlean.Absorption;
import su.catlean.AutoSoup;
import su.catlean.PortalGodMode;
import su.catlean.PearlChaser;
import su.catlean.AntiAim;
import su.catlean.AutoWither;
import su.catlean.AirPlace;
import su.catlean.AutoLand;
import su.catlean.PerfectDelay;
import su.catlean.AutoTpaAccept;
import su.catlean.TraceThrough;
import su.catlean.MultiTask;
import su.catlean.AntiAttack;
import su.catlean.AutoEat;
import su.catlean.TpsSync;
import su.catlean.AutoAuth;
import su.catlean.AutoRespawn;
import su.catlean.ServerHelper;
import su.catlean.NoServerRotate;
import su.catlean.SoilRipper;
import su.catlean.AutoFish;
import su.catlean.AutoSign;
import su.catlean.NoInteract;
import su.catlean.NoDelay;
import su.catlean.AutoShear;
import su.catlean.SettingBase;
import su.catlean.IClientService;

public final class ConfigParser
implements IClientService {
    @NotNull
    public static final ConfigParser w;
    @NotNull
    private static final ArrayList Z;
    @NotNull
    private static ArrayList J;
    @NotNull
    private static final ArrayList p;
    private static boolean d;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map h;

    private ConfigParser() {
    }

    @NotNull
    public final ArrayList D() {
        return Z;
    }

    @NotNull
    public final ArrayList r() {
        return J;
    }

    public final void h(@NotNull ArrayList arrayList, short a10, short a11, int a12) {
        long l10 = ((long)a10 << 48 | (long)a11 << 48 >>> 16 | (long)a12 << 32 >>> 32) ^ a;
        Intrinsics.checkNotNullParameter(arrayList, (String)((Object)ConfigParser.a("e", (int)29870, (long)(0x445B51DCED6F42FDL ^ l10))));
        J = arrayList;
    }

    @NotNull
    public final ArrayList y() {
        return p;
    }

    private final boolean v(long l10) {
        l10 = a ^ l10;
        ModuleBase[] k9Array = new ModuleBase[ConfigParser.b("q", (int)26166, (long)(0x47C0BF8F0BF0F8ABL ^ l10))];
        k9Array[0] = ElytraTarget.S;
        k9Array[1] = BowMinecart.u;
        k9Array[WatermarkWidget] = ElytraFreeze.R;
        k9Array[3] = Dismemberment.N;
        k9Array[4] = ExtraTab.T;
        k9Array[5] = ThrowPetard.Q;
        k9Array[ConfigParser.b("q", (int)13268, (long)(0x165474476D622D70L ^ l10))] = AntiAim.c;
        k9Array[ConfigParser.b("q", (int)26740, (long)(0x700516F49277F6C2L ^ l10))] = VoidEsp.l;
        k9Array[ConfigParser.b("q", (int)4220, (long)(0x67AC57EC1A760E9CL ^ l10))] = Aspect.U;
        k9Array[ConfigParser.b("q", (int)12564, (long)(0x51C149C609F2FE8L ^ l10))] = Test.Q;
        k9Array[ConfigParser.b("q", (int)5303, (long)(0x4DB5CCF86F668A0FL ^ l10))] = NameProtect.s;
        k9Array[ConfigParser.b("q", (int)13382, (long)(0x1E286D78BBA42A81L ^ l10))] = AnchorBind.N;
        k9Array[ConfigParser.b("q", (int)11580, (long)(0x28822E8E91F0B3FFL ^ l10))] = Spider.g;
        k9Array[ConfigParser.b("q", (int)30193, (long)(0x45CA6C3B59D2EB74L ^ l10))] = Assistant.K;
        k9Array[ConfigParser.b("q", (int)19270, (long)(0x46FD5DA5B46B5582L ^ l10))] = AutoBoneMeal.u;
        k9Array[ConfigParser.b("q", (int)3838, (long)(0x19B9CDE9F364104BL ^ l10))] = PearlPhaseEsp.A;
        k9Array[ConfigParser.b("q", (int)1878, (long)(0x470193C649AD1984L ^ l10))] = AutoSweetBerries.P;
        k9Array[ConfigParser.b("q", (int)23255, (long)(0x5C5DB5794C5844BCL ^ l10))] = MaceElytraTarget.Q;
        k9Array[ConfigParser.b("q", (int)25947, (long)(0x889AE1DE2CC7B3DL ^ l10))] = DamageParticles.Y;
        k9Array[ConfigParser.b("q", (int)6526, (long)(0x792761B8C3B38796L ^ l10))] = InfiniteElytra.g;
        k9Array[ConfigParser.b("q", (int)31186, (long)(0x68720F013D9E73BL ^ l10))] = MoreKnockback.c;
        k9Array[ConfigParser.b("q", (int)6615, (long)(0x5FE4BA0359148771L ^ l10))] = EcExploit.u;
        k9Array[ConfigParser.b("q", (int)14866, (long)(0x5F3B48643E624C6L ^ l10))] = AntiAttack.y;
        k9Array[ConfigParser.b("q", (int)30943, (long)(0x221F6D9DF40FE648L ^ l10))] = MainhandTotem.A;
        k9Array[ConfigParser.b("q", (int)26825, (long)(0x40BD8BF03B62761FL ^ l10))] = ServerHelper.Q;
        k9Array[ConfigParser.b("q", (int)16438, (long)(0x71D8AAFC9A045EE1L ^ l10))] = BoatFly.t;
        k9Array[ConfigParser.b("q", (int)19759, (long)(0x506DCE5E7083D3CCL ^ l10))] = Zoom.B;
        k9Array[ConfigParser.b("q", (int)8625, (long)(0x217771E0DF74BF45L ^ l10))] = WindHop.N;
        k9Array[ConfigParser.b("q", (int)9827, (long)(0x77B2B8A16156B8E1L ^ l10))] = LegitStrafe.X;
        k9Array[ConfigParser.b("q", (int)4052, (long)(0x117BABCB200E916DL ^ l10))] = DamageTint.C;
        k9Array[ConfigParser.b("q", (int)6444, (long)(0x432524D16DEA87F9L ^ l10))] = FreeLook.i;
        k9Array[ConfigParser.b("q", (int)25924, (long)(0x17E95923D6AF7BB9L ^ l10))] = AutoNetheriteScrap.A;
        k9Array[ConfigParser.b("q", (int)17002, (long)(0x704090E3AA91DC8BL ^ l10))] = FastLatency.K;
        k9Array[ConfigParser.b("q", (int)14390, (long)(0x19886BF88BC626A6L ^ l10))] = PingSpoof.X;
        k9Array[ConfigParser.b("q", (int)27237, (long)(0x4BC1C3C7976274E5L ^ l10))] = AutoMend.W;
        k9Array[ConfigParser.b("q", (int)6765, (long)(0x5B0086060631840CL ^ l10))] = Blocker.K;
        k9Array[ConfigParser.b("q", (int)30504, (long)(0x4423598732FE958L ^ l10))] = AutoShear.s;
        k9Array[ConfigParser.b("q", (int)17275, (long)(0x633286ABFEDF5D88L ^ l10))] = SoilRipper.s;
        k9Array[ConfigParser.b("q", (int)2720, (long)(0x24F6009E85A01431L ^ l10))] = SwingAnimations.L;
        k9Array[ConfigParser.b("q", (int)13986, (long)(0x27DEE0B6E86FA840L ^ l10))] = Particles.b;
        k9Array[ConfigParser.b("q", (int)16860, (long)(0x5BE5A55DBC875F3AL ^ l10))] = AutoTrader.k;
        k9Array[ConfigParser.b("q", (int)975, (long)(0x1AE8C51A674A1D44L ^ l10))] = BuffEffect.d;
        k9Array[ConfigParser.b("q", (int)28934, (long)(0x23B264689AC0EF78L ^ l10))] = ActionRecorder.l;
        k9Array[ConfigParser.b("q", (int)7129, (long)(0x36478A68E0750504L ^ l10))] = AutoPotionBrew.C;
        k9Array[ConfigParser.b("q", (int)13647, (long)(0x13234EA98EB2AB3BL ^ l10))] = AutoLand.I;
        k9Array[ConfigParser.b("q", (int)17569, (long)(0x28353ADC5C3A5AC5L ^ l10))] = AntiKnockBack.Y;
        k9Array[ConfigParser.b("q", (int)29984, (long)(0x74306E7AD666EB56L ^ l10))] = ChestStealer.I;
        k9Array[ConfigParser.b("q", (int)1660, (long)(0x767D91B9212918D9L ^ l10))] = NoCameraClip.b;
        k9Array[ConfigParser.b("q", (int)26497, (long)(0x77D7F223BDA1F9ECL ^ l10))] = Avoid.C;
        k9Array[ConfigParser.b("q", (int)3052, (long)(0x20128907493F1576L ^ l10))] = BreakEsp.o;
        k9Array[ConfigParser.b("q", (int)12021, (long)(0x12DDFA39C65C3089L ^ l10))] = XRay.s;
        k9Array[ConfigParser.b("q", (int)1217, (long)(0x362BCCFD2F4F1A2EL ^ l10))] = ElytraRecast.N;
        k9Array[ConfigParser.b("q", (int)10171, (long)(0x4F9FD4CB8317B90AL ^ l10))] = LambdaFn17.q;
        k9Array[ConfigParser.b("q", (int)27683, (long)(0x6BFA193CB2EBF28CL ^ l10))] = GuiMove.t;
        k9Array[ConfigParser.b("q", (int)4296, (long)(0x8B451A5B3580E47L ^ l10))] = MoveFix.J;
        k9Array[ConfigParser.b("q", (int)14601, (long)(0x2F06DD166583279DL ^ l10))] = NoPush.y;
        k9Array[ConfigParser.b("q", (int)30772, (long)(0x47F713C5316B6693L ^ l10))] = Sprint.R;
        k9Array[ConfigParser.b("q", (int)23887, (long)(0x727AD657D4743A2L ^ l10))] = AttributeSwap.V;
        k9Array[ConfigParser.b("q", (int)24730, (long)(0x53C9AA183789FE14L ^ l10))] = AntiVoid.s;
        k9Array[ConfigParser.b("q", (int)28729, (long)(0x434558DC17946E86L ^ l10))] = AntiWeb.R;
        k9Array[ConfigParser.b("q", (int)937, (long)(0x4E192E9C3F979D23L ^ l10))] = FlightEngine.k;
        k9Array[ConfigParser.b("q", (int)29826, (long)(0x2316A2BE07F26A79L ^ l10))] = Flight.v;
        k9Array[ConfigParser.b("q", (int)1699, (long)(0x1AE585A875C11849L ^ l10))] = LevitationControl.e;
        k9Array[ConfigParser.b("q", (int)2292, (long)(0x3E1E83182ACA960EL ^ l10))] = Blink.B;
        k9Array[ConfigParser.b("q", (int)613, (long)(0x37E5BEE799569CE9L ^ l10))] = PopChams.T;
        k9Array[ConfigParser.b("q", (int)30858, (long)(0x425A8AC833B46641L ^ l10))] = NoFall.S;
        k9Array[ConfigParser.b("q", (int)19140, (long)(0x2B923F37CA70546EL ^ l10))] = NoSlow.M;
        k9Array[ConfigParser.b("q", (int)17100, (long)(0x37DF04052AAEDCB3L ^ l10))] = Phase.A;
        k9Array[ConfigParser.b("q", (int)31788, (long)(0x108E38BC481C62F6L ^ l10))] = ReverseStep.X;
        k9Array[ConfigParser.b("q", (int)10936, (long)(0x3B9D260725F83471L ^ l10))] = Speed.d;
        k9Array[ConfigParser.b("q", (int)29357, (long)(0xA16953C049BEC73L ^ l10))] = Step.o;
        k9Array[ConfigParser.b("q", (int)29724, (long)(0x48B1572E322A6A79L ^ l10))] = Timer.z;
        k9Array[ConfigParser.b("q", (int)28893, (long)(0x4E70E87C67A06E0DL ^ l10))] = WaterSpeed.K;
        k9Array[ConfigParser.b("q", (int)15119, (long)(0x2C5A19D13F55A5E8L ^ l10))] = Aura.B;
        k9Array[ConfigParser.b("q", (int)5904, (long)(0x3E78AFF45E4A0985L ^ l10))] = AutoCrystal.V;
        k9Array[ConfigParser.b("q", (int)12851, (long)(0x7AEF4B870BC02C92L ^ l10))] = Absorption.O;
        k9Array[ConfigParser.b("q", (int)23885, (long)(0x14B0C5F1F7C3CAL ^ l10))] = WorldUtil03.K;
        k9Array[ConfigParser.b("q", (int)30183, (long)(0x7FEC25434D8CEB8FL ^ l10))] = AutoWeb.s;
        k9Array[ConfigParser.b("q", (int)19077, (long)(0x60F4938763B2D4F0L ^ l10))] = MessageAppend.I;
        k9Array[ConfigParser.b("q", (int)21724, (long)(0x1B9F32997BEECA04L ^ l10))] = Criticals.B;
        k9Array[ConfigParser.b("q", (int)2888, (long)(0x2AECF4B6CA061585L ^ l10))] = HoleFiller.C;
        k9Array[ConfigParser.b("q", (int)12606, (long)(0x64CB4C505191AFEFL ^ l10))] = AutoBuff.m;
        k9Array[ConfigParser.b("q", (int)3032, (long)(0x1A4B19189384957AL ^ l10))] = BowSpam.O;
        k9Array[ConfigParser.b("q", (int)1767, (long)(0x3C326A6C4BA9981EL ^ l10))] = Reach.O;
        k9Array[ConfigParser.b("q", (int)22612, (long)(0x3DE024A3FB9C691L ^ l10))] = AutoWither.f;
        k9Array[ConfigParser.b("q", (int)17563, (long)(0x56C6D9F44F82DA5DL ^ l10))] = HighJump.M;
        k9Array[ConfigParser.b("q", (int)11333, (long)(0x691DA5ECB7C432FFL ^ l10))] = SkyLanterns.u;
        k9Array[ConfigParser.b("q", (int)23264, (long)(0x617B1DFAFB3E448FL ^ l10))] = AntiPhase.P;
        k9Array[ConfigParser.b("q", (int)22560, (long)(0x1288E189CFF6C65AL ^ l10))] = AutoGapple.r;
        k9Array[ConfigParser.b("q", (int)14004, (long)(0x74DCBB344F6BA85FL ^ l10))] = Burrow.y;
        k9Array[ConfigParser.b("q", (int)22658, (long)(0x273E399F213EC63FL ^ l10))] = LegitTotem.d;
        k9Array[ConfigParser.b("q", (int)27045, (long)(0x1B1FA05EDAE877C7L ^ l10))] = Offhand.t;
        k9Array[ConfigParser.b("q", (int)12797, (long)(0x4622FD85928DAF7BL ^ l10))] = LambdaFn16.W;
        k9Array[ConfigParser.b("q", (int)10197, (long)(0x3C4F68C595C9B951L ^ l10))] = AutoArmor.J;
        k9Array[ConfigParser.b("q", (int)9714, (long)(0x115ABD2AF35ABB00L ^ l10))] = AutoTool.o;
        k9Array[ConfigParser.b("q", (int)10423, (long)(0x3AE97EF63A3BB63FL ^ l10))] = ElytraSwap.P;
        k9Array[ConfigParser.b("q", (int)27742, (long)(0x55B93A0797DF2EAL ^ l10))] = InventoryManager.M;
        k9Array[ConfigParser.b("q", (int)5005, (long)(0x5F0DF4CFAFDE8D4DL ^ l10))] = ItemScroller.e;
        k9Array[ConfigParser.b("q", (int)3214, (long)(0x2A4D02D5E21120DL ^ l10))] = MiddleClick.g;
        k9Array[ConfigParser.b("q", (int)17255, (long)(0x51C69DB40C275D15L ^ l10))] = AutoMine.c;
        k9Array[ConfigParser.b("q", (int)18402, (long)(0x747ABE34FF47D914L ^ l10))] = NoServerSlot.O;
        k9Array[ConfigParser.b("q", (int)7065, (long)(0x7DDF1F73BDB70542L ^ l10))] = ReFiller.g;
        k9Array[ConfigParser.b("q", (int)26850, (long)(0x38BEB09D3C917606L ^ l10))] = ToolSaver.N;
        k9Array[ConfigParser.b("q", (int)9665, (long)(0x62FACC2210953B73L ^ l10))] = XCarry.r;
        k9Array[ConfigParser.b("q", (int)13602, (long)(0x795F57CFD361AB4BL ^ l10))] = AntiResourcePack.v;
        k9Array[ConfigParser.b("q", (int)5970, (long)(0x367539141CCB89FFL ^ l10))] = UI.e;
        k9Array[ConfigParser.b("q", (int)9144, (long)(0xB87DD7E776CBDC3L ^ l10))] = ReflectionUtil88.V;
        k9Array[ConfigParser.b("q", (int)22196, (long)(0x530C74E363B4C80AL ^ l10))] = EntityUtil21.y;
        k9Array[ConfigParser.b("q", (int)30033, (long)(0x5A668030CDDEEB8EL ^ l10))] = TeamCommunication.f;
        k9Array[ConfigParser.b("q", (int)22198, (long)(0x78744FBDB2594874L ^ l10))] = Notifier.O;
        k9Array[ConfigParser.b("q", (int)8892, (long)(0x6B77EA77D275BC17L ^ l10))] = RPC.x;
        k9Array[ConfigParser.b("q", (int)31955, (long)(0x5DE84C0111556219L ^ l10))] = Spammer.r;
        k9Array[ConfigParser.b("q", (int)13661, (long)(0x2F8241EF04A22B2EL ^ l10))] = TapeMouse.q;
        k9Array[ConfigParser.b("q", (int)9728, (long)(0x33476B8966B73898L ^ l10))] = Translator.c;
        k9Array[ConfigParser.b("q", (int)13428, (long)(0x19AA74309ACA2A1AL ^ l10))] = AirPlace.b;
        k9Array[ConfigParser.b("q", (int)4966, (long)(0x6523B8CE20FA0DEFL ^ l10))] = ElytraReplace.t;
        k9Array[ConfigParser.b("q", (int)24280, (long)(0x1700C731E880C0B8L ^ l10))] = AntiHunger.q;
        k9Array[ConfigParser.b("q", (int)30543, (long)(0x2CC56B203BD1E9C2L ^ l10))] = AutoAuth.N;
        k9Array[ConfigParser.b("q", (int)29319, (long)(0x6A16E55C09B96CD5L ^ l10))] = AutoFish.q;
        k9Array[ConfigParser.b("q", (int)11942, (long)(0x103A7419BEB8B035L ^ l10))] = AutoRespawn.v;
        k9Array[ConfigParser.b("q", (int)4826, (long)(0x12DF674FBAA20CA2L ^ l10))] = AutoTpaAccept.g;
        k9Array[ConfigParser.b("q", (int)3051, (long)(0x2C49BB40D9B69572L ^ l10))] = ChorusDelay.o;
        k9Array[ConfigParser.b("q", (int)26371, (long)(0x20CFCDE37D9DF99FL ^ l10))] = MultiTask.K;
        k9Array[ConfigParser.b("q", (int)4507, (long)(0x3B068DB58638FF1L ^ l10))] = NoDelay.R;
        k9Array[ConfigParser.b("q", (int)3218, (long)(0x2C1A0C9EC6AF9229L ^ l10))] = TraceThrough.I;
        k9Array[ConfigParser.b("q", (int)27394, (long)(0x1E499C40313475F3L ^ l10))] = NoServerRotate.c;
        k9Array[ConfigParser.b("q", (int)4575, (long)(0x36C214DE79C0F40L ^ l10))] = PerfectDelay.g;
        k9Array[ConfigParser.b("q", (int)12865, (long)(0x22BC17AC7792C98L ^ l10))] = PortalGodMode.n;
        k9Array[ConfigParser.b("q", (int)2868, (long)(0x159D8A62BE0015B5L ^ l10))] = SpeedMine.m;
        k9Array[ConfigParser.b("q", (int)1908, (long)(0x6C6DFF2FEF8D99EAL ^ l10))] = AutoSign.M;
        k9Array[ConfigParser.b("q", (int)2546, (long)(0x6A7647D4FA249717L ^ l10))] = FakePlayer.i;
        k9Array[ConfigParser.b("q", (int)21710, (long)(0x58D31C9326FE4A67L ^ l10))] = FreeCam.N;
        k9Array[ConfigParser.b("q", (int)29645, (long)(0x68E237D0E976ED5BL ^ l10))] = NoRender.g;
        k9Array[ConfigParser.b("q", (int)21335, (long)(0x2DD792B65091CDC5L ^ l10))] = Nuker.l;
        k9Array[ConfigParser.b("q", (int)20638, (long)(0x1B3412EFC0DCEF9L ^ l10))] = PearlChaser.N;
        k9Array[ConfigParser.b("q", (int)15523, (long)(0x5C6837A71388A2F0L ^ l10))] = Scaffold.o;
        k9Array[ConfigParser.b("q", (int)22017, (long)(0x19FF05F026684876L ^ l10))] = CrystalChams.w;
        k9Array[ConfigParser.b("q", (int)19934, (long)(0x238824AA2AE4D31FL ^ l10))] = FullBright.n;
        k9Array[ConfigParser.b("q", (int)29497, (long)(0x2F38B9C574DBEDC7L ^ l10))] = HandChams.c;
        k9Array[ConfigParser.b("q", (int)9771, (long)(0x338FDFAABD06B8F8L ^ l10))] = HitFx.A;
        k9Array[ConfigParser.b("q", (int)9869, (long)(0x55108CD1D003841L ^ l10))] = TotemAnimation.y;
        k9Array[ConfigParser.b("q", (int)8328, (long)(0x1225BECC598B3E77L ^ l10))] = Trajectories.B;
        k9Array[ConfigParser.b("q", (int)13604, (long)(0x21D1C8A9C9D5ABDCL ^ l10))] = ViewModel.f;
        k9Array[ConfigParser.b("q", (int)32238, (long)(0x737BBF48F80FE34DL ^ l10))] = WorldRenderer.Q;
        k9Array[ConfigParser.b("q", (int)23228, (long)(0x70B50FAD0E70C41CL ^ l10))] = HoleAnchor.q;
        k9Array[ConfigParser.b("q", (int)8620, (long)(0x41EFFFC1072DBFDDL ^ l10))] = CrystalBind.K;
        k9Array[ConfigParser.b("q", (int)14457, (long)(0x7B8C460B84742695L ^ l10))] = Search.w;
        k9Array[ConfigParser.b("q", (int)6474, (long)(0x1CD45BB9100F07F6L ^ l10))] = HoleEsp.m;
        k9Array[ConfigParser.b("q", (int)14126, (long)(0x437E79F261E0A94DL ^ l10))] = EntitySpeed.b;
        k9Array[ConfigParser.b("q", (int)26824, (long)(0x6B3854C2325AF6B1L ^ l10))] = ItemEsp.o;
        k9Array[ConfigParser.b("q", (int)26027, (long)(0x5A3F3D316944FB65L ^ l10))] = LogoutSpots.l;
        k9Array[ConfigParser.b("q", (int)22840, (long)(0x797664F80D16C78FL ^ l10))] = AutoDripstope.X;
        k9Array[ConfigParser.b("q", (int)22288, (long)(0xD879B90F345C9E5L ^ l10))] = TpsSync.v;
        k9Array[ConfigParser.b("q", (int)10310, (long)(0x18B3EEEE7CEBB6E8L ^ l10))] = BoxShrinker.M;
        k9Array[ConfigParser.b("q", (int)19365, (long)(0x7F8C3BA3A8D0D552L ^ l10))] = AutoLeave.K;
        k9Array[ConfigParser.b("q", (int)15064, (long)(0x102B38FAF75B2404L ^ l10))] = AutoSoup.i;
        k9Array[ConfigParser.b("q", (int)23662, (long)(0xED6EF27A28F42C2L ^ l10))] = AutoEat.s;
        k9Array[ConfigParser.b("q", (int)4049, (long)(0x129E3C3B8C47113FL ^ l10))] = NameTags.t;
        k9Array[ConfigParser.b("q", (int)15495, (long)(0x9478F0C395B2277L ^ l10))] = ProjectilePredict.z;
        k9Array[ConfigParser.b("q", (int)24384, (long)(0x3104F184837FC1F3L ^ l10))] = PlayerEsp.y;
        k9Array[ConfigParser.b("q", (int)10796, (long)(0x778BAB5C863B3451L ^ l10))] = StorageEsp.A;
        k9Array[ConfigParser.b("q", (int)25058, (long)(0x367CAB75B1727F2AL ^ l10))] = Tracers.f;
        k9Array[ConfigParser.b("q", (int)3401, (long)(0x251C31FA568793D2L ^ l10))] = NoInteract.e;
        k9Array[ConfigParser.b("q", (int)25483, (long)(0x314FC8389BA67DE7L ^ l10))] = AutoEz.C;
        k9Array[ConfigParser.b("q", (int)25026, (long)(0x7E76FEB172A47F72L ^ l10))] = MaceKiller.K;
        k9Array[ConfigParser.b("q", (int)662, (long)(0x14157B68F5231C3EL ^ l10))] = TridentBoost.I;
        k9Array[ConfigParser.b("q", (int)7546, (long)(0x33BB31344C9A03B5L ^ l10))] = Quiver.I;
        return J.addAll((Collection)CollectionsKt.listOf(k9Array));
    }

    /*
     * Exception decompiling
     */
    public final void Y(long var1Fixall) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [6[DOLOOP]], but top level block is 7[WHILELOOP]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public final void u(@Nullable ServiceConfig prevConfig, long a10) {
        long l10 = a10 = a ^ a10;
        long l11 = l10 ^ 0x45DCB8059898L;
        long l12 = l10 ^ 0x23E02FBBDEFFL;
        long l13 = l10 ^ 0x16A79E0001B2L;
        Iterable iterable = J;
        boolean bl2 = false;
        for (Object t10 : iterable) {
            block23: {
                Boolean bl3;
                ModuleBase k92;
                block22: {
                    Boolean bl4;
                    block21: {
                        block20: {
                            ReflectionUtil167 x62;
                            Object object;
                            block28: {
                                ReflectionUtil167 x63;
                                Object v62;
                                block19: {
                                    Iterable iterable2;
                                    Object object2;
                                    block27: {
                                        ModuleValue bj2;
                                        List list;
                                        block26: {
                                            ModuleValue bj3;
                                            Object v32;
                                            block18: {
                                                Iterable iterable3;
                                                block25: {
                                                    List list2;
                                                    ServiceConfig hs2;
                                                    block24: {
                                                        k92 = (ModuleBase)t10;
                                                        boolean bl5 = false;
                                                        if (a10 <= 0L) break;
                                                        hs2 = prevConfig;
                                                        if (a10 < 0L) break block24;
                                                        if (hs2 == null) break block20;
                                                        hs2 = prevConfig;
                                                    }
                                                    iterable3 = list2 = hs2.M();
                                                    if (a10 < 0L) break block25;
                                                    if (iterable3 == null) break block20;
                                                    iterable3 = list2;
                                                }
                                                list = iterable3;
                                                boolean bl6 = false;
                                                block11: for (Object t11 : list) {
                                                    v32 = t11;
                                                    do {
                                                        object2 = v32;
                                                        boolean bl7 = false;
                                                        if (!Intrinsics.areEqual(k92.D(), ((ModuleValue)object2).k())) continue block11;
                                                        v32 = t11;
                                                    } while (a10 <= 0L);
                                                    break block18;
                                                }
                                                v32 = null;
                                            }
                                            bj2 = bj3 = (ModuleValue)v32;
                                            if (a10 < 0L) break block26;
                                            if (bj2 == null) break block20;
                                            bj2 = bj3;
                                        }
                                        iterable2 = list = bj2.a();
                                        if (a10 <= 0L) break block27;
                                        if (iterable2 == null) break block20;
                                        iterable2 = list;
                                    }
                                    object = iterable2;
                                    boolean bl8 = false;
                                    object2 = object.iterator();
                                    block13: while (object2.hasNext()) {
                                        Object e10 = object2.next();
                                        v62 = e10;
                                        do {
                                            ReflectionUtil167 x64 = v62;
                                            boolean bl9 = false;
                                            if (!Intrinsics.areEqual(x64.d(), ConfigParser.a("e", (int)13582, (long)(0x6303B293400FDAE0L ^ a10)))) continue block13;
                                            v62 = e10;
                                        } while (a10 < 0L);
                                        break block19;
                                    }
                                    v62 = null;
                                }
                                x62 = x63 = (ReflectionUtil167)v62;
                                if (a10 < 0L) break block28;
                                if (x62 == null) break block20;
                                x62 = x63;
                            }
                            object = x62.n();
                            try {
                                Object object3 = object;
                                if (a10 >= 0L) {
                                    if (object3 == null) break block20;
                                    object3 = object;
                                }
                                bl4 = Boolean.parseBoolean((String)object3);
                                break block21;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-6643767300046199768L, (long)a10);
                            }
                        }
                        bl4 = null;
                    }
                    bl3 = bl4;
                    try {
                        try {
                            Gofra.INSTANCE.unplug(k92);
                            if (a10 <= 0L || !k92.Z(l12)) break block22;
                            Gofra.INSTANCE.plug(k92);
                            if (a10 < 0L || Intrinsics.areEqual(k92.Z(l12), bl3)) break block23;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-6643767300046199768L, (long)a10);
                        }
                        k92.n(l13);
                        break block23;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-6643767300046199768L, (long)a10);
                    }
                }
                try {
                    try {
                        if (a10 < 0L || prevConfig == null || a10 < 0L || Intrinsics.areEqual(k92.Z(l12), bl3)) break block23;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-6643767300046199768L, (long)a10);
                    }
                    k92.a(l11);
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-6643767300046199768L, (long)a10);
                }
            }
            if (a10 >= 0L) continue;
            break;
        }
    }

    public static void G(ConfigParser sj2, ServiceConfig hs2, long l10, int n10, Object object) {
        long l11 = (l10 = a ^ l10) ^ 0x7D19571AE619L;
        if ((n10 & 1) != 0) {
            hs2 = null;
        }
        sj2.u(hs2, l11);
    }

    /*
     * Unable AutoArmor fully structure code
     * Enabled force condition propagation
     * Lifted jumps AutoArmor return sites
     */
    public final void g(short a, @NotNull String moduleId, short a, int a, @NotNull String RotationUtil) {
        block9: {
            block10: {
                var6_6 = ((long)a << 48 | (long)a << 48 >>> 16 | (long)a << 32 >>> 32) ^ ConfigParser.a;
                Intrinsics.checkNotNullParameter(moduleId, (String)ConfigParser.a("e", (int)7910, (long)(9206499294011976926L ^ var6_6)));
                Intrinsics.checkNotNullParameter(RotationUtil, (String)ConfigParser.a("e", (int)19310, (long)(3354250664952904020L ^ var6_6)));
                var9_7 = ConfigParser.J;
                var10_8 = false;
                var11_9 = var9_7;
                var12_10 = new ArrayList<E>();
                var13_11 = false;
                var14_13 = var11_9.iterator();
                var8_15 = ReflectionInterop.a("A", (long)-4710601413458969370L, (long)var6_6);
                block4: while (var14_13.hasNext()) {
                    var15_16 = var14_13.next();
                    EnumHolder135 /* !! */  = var15_16;
                    do {
                        block11: {
                            var16_17 = (ModuleBase)EnumHolder135 /* !! */ ;
                            var17_18 = false;
                            try {
                                try {
                                    if (a < 0) break block9;
                                    Proxy = Intrinsics.areEqual(var16_17.D(), moduleId);
                                    if (var8_15 == false) break block10;
                                    if (var8_15 == false) break block11;
                                }
                                catch (NumberFormatException ShaderManager) {
                                    throw ReflectionInterop.a("A", (Object)ShaderManager, (long)-4747213318628771334L, (long)var6_6);
                                }
                                if (!Proxy) continue block4;
                            }
                            catch (NumberFormatException Internal36) {
                                throw ReflectionInterop.a("A", (Object)Internal36, (long)-4747213318628771334L, (long)var6_6);
                            }
                            var12_10.add(var15_16);
                        }
                        if (var8_15 != false) continue block4;
                        EnumHolder135 /* !! */  = (T)new int[3];
                    } while (a >= 0);
                    ReflectionInterop.a("A", EnumHolder135 /* !! */ , (long)-4695376501724775059L, (long)var6_6);
                    break;
                }
                var9_7 = (List)var12_10;
                Proxy = false;
            }
            var10_8 = Proxy;
        }
        block6: for (Collection<T> var12_10 : var9_7) lbl-1000:
        // WatermarkWidget sources

        {
            while (true) {
                var13_12 = (ModuleBase)var12_10;
                var14_14 = false;
                var15_16 = var13_12.B();
                if (var8_15 == false) return;
                var16_17 = var15_16.iterator();
                while (var16_17.hasNext()) {
                    var17_19 = var16_17.next();
                    var18_20 = (SettingBase)var17_19;
                    var19_21 = false;
                    if (!Intrinsics.areEqual(var18_20.M(), RotationUtil)) continue;
                    break;
                }
                if (var8_15 != false) continue block6;
                break;
            }
            break;
        }
        ** while (a < 0)
lbl64:
        // 1 sources

    }

    @Nullable
    public final ModuleBase k(long a10, @NotNull String id2) {
        ModuleBase k92;
        block8: {
            boolean bl2;
            block10: {
                block9: {
                    Object v12;
                    CallSite callSite;
                    block7: {
                        a10 = a ^ a10;
                        CallSite callSite2 = ReflectionInterop.a("A", (long)4061910271903578648L, (long)a10);
                        Intrinsics.checkNotNullParameter(id2, (String)((Object)ConfigParser.a("e", (int)8424, (long)(0x1011346D816D42FL ^ a10))));
                        Iterable iterable = J;
                        Iterator iterator2 = iterable.iterator();
                        callSite = callSite2;
                        block4: while (iterator2.hasNext()) {
                            v12 = iterator2.next();
                            block5: while (true) {
                                Object var7_6;
                                Object v22 = var7_6 = v12;
                                do {
                                    ModuleBase k93 = v22;
                                    boolean bl3 = false;
                                    if (!Intrinsics.areEqual(k93.D(), id2)) continue block4;
                                    v12 = var7_6;
                                    if (a10 <= 0L) continue block5;
                                } while (callSite == false);
                                break;
                            }
                            break block7;
                        }
                        v12 = null;
                    }
                    try {
                        try {
                            k92 = v12;
                            if (ReflectionInterop.a("A", (long)4094759053911080377L, (long)a10) != null) break block8;
                            if (callSite == false) break block9;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)4098517023240322820L, (long)a10);
                        }
                        bl2 = false;
                        break block10;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)4098517023240322820L, (long)a10);
                    }
                }
                bl2 = true;
            }
            ReflectionInterop.a("A", (boolean)bl2, (long)4177938538516166226L, (long)a10);
        }
        return k92;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps AutoArmor return sites
     */
    @Flow
    private final void I(InputEvent inputEvent) {
        int n10;
        int n11;
        Iterable iterable;
        CallSite callSite;
        int n12;
        int n13;
        int n14;
        long l10;
        int n15;
        int n16;
        int n17;
        int n18;
        int n19;
        int n20;
        int n21;
        int n22;
        int n23;
        long l11;
        block59: {
            block57: {
                MinecraftClient minecraftClient;
                block58: {
                    InputEvent inputEvent2;
                    block56: {
                        block53: {
                            block54: {
                                block51: {
                                    block52: {
                                        block50: {
                                            long l12 = l11 = a ^ 0x48CE5CB19B56L;
                                            long l13 = l12 ^ 0x7F8D933178CEL;
                                            n23 = (int)(l13 >>> 32);
                                            n22 = (int)(l13 << 32 >>> 40);
                                            n21 = (int)(l13 << 56 >>> 56);
                                            long l14 = l12 ^ 0x567573F0E50BL;
                                            n20 = (int)(l14 >>> 48);
                                            n19 = (int)(l14 << 16 >>> 48);
                                            n18 = (int)(l14 << 32 >>> 32);
                                            long l15 = l12 ^ 0x771B1BD4DD5BL;
                                            n17 = (int)(l15 >>> 48);
                                            n16 = (int)(l15 << 16 >>> 48);
                                            n15 = (int)(l15 << 32 >>> 32);
                                            l10 = l12 ^ 0x167C1104623CL;
                                            long l16 = l12 ^ 0x4FFEA3545EA8L;
                                            n14 = (int)(l16 >>> 56);
                                            n13 = (int)(l16 << 8 >>> 32);
                                            n12 = (int)(l16 << 40 >>> 40);
                                            callSite = ReflectionInterop.a("A", (long)-5848524736076732449L, (long)l11);
                                            try {
                                                try {
                                                    inputEvent2 = inputEvent;
                                                    if (callSite != false) break block50;
                                                    if (inputEvent2.getKey() == -1) return;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5879864436305237630L, (long)l11);
                                                }
                                                inputEvent2 = inputEvent;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5879864436305237630L, (long)l11);
                                            }
                                        }
                                        try {
                                            try {
                                                if (callSite != false) break block51;
                                                if (inputEvent2.getAction() != InputEvent.Action.Hold) break block52;
                                                return;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5879864436305237630L, (long)l11);
                                            }
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5879864436305237630L, (long)l11);
                                        }
                                    }
                                    inputEvent2 = inputEvent;
                                }
                                try {
                                    block55: {
                                        try {
                                            try {
                                                try {
                                                    if (callSite != false) break block53;
                                                    if (inputEvent2.getDevice() != InputEvent.Device.Mouse) break block54;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5879864436305237630L, (long)l11);
                                                }
                                                if (inputEvent.getAction() != InputEvent.Action.Press) break block55;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5879864436305237630L, (long)l11);
                                            }
                                            p.add(inputEvent.getKey());
                                            if (callSite == false) break block54;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5879864436305237630L, (long)l11);
                                        }
                                    }
                                    p.clear();
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5879864436305237630L, (long)l11);
                                }
                            }
                            inputEvent2 = inputEvent;
                        }
                        try {
                            try {
                                if (callSite != false) break block56;
                                if (inputEvent2.getKey() != UI.e.E((byte)n14, n13, n12).y()) break block57;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5879864436305237630L, (long)l11);
                            }
                            inputEvent2 = inputEvent;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5879864436305237630L, (long)l11);
                        }
                    }
                    try {
                        try {
                            try {
                                if (inputEvent2.getAction() != InputEvent.Action.Press) break block57;
                                minecraftClient = Mc.H((short)n17, (short)n16, n15);
                                if (callSite != false) break block58;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5879864436305237630L, (long)l11);
                            }
                            if (minecraftClient.currentScreen != null) break block57;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5879864436305237630L, (long)l11);
                        }
                        minecraftClient = Mc.H((short)n17, (short)n16, n15);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5879864436305237630L, (long)l11);
                    }
                }
                minecraftClient.setScreen((Screen)ClickGuiScreen.D);
            }
            iterable = J;
            n11 = 0;
            Iterable iterable2 = iterable;
            Collection collection = new ArrayList();
            boolean bl2 = false;
            Iterator iterator2 = iterable2.iterator();
            while (iterator2.hasNext()) {
                boolean bl3;
                Object t10;
                block62: {
                    block61: {
                        block60: {
                            t10 = iterator2.next();
                            ModuleBase k92 = (ModuleBase)t10;
                            boolean bl4 = false;
                            try {
                                try {
                                    try {
                                        n10 = k92.E((byte)n14, n13, n12).y();
                                        if (callSite != false) break block59;
                                        if (callSite != false) break block60;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5879864436305237630L, (long)l11);
                                    }
                                    if (n10 != inputEvent.getKey()) break block61;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5879864436305237630L, (long)l11);
                                }
                                bl3 = Intrinsics.areEqual(k92, UI.e);
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5879864436305237630L, (long)l11);
                            }
                        }
                        try {
                            if (callSite != false) break block62;
                            if (bl3) break block61;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5879864436305237630L, (long)l11);
                        }
                        bl3 = true;
                        break block62;
                    }
                    bl3 = false;
                }
                if (!bl3) continue;
                collection.add(t10);
                if (callSite == false) continue;
                break;
            }
            iterable = (List)collection;
            n10 = 0;
        }
        n11 = n10;
        for (Collection collection : iterable) {
            block64: {
                ModuleBase k93 = (ModuleBase)((Object)collection);
                boolean bl5 = false;
                ConfigParser sj2 = w;
                boolean bl6 = false;
                try {
                    block65: {
                        try {
                            try {
                                block63: {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    if (callSite != false) return;
                                                    if (k93.E((byte)n14, n13, n12).J()) break block63;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5879864436305237630L, (long)l11);
                                                }
                                                if (inputEvent.getAction() != InputEvent.Action.Press) break block64;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5879864436305237630L, (long)l11);
                                            }
                                            if (Mc.H((short)((short)n17), (short)((short)n16), (int)n15).currentScreen != null) break block64;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5879864436305237630L, (long)l11);
                                        }
                                        k93.o((short)n20, (char)n19, n18);
                                        if (callSite == false) break block64;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5879864436305237630L, (long)l11);
                                    }
                                }
                                if (inputEvent.getAction() != InputEvent.Action.Press) break block65;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5879864436305237630L, (long)l11);
                            }
                            k93.N(l10);
                            if (callSite == false) break block64;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5879864436305237630L, (long)l11);
                        }
                    }
                    k93.l(n23, n22, (byte)n21);
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5879864436305237630L, (long)l11);
                }
            }
            if (callSite == false) continue;
            return;
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        ConfigParser.a = KeyCombiner.a(1377533610373994160L, 2985329476324934071L, MethodHandles.lookup().lookupClass()).a(202060519505580L);
                        EnumHolder135 = var20 = ConfigParser.a ^ 113538871076796L;
                        var22Fixall = EnumHolder135 ^ 93853925603210L;
                        var24_2 = EnumHolder135 ^ 115097264229721L;
                        var26_3 = EnumHolder135 ^ 83776882235225L;
                        ConfigParser.e = new HashMap<K, V>(13);
                        ReflectionInterop.a("A", (boolean)false, (long)1344829023932268756L, (long)var20);
                        var11_4 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        Proxy = SecretKeyFactory.getInstance("DES");
                        ShaderManager = new byte[8];
                        Internal36 = ShaderManager;
                        ShaderManager[0] = (byte)(var20 >>> 56);
                        for (var12_5 = 1; var12_5 < 8; ++var12_5) {
                            Internal36 = Internal36;
                            Internal36[var12_5] = (byte)(var20 << var12_5 * 8 >>> 56);
                        }
                        var11_4.init(WatermarkWidget, (Key)Proxy.generateSecret(new DESKeySpec(Internal36)), new IvParameterSpec(new byte[8]));
                        var18_6 = new String[8];
                        var16_7 = 0;
                        var15_8 = "\u00af\u0018\u00be|\u0099$MLu\u0006\u00fd\u000f\u00c1\u0019\u00d7\u00bc8\u0004&\u00b6\u008d8z\u0081\u00e77m*\u00f3\u0015\u00cblr\u00eb;\u000b\u008aT\u009f\u00f9\u0005\u00a9\u00df\u00a1bJO\u00b0@\u0091\u007fwD\u0093\u00ea\u00f4d(O\u0093\u001e\u00e5\u0001\u00fc\u00e6)\u00a3\u00d7\n\u00a3C\u00e9\u009a d\u0091\u00adl\u00f7cW=\u00ae\u00cc\u00a8RFf\u00b6\u0087\u008f_\u00ebxf\u00c9\u00ef\u0098\u0081\\i\u00ed\u00f1\u00add'\u0010%p\u000e\u00dc6`I\u009a\u00c7r\u00dc\u00f5\u0016|\u009b\u0081\u0010\u0097.\u009e\u00fa~\u008eb\u0017\u0090\u00179v\u0000Nl\u00a5\u0010\u00ee\u0095B\u00a0[~\u00ef\u00f7\u00ee\u00c0\u008f\u008dhy3\u00a1";
                        var17_9 = "\u00af\u0018\u00be|\u0099$MLu\u0006\u00fd\u000f\u00c1\u0019\u00d7\u00bc8\u0004&\u00b6\u008d8z\u0081\u00e77m*\u00f3\u0015\u00cblr\u00eb;\u000b\u008aT\u009f\u00f9\u0005\u00a9\u00df\u00a1bJO\u00b0@\u0091\u007fwD\u0093\u00ea\u00f4d(O\u0093\u001e\u00e5\u0001\u00fc\u00e6)\u00a3\u00d7\n\u00a3C\u00e9\u009a d\u0091\u00adl\u00f7cW=\u00ae\u00cc\u00a8RFf\u00b6\u0087\u008f_\u00ebxf\u00c9\u00ef\u0098\u0081\\i\u00ed\u00f1\u00add'\u0010%p\u000e\u00dc6`I\u009a\u00c7r\u00dc\u00f5\u0016|\u009b\u0081\u0010\u0097.\u009e\u00fa~\u008eb\u0017\u0090\u00179v\u0000Nl\u00a5\u0010\u00ee\u0095B\u00a0[~\u00ef\u00f7\u00ee\u00c0\u008f\u008dhy3\u00a1".length();
                        var14_10 = 16;
                        var13_11 = -1;
lbl25:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil156 = ++var13_11;
                            EnumHolder136 = var15_8.substring(ReflectionUtil156, ReflectionUtil156 + var14_10);
                            EnumHolder137 = -1;
                            break block18;
                            break;
                        }
lbl30:
                        // 1 sources

                        while (true) {
                            var18_6[var16_7++] = ConfigParser.a(var19_12).intern();
                            if ((var13_11 += var14_10) < var17_9) {
                                var14_10 = var15_8.charAt(var13_11);
                                ** continue;
                            }
                            var15_8 = "U\u00b2\u00f0D\u00bcg\u00bc\u0087\u00c4\u0090\u009fgn-s\u00e5\u0010U7\u00c1\u00e0j\u00ac\u00d9h\u0092\u00e9:\u0082\u0093cK\u00ab";
                            var17_9 = "U\u00b2\u00f0D\u00bcg\u00bc\u0087\u00c4\u0090\u009fgn-s\u00e5\u0010U7\u00c1\u00e0j\u00ac\u00d9h\u0092\u00e9:\u0082\u0093cK\u00ab".length();
                            var14_10 = 16;
                            var13_11 = -1;
lbl39:
                            // WatermarkWidget sources

                            while (true) {
                                ReflectionUtil157 = ++var13_11;
                                EnumHolder136 = var15_8.substring(ReflectionUtil157, ReflectionUtil157 + var14_10);
                                EnumHolder137 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl44:
                        // 1 sources

                        while (true) {
                            var18_6[var16_7++] = ConfigParser.a(var19_12).intern();
                            if ((var13_11 += var14_10) < var17_9) {
                                var14_10 = var15_8.charAt(var13_11);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_12 = var11_4.doFinal(EnumHolder136.getBytes("ISO-8859-1"));
                    switch (EnumHolder137) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl56:
                        // 1 sources

                        ** continue;
                    }
                }
                ConfigParser.b = var18_6;
                ConfigParser.c = new String[8];
                ConfigParser.h = new HashMap<K, V>(13);
                var0_13 = Cipher.getInstance("DES/CBC/NoPadding");
                RenderUtil08 = SecretKeyFactory.getInstance("DES");
                ItemUtil10 = new byte[8];
                v10 = ItemUtil10;
                ItemUtil10[0] = (byte)(var20 >>> 56);
                for (var1_14 = 1; var1_14 < 8; ++var1_14) {
                    v10 = v10;
                    v10[var1_14] = (byte)(var20 << var1_14 * 8 >>> 56);
                }
                var0_13.init(WatermarkWidget, (Key)RenderUtil08.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
                var6_15 = new long[162];
                var3_16 = 0;
                var4_17 = "_\u00f8\u009f*\u00cb\u0088\u00c1\u00e2\u001d?\u008a~u\f\u00f3\u00d8\u00cb\u0004\u00f7\u0018\u00e4*k\u00f6\u001ef\u00af\u001a(]\u00cd\u008e\u00f7f\u00ed4\u00e3\u00fe\u0080\u00f6f\u00a9\u00fcE\u00e2RB\u00bf\u00d8%WatermarkWidget\u00e0\u00da\u0000w\u0018\u0018x\u00f0\u00eeuE\u00fa\u00e7\u0000\b\u0015i\u00eah\u00c0\u0089a\u00b5\u00eb\u00dd\u001c\u00fe\u00fd\u00d1\u008a\u001b\u00e2J\u00ca\u00a4\u0011\u009ece\u00e8\u0002\u00cd\u00b0ZaI\u000f\u00b7\u00ecA1w\u0006\u00dew\u008fpL\u009e\u00ae$\u00c5\u00e0\u00f1\u00f92\u00a7\u00b3&\u00a3I\u0096\u0080Y%\u00e3'\u00f7\u00a36^s+5\u0083\u00aecW\u0005\u00b2(\u00b1>\u00e7o/G\u00dd\u00ea2\u000f\u00b3\u00c4\u00e7\u00c0.9\u00b8\u00b6G\u00e7\u00f8&\u00b1\u0000\u00be\u00d0\u00f0\u00d4\u00c8\u0096\b\u00c5\u001a\u00e9\u00af~\u000b^i\u00ff!\u008a\u00a7\u00f0aH\u00a6\u00b5\u00a4n\u00a5/~[a\u00c7\u00c0\u00f0\u0095\u00b2\u008e\u00fd\u001f\u0006a\u00e9\u00dc\\\u00a7\u00f8\u008b\u00ccS\u00e0.t+s\u0088k2r\u00e33\u00ab5~\u00ed?\u00bd\u0088C\u00f0k\u000f\u0000M\u0006\u00a1\u00da\u00e9w\u00e6E\u00d6$\u0006`\u007fT)UO\u000fJ>!a\rM\u0090\u009c~\u0095[\u00ae;h\u00e2\u00ebZ\u00b1r\u00e7\\\u00d9\u00cb\u00b7\u000e:}V9\u00f8\u0097\u00d5\u001b\u0016\u008e\u0003\u00d7\u0017\u00d4\u00d8\u00df\u000b\u00db?\u0014\u00cfk\u00d4\u00ee\OBFSTR\u00dc\u00f9\u00b0\u0082\u00ef+\u00a81\u00fb\u00d4|\u0006U\u00e0\u00ec\u0085A\u00b4n\u00aa\u0091\u00a7\u00fa&\u00e1&\u00aa\u000f\u0090\u0084\u00e9\u00df\u00e6\u0094]\u00d3\u00c4\u00b2\u00a7M\u00c7[\u008c\u0014b\u0086n\u00ad{\u00f4\u0098\u00d8\u00b6Y\u00c5Rn0\u00ae(T\u0013yHo\u00b4\u00cd%7\u00b8\u0090s\u00c6\u0010\u0088V2\u00ae\u00d3\u0099\u00fb\u008dU\u00d0\"'\u00a7\u00d7&\u00f6\u00de8\u00d3.\u00e8B\u0014sm\u0017_\u00af\u000f\b\u00f7z\u00b3\u00a1k\u0012\u0002\u00af=\u00a5\u00a7(\u00bc\nO\u00ad<\u00bdgB\u0005\u0018\u00c6\u00a7\u009e\u0089\u00ff\u00e0\u00a9\u001a\u000f7;V\u00c4\u00e8@\u00e4\u00880\u00fa,h\u009d\u009ae\u0003\u009d+%\u00b7\t\u001c\u00d3x1\r\u0018\u0097&\u00ec\u00dd\u00d3\u00ca\u00ff\u00a2\u00b7\u008e\u009f@\u00e9\u00a7\u0093\u0007\u0087\u00fe\\kk\u00c7\u0018\u0004\u008a\u00ddK\u000e1yI59\u0082\u00d5h\u001d\u0084\u00b3\u00a7\u00e2!\u00e0\u0003\u00d09\u00ac\t\u0088\u008e\u009b\u0013\u001b\u0091\u0092O\u009a\u000f\u00de\u0010\u009f\u00a1\u00d06|\u00b7Z\u00c1\u008a\u00ca\u0017\u00ecv\u009f\u00b4x`;d%p\u00c3(\u00ab\u00930\u0093\u008d\u001d\u00f9S\u00b3\u00f5d@-\u0095\u00af}!1Hb\u0000\u00fe\u00d2FS[z\u00ea\u0011\u0010at\u00f9e\u00c1\u008eu,\u00a1\u00e1>S,\u00c7\u0088\u00b3\u00b2\u0013\u00c3\u000f\u00c5T \u00c5m\u00f9\u00e4-g\u0019d\u00d6\u00b1\u00d6g\u00f7f\u009bF>h\Trigger\u00d9\u00a8H\u00c5\u00bd\u0080s\u00afa\u0002\u001d\u00d0\u00d7\u00e1\u00a6'\u00df\u00bbF\u0098+\u0001P\u000b\u00f1\u0006\u0086\u0086\u0001\u009c\u0087 \u00cf\u00c72yg}\u00c6\u00f0f\u001d\u00fe\u009d\u00ce\u00b0\u00e0\u0088z\u0080{\u00ce}\u00f63\u0015\u00a2=E\u00b7yT\u00bc\u009f\u0013O\u00a8b9\u00d7\u001a_\u00da\u0016`TdA\u00cc\u00c9\u00a5\u00f1\u00b7'\u00ed\u00d3\u00fe9w\u008f\u00f9\u00be\rjq,^t\u00ff\u00ef\u0007\"+\u00d9\r3Ds(\u008f\u0015\u0017\u0014\u0011\u00b9;V\u00fb\u00ee\u00b0\u00cb\u00ee\u00b7\u008a\u00d9\u00df\u00c5\u00d2\u00bf3\u00e0\u00ab\u00a8HK\u00e0+\u00fen(\u00bdu\u00d5\u0098\u00fe\u00ba\u007fT@\u0004\u00a6\u00fc\u008b\u00d70\u0011+\u00ecf\u00a6\u00a1\u00c6\u00fa\u00dcR\u001a\u00dc!\u009a\u0002\u001b\u0093\u00d1\u00e5\u00b4b\"W\u00dd\u00aa\u0097\u00f1\u00f8\u00cd\u00ad-\u00f1\u0085\u00f0\u000f)6\u00f4\u00f0\u00e6\u00ad\u00e1\u0006\"+N\u00db\u0000\u00db\u00fb\u0015\u00a1\u001e\u0080\u00f0\u00c0Uu\u00a1L\u00c6\u00fc\u0015\u00a7\u0090S\u00e5\u00fd\u00a1\u0095\u00f9-\u0017\u00a04\u00c0\u0015\u00f0\u00db\u0000o*\u001c\u0092\t[\"?\u00a0\u0019?\u00c0\u00c3\u00dc\u00ce\u00bc\u00cd\u00c2]\u00ce\u0091|\u0004\u00fe3\u00f2\u00c5\u0091\u0092\u00d7\u00ae\u00b1\u0017\u00db\u0089\u00f5[\u00d7\u00cc\u0012s\u0016\u00c9\u001d\u00a6\u00a2\u00de\u00f2\u00b2p{\u0097\u00d4/\\\u001c\u001a\u008dh\u000b\u0004\u00191\u00f4J\u0096\u0085\u00d6\u008a=0z\u00b9\u0092\u0004\u00028\u00d4M\u0089\u0093\u009d\u0089\u00899\u00d9\u00fc\u00e1\u00ab\u00e2\u0098w\u009b\u00cf\u00f0\u0012\u009d\u0089\u00b5\u00d5\u0096\u00e59\u000f$\u0016K\u00a2\u00fb\u00ed\u00ccd\u00d8x\u000e\u00d0\u0081XgV\u00878\u0086\u001f:\u00a8!\u00ba\u00ba\u00b4I\u00179\u0082H')\u00cdu\t\u00d1\u0084J\u0007s\u00f2\u0095\u00b4\u001c\u00eb\u0000\u00b9J\u00a6w_\u0080S\u00ca\u0007\u0018\u00bc\u0091\u00d5,aA\u00f40\u00e4\u00e9\u0095|\u00d0\u0095\u0089\u00cd(-\u00b8\u0088h\u00f6eM\u000e\u00d3Yc+\u00f3Ek\u0000P\u008e\u008a\u00c9K\u009dh$\u00dc~\u00ed\u00e1\u00c8K\u00f2o\u0018\u00bar\u00e3\u009f\u00a9\u00a7\u00d4\n x\r)YZ\u00e4\u00e0\u00e6\u00b5p\u000bS\u0016\u00a6\u00f2\u00ccK\u00a5\u00d3\u00c9w\u009d\u00a6\u008c\u00b0\u0099\u00fc^\u00a4&=\u00cb\u00ce2v.\u00b7\u0091)\u00a8F\u00f9=\u00b0$1\u00a4\u00d2\u0092\u00b4\u008e\u00d7\u00bf2\u0001\u00f0\u00f2\u00a6\u0010}u_\u00f3\u0017\u001f\u0011\u00aa+\u00a2\\\u00b4~M\u00daR\u00d9\u00e0\u0090SH\u008a\u00b8\u00ed\u009e0?\u00d8sI.h\u00efW\u00b7{>\u00b4\u00d6\u00d9q(m2h\r\u0013\u00b5\u00de\u00f8\u00e2\u00b3\u00f9j:\u00c5\u00ac\u00bc\u00b6\u00f1:\u000b\u00a2\u0002u@\u00f3\"\u00db\u0089m\u00835q\u00c9\u0016\u00f80y\u00a14\u001fp\u007fE\u00ceO\u00f3[4D\u00b8F}_\u00c9K\u000et\u00d7\u00b5\u009d?#\u00d3\u008a1\u000b\bp\u00ce3'^\u00a2g\u00cd\u0005r\u00ddgk\u00e7f\u00f4\u00d0\u00bd#\u0089\u0093d\u0087uiV\u00f7&E7\u00c8\u00ea";
                var5_18 = "_\u00f8\u009f*\u00cb\u0088\u00c1\u00e2\u001d?\u008a~u\f\u00f3\u00d8\u00cb\u0004\u00f7\u0018\u00e4*k\u00f6\u001ef\u00af\u001a(]\u00cd\u008e\u00f7f\u00ed4\u00e3\u00fe\u0080\u00f6f\u00a9\u00fcE\u00e2RB\u00bf\u00d8%WatermarkWidget\u00e0\u00da\u0000w\u0018\u0018x\u00f0\u00eeuE\u00fa\u00e7\u0000\b\u0015i\u00eah\u00c0\u0089a\u00b5\u00eb\u00dd\u001c\u00fe\u00fd\u00d1\u008a\u001b\u00e2J\u00ca\u00a4\u0011\u009ece\u00e8\u0002\u00cd\u00b0ZaI\u000f\u00b7\u00ecA1w\u0006\u00dew\u008fpL\u009e\u00ae$\u00c5\u00e0\u00f1\u00f92\u00a7\u00b3&\u00a3I\u0096\u0080Y%\u00e3'\u00f7\u00a36^s+5\u0083\u00aecW\u0005\u00b2(\u00b1>\u00e7o/G\u00dd\u00ea2\u000f\u00b3\u00c4\u00e7\u00c0.9\u00b8\u00b6G\u00e7\u00f8&\u00b1\u0000\u00be\u00d0\u00f0\u00d4\u00c8\u0096\b\u00c5\u001a\u00e9\u00af~\u000b^i\u00ff!\u008a\u00a7\u00f0aH\u00a6\u00b5\u00a4n\u00a5/~[a\u00c7\u00c0\u00f0\u0095\u00b2\u008e\u00fd\u001f\u0006a\u00e9\u00dc\\\u00a7\u00f8\u008b\u00ccS\u00e0.t+s\u0088k2r\u00e33\u00ab5~\u00ed?\u00bd\u0088C\u00f0k\u000f\u0000M\u0006\u00a1\u00da\u00e9w\u00e6E\u00d6$\u0006`\u007fT)UO\u000fJ>!a\rM\u0090\u009c~\u0095[\u00ae;h\u00e2\u00ebZ\u00b1r\u00e7\\\u00d9\u00cb\u00b7\u000e:}V9\u00f8\u0097\u00d5\u001b\u0016\u008e\u0003\u00d7\u0017\u00d4\u00d8\u00df\u000b\u00db?\u0014\u00cfk\u00d4\u00ee\OBFSTR\u00dc\u00f9\u00b0\u0082\u00ef+\u00a81\u00fb\u00d4|\u0006U\u00e0\u00ec\u0085A\u00b4n\u00aa\u0091\u00a7\u00fa&\u00e1&\u00aa\u000f\u0090\u0084\u00e9\u00df\u00e6\u0094]\u00d3\u00c4\u00b2\u00a7M\u00c7[\u008c\u0014b\u0086n\u00ad{\u00f4\u0098\u00d8\u00b6Y\u00c5Rn0\u00ae(T\u0013yHo\u00b4\u00cd%7\u00b8\u0090s\u00c6\u0010\u0088V2\u00ae\u00d3\u0099\u00fb\u008dU\u00d0\"'\u00a7\u00d7&\u00f6\u00de8\u00d3.\u00e8B\u0014sm\u0017_\u00af\u000f\b\u00f7z\u00b3\u00a1k\u0012\u0002\u00af=\u00a5\u00a7(\u00bc\nO\u00ad<\u00bdgB\u0005\u0018\u00c6\u00a7\u009e\u0089\u00ff\u00e0\u00a9\u001a\u000f7;V\u00c4\u00e8@\u00e4\u00880\u00fa,h\u009d\u009ae\u0003\u009d+%\u00b7\t\u001c\u00d3x1\r\u0018\u0097&\u00ec\u00dd\u00d3\u00ca\u00ff\u00a2\u00b7\u008e\u009f@\u00e9\u00a7\u0093\u0007\u0087\u00fe\\kk\u00c7\u0018\u0004\u008a\u00ddK\u000e1yI59\u0082\u00d5h\u001d\u0084\u00b3\u00a7\u00e2!\u00e0\u0003\u00d09\u00ac\t\u0088\u008e\u009b\u0013\u001b\u0091\u0092O\u009a\u000f\u00de\u0010\u009f\u00a1\u00d06|\u00b7Z\u00c1\u008a\u00ca\u0017\u00ecv\u009f\u00b4x`;d%p\u00c3(\u00ab\u00930\u0093\u008d\u001d\u00f9S\u00b3\u00f5d@-\u0095\u00af}!1Hb\u0000\u00fe\u00d2FS[z\u00ea\u0011\u0010at\u00f9e\u00c1\u008eu,\u00a1\u00e1>S,\u00c7\u0088\u00b3\u00b2\u0013\u00c3\u000f\u00c5T \u00c5m\u00f9\u00e4-g\u0019d\u00d6\u00b1\u00d6g\u00f7f\u009bF>h\Trigger\u00d9\u00a8H\u00c5\u00bd\u0080s\u00afa\u0002\u001d\u00d0\u00d7\u00e1\u00a6'\u00df\u00bbF\u0098+\u0001P\u000b\u00f1\u0006\u0086\u0086\u0001\u009c\u0087 \u00cf\u00c72yg}\u00c6\u00f0f\u001d\u00fe\u009d\u00ce\u00b0\u00e0\u0088z\u0080{\u00ce}\u00f63\u0015\u00a2=E\u00b7yT\u00bc\u009f\u0013O\u00a8b9\u00d7\u001a_\u00da\u0016`TdA\u00cc\u00c9\u00a5\u00f1\u00b7'\u00ed\u00d3\u00fe9w\u008f\u00f9\u00be\rjq,^t\u00ff\u00ef\u0007\"+\u00d9\r3Ds(\u008f\u0015\u0017\u0014\u0011\u00b9;V\u00fb\u00ee\u00b0\u00cb\u00ee\u00b7\u008a\u00d9\u00df\u00c5\u00d2\u00bf3\u00e0\u00ab\u00a8HK\u00e0+\u00fen(\u00bdu\u00d5\u0098\u00fe\u00ba\u007fT@\u0004\u00a6\u00fc\u008b\u00d70\u0011+\u00ecf\u00a6\u00a1\u00c6\u00fa\u00dcR\u001a\u00dc!\u009a\u0002\u001b\u0093\u00d1\u00e5\u00b4b\"W\u00dd\u00aa\u0097\u00f1\u00f8\u00cd\u00ad-\u00f1\u0085\u00f0\u000f)6\u00f4\u00f0\u00e6\u00ad\u00e1\u0006\"+N\u00db\u0000\u00db\u00fb\u0015\u00a1\u001e\u0080\u00f0\u00c0Uu\u00a1L\u00c6\u00fc\u0015\u00a7\u0090S\u00e5\u00fd\u00a1\u0095\u00f9-\u0017\u00a04\u00c0\u0015\u00f0\u00db\u0000o*\u001c\u0092\t[\"?\u00a0\u0019?\u00c0\u00c3\u00dc\u00ce\u00bc\u00cd\u00c2]\u00ce\u0091|\u0004\u00fe3\u00f2\u00c5\u0091\u0092\u00d7\u00ae\u00b1\u0017\u00db\u0089\u00f5[\u00d7\u00cc\u0012s\u0016\u00c9\u001d\u00a6\u00a2\u00de\u00f2\u00b2p{\u0097\u00d4/\\\u001c\u001a\u008dh\u000b\u0004\u00191\u00f4J\u0096\u0085\u00d6\u008a=0z\u00b9\u0092\u0004\u00028\u00d4M\u0089\u0093\u009d\u0089\u00899\u00d9\u00fc\u00e1\u00ab\u00e2\u0098w\u009b\u00cf\u00f0\u0012\u009d\u0089\u00b5\u00d5\u0096\u00e59\u000f$\u0016K\u00a2\u00fb\u00ed\u00ccd\u00d8x\u000e\u00d0\u0081XgV\u00878\u0086\u001f:\u00a8!\u00ba\u00ba\u00b4I\u00179\u0082H')\u00cdu\t\u00d1\u0084J\u0007s\u00f2\u0095\u00b4\u001c\u00eb\u0000\u00b9J\u00a6w_\u0080S\u00ca\u0007\u0018\u00bc\u0091\u00d5,aA\u00f40\u00e4\u00e9\u0095|\u00d0\u0095\u0089\u00cd(-\u00b8\u0088h\u00f6eM\u000e\u00d3Yc+\u00f3Ek\u0000P\u008e\u008a\u00c9K\u009dh$\u00dc~\u00ed\u00e1\u00c8K\u00f2o\u0018\u00bar\u00e3\u009f\u00a9\u00a7\u00d4\n x\r)YZ\u00e4\u00e0\u00e6\u00b5p\u000bS\u0016\u00a6\u00f2\u00ccK\u00a5\u00d3\u00c9w\u009d\u00a6\u008c\u00b0\u0099\u00fc^\u00a4&=\u00cb\u00ce2v.\u00b7\u0091)\u00a8F\u00f9=\u00b0$1\u00a4\u00d2\u0092\u00b4\u008e\u00d7\u00bf2\u0001\u00f0\u00f2\u00a6\u0010}u_\u00f3\u0017\u001f\u0011\u00aa+\u00a2\\\u00b4~M\u00daR\u00d9\u00e0\u0090SH\u008a\u00b8\u00ed\u009e0?\u00d8sI.h\u00efW\u00b7{>\u00b4\u00d6\u00d9q(m2h\r\u0013\u00b5\u00de\u00f8\u00e2\u00b3\u00f9j:\u00c5\u00ac\u00bc\u00b6\u00f1:\u000b\u00a2\u0002u@\u00f3\"\u00db\u0089m\u00835q\u00c9\u0016\u00f80y\u00a14\u001fp\u007fE\u00ceO\u00f3[4D\u00b8F}_\u00c9K\u000et\u00d7\u00b5\u009d?#\u00d3\u008a1\u000b\bp\u00ce3'^\u00a2g\u00cd\u0005r\u00ddgk\u00e7f\u00f4\u00d0\u00bd#\u0089\u0093d\u0087uiV\u00f7&E7\u00c8\u00ea".length();
                var2_19 = 0;
                while (true) {
                    var7_20 = var4_17.substring(var2_19, var2_19 += 8).getBytes("ISO-8859-1");
                    v11 = var6_15;
                    v12 = var3_16++;
                    v13 = ((long)var7_20[0] & 255L) << 56 | ((long)var7_20[1] & 255L) << 48 | ((long)var7_20[WatermarkWidget] & 255L) << 40 | ((long)var7_20[3] & 255L) << 32 | ((long)var7_20[4] & 255L) << 24 | ((long)var7_20[5] & 255L) << 16 | ((long)var7_20[6] & 255L) << 8 | (long)var7_20[7] & 255L;
                    v14 = -1;
                    break block20;
                    break;
                }
lbl83:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_19 < var5_18) ** continue;
                    var4_17 = "\u00df.}n=\u0007\u000ea\u007f#n\u0090\u00c2\u00da\u0099\u00d8";
                    var5_18 = "\u00df.}n=\u0007\u000ea\u007f#n\u0090\u00c2\u00da\u0099\u00d8".length();
                    var2_19 = 0;
                    while (true) {
                        var7_20 = var4_17.substring(var2_19, var2_19 += 8).getBytes("ISO-8859-1");
                        v11 = var6_15;
                        v12 = var3_16++;
                        v13 = ((long)var7_20[0] & 255L) << 56 | ((long)var7_20[1] & 255L) << 48 | ((long)var7_20[WatermarkWidget] & 255L) << 40 | ((long)var7_20[3] & 255L) << 32 | ((long)var7_20[4] & 255L) << 24 | ((long)var7_20[5] & 255L) << 16 | ((long)var7_20[6] & 255L) << 8 | (long)var7_20[7] & 255L;
                        v14 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl96:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_19 < var5_18) ** continue;
                    break block21;
                    break;
                }
            }
            var8_21 = v13;
            var10_22 = var0_13.doFinal(new byte[]{(byte)(var8_21 >>> 56), (byte)(var8_21 >>> 48), (byte)(var8_21 >>> 40), (byte)(var8_21 >>> 32), (byte)(var8_21 >>> 24), (byte)(var8_21 >>> 16), (byte)(var8_21 >>> 8), (byte)var8_21});
            v15 = ((long)var10_22[0] & 255L) << 56 | ((long)var10_22[1] & 255L) << 48 | ((long)var10_22[WatermarkWidget] & 255L) << 40 | ((long)var10_22[3] & 255L) << 32 | ((long)var10_22[4] & 255L) << 24 | ((long)var10_22[5] & 255L) << 16 | ((long)var10_22[6] & 255L) << 8 | (long)var10_22[7] & 255L;
            switch (v14) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl109:
                // 1 sources

                ** continue;
            }
        }
        ConfigParser.f = var6_15;
        ConfigParser.g = new Integer[162];
        ConfigParser.w = new ConfigParser();
        var28_23 = new ReflectionUtil80[]{ReflectionUtil129.w(), ReflectionUtil129.Z(), ReflectionUtil129.X(), ReflectionUtil129.u()};
        ConfigParser.Z = CollectionsKt.arrayListOf(var28_23);
        ConfigParser.J = new ArrayList<E>();
        ConfigParser.p = new ArrayList<E>();
        ConfigParser.w.v(var22Fixall);
        ConfigParser.w.Y(var24_2);
        ConfigParser.G(ConfigParser.w, null, var26_3, 1, null);
    }

    public static void R(boolean bl2) {
        d = bl2;
    }

    public static boolean u() {
        return d;
    }

    public static boolean C() {
        boolean bl2 = ConfigParser.u();
        try {
            if (!bl2) {
                return true;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw ConfigParser.a(numberFormatException);
        }
        return false;
    }

    private static Exception a(Exception exception) {
        return exception;
    }

    private static String a(byte[] byArray) {
        int n10 = 0;
        int n11 = byArray.length;
        char[] cArray = new char[n11];
        for (int i10 = 0; i10 < n11; ++i10) {
            char c10;
            int n12 = 0xFF & byArray[i10];
            if (n12 < 192) {
                cArray[n10++] = (char)n12;
                continue;
            }
            if (n12 < 224) {
                c10 = (char)((char)(n12 & 0x1F) << 6);
                n12 = byArray[++i10];
                c10 = (char)(c10 | (char)(n12 & 0x3F));
                cArray[n10++] = c10;
                continue;
            }
            if (i10 >= n11 - WatermarkWidget) continue;
            c10 = (char)((char)(n12 & 0xF) << 12);
            n12 = byArray[++i10];
            c10 = (char)(c10 | (char)(n12 & 0x3F) << 6);
            n12 = byArray[++i10];
            c10 = (char)(c10 | (char)(n12 & 0x3F));
            cArray[n10++] = c10;
        }
        return new String(cArray, 0, n10);
    }

    private static String a(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x4DC0;
        if (c[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])e.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    e.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/ConfigParser", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = b[n11].getBytes("ISO-8859-1");
            ConfigParser.c[n11] = ConfigParser.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ConfigParser.a(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/ConfigParser" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x4EC4;
        if (g[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = f[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])h.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    h.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/ConfigParser", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ConfigParser.g[n11] = n12;
        }
        return g[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ConfigParser.b(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n11;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/ConfigParser" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ConfigParser.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_1() {
        try {
            return MethodHandles.lookup().findStatic(ConfigParser.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

