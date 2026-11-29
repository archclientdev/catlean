# CatLean 1.21.11 — Vá crash + Config Blue-Dream

## 1. Vì sao game vẫn crash dù đã cài Java 21 + Kotlin?
Lỗi KHÔNG phải do Java/Kotlin. Có 2 lớp lỗi:
1. **StackMapTable hỏng** — công cụ obfuscation sinh bytecode frame sai → `VerifyError`
   (đã vá trong `catlean_1.21.11-v0.1.2-FIXED.jar` cũ).
2. **Sai hệ tên class (mappings)** — jar được compile theo tên Yarn
   (`net.minecraft.client.world.ClientWorld`) nhưng game thật chạy theo tên intermediary
   (`net.minecraft.class_638`) → `ClassNotFoundException` / `NoClassDefFoundError`,
   mixin không tìm target. Cài lại JDK/Kotlin bao nhiêu lần cũng không hết.

## 2. Dùng file MỚI: `catlean_1.21.11-v0.1.2-INTER.jar` ✅
File này đã được remap **Yarn → intermediary** bằng tiny-remapper (mappings Yarn
1.21.11+build.6 chính thức):
- 3092 class, **0 tham chiếu Yarn còn sót**
- Method + field đều remap đúng (`getInstance()` → `method_1551()`, v.v.)
- 97/97 mixin target khớp class intermediary của Minecraft 1.21.11
- Đã boot-test thực tế: gọi `onInitializeClient()` chạy **hết không lỗi**

**Cài đặt:** chép vào `mods/` như mọi mod Fabric. MD5: `0d935201b3007d44716095ab19d0f203`

Nếu vì lý do nào file INTER vẫn không chạy, dùng bản FIXED cũ + thêm JVM argument
`-Xverify:none` (chỉ che phần 1, không vá phần 2 — nên ưu tiên INTER).

## 3. Hệ thống config của CatLean
- Thư mục: `~/.ctl/` (Windows: `C:\Users\<bạn>\.ctl\`)
  - `modules/` — config module (file `.ctlon`, JSON)
  - `widgets/`, `themes/`, `inventories/`, `stashes/`
  - `shared.ctlon`, `macro.ctlon`, `proxy.ctlon`, `waypoints.ctlon`, `homies.ctlon`
- Mỗi file `.ctlon` (modules) có dạng:
  `{"id":"Tên","modules":[{"id":"aura","settings":[{"id":"range","value":"3.2"}]}]}`
- Trong game: lệnh `.cfg` (module Cfg) — list/save/load, hoặc mở **ConfigPanel** trong GUI.

## 4. Config Blue-Dream (gộp HvH + Visual, tông xanh dương)
1. Tải `Blue-Dream.ctlon`.
2. Copy vào `~/.ctl/modules/` (tạo thư mục nếu chưa có).
3. Trong game gõ `.cfg load Blue-Dream`.

**51 module, 44 màu xanh** — bảng màu:
| Màu | Hex | Dùng cho |
|---|---|---|
| Core | `#1E90FF` DodgerBlue | ESP box, line chính, aura render |
| Sky | `#59C1FF` | s-line, buff, hole outline |
| Ice | `#A8DCFF` | skeleton, item highlight, lantern |
| Deep | `#0A3D91` | second-color, fog, logout spots |
| Navy | `#123468` | fill block render (surround/trap) |
| Cyan | `#00E5FF` | friend line, heal particles |
| Safe | `#2E9BFF` | hole an toàn |
| Hot pink | `#FF3D81` | hole nguy hiểm / damage (đối màu dễ đọc) |

**Combat (24):** Aura (range 3.2, CPS 11–14, SMOOTHERSTEP), Criticals, Reach, Offhand,
Surround, Blocker, Trap, AntiKnockBack, AutoCrystal, AutoArmor, AutoGapple, AutoTool,
ChestStealer, AutoMend, NoSlow, Sprint, Blink, Timer, AutoWeb, Burrow, HoleAnchor,
HoleFiller, MiddleClick, AntiVoid.

**Visual (27):** PlayerESP (box+skeleton xanh), NameTags, HoleESP, Tracers, StorageESP,
ItemESP, CrystalChams, FullBright, HitFX, FreeLook, TotemAnimation, SwingAnimations,
Particles (xanh), DamageParticles (cyan/hồng), BuffEffect, ViewModel, HandChams,
SkyLanterns, LogoutSpots, Trajectories, BreakESP, PearlPhaseESP, VoidESP,
WorldRenderer (fog xanh biển), ChorusDelay, DamageTint.

## 5. Gán phím cho module (keybind)
Mỗi module đều có setting `bind`. Gán qua lệnh chat (trong game, mở chat T rồi gõ):

```
.bind <tên-module> <phím>
```

Ví dụ:
- `.bind aura r` — bật/tắt Aura bằng phím R
- `.bind offhand v` — Offhand bằng phím V
- `.bind surround g` — Surround bằng phím G
- `.bind auto-crystal c` — AutoCrystal bằng phím C

Các lệnh kèm theo:
- `.bind list` — xem tất cả phím đã gán
- `.bind clear` — xóa hết phím đã gán
- `.bind aura none` — bỏ phím của module (cũng nhận `null`)

Tên phím viết thường theo kiểu Minecraft:
- Chữ số: `r`, `g`, `v`, `c`, `1`…`0`
- Phím đặc biệt (chú ý có dấu chấm): `space`, `right.shift`, `left.shift`,
  `left.control`, `right.control`, `tab`, `grave.accent` (phím `~`)
- Nếu gõ sai tên module → báo "not exist"; sai tên phím → báo "no-such-button"

Mẹo: HUD có widget **Keybinds** hiển thị các phím đang gán + trạng thái on/off.
Sau khi gán xong thì lưu lại config: `.cfg save Blue-Dream`.

## 6. File kèm
- `catlean_1.21.11-v0.1.2-INTER.jar` — **jar đã remap intermediary, khuyên dùng**
- `catlean_1.21.11-v0.1.2-FIXED.jar` — bản vá VerifyError (chưa remap, chỉ dùng với `-Xverify:none`)
- `catlean-configs/Blue-Dream.ctlon` — config gộp xanh dương 51 module
- `catlean-configs/HvH-Battle.ctlon`, `Visual-Beauty.ctlon` — 2 config riêng cũ
- `catlean-configs/settings-clean.json` — dump 167 module + toàn bộ setting
- Nguồn mở: `catlean-open-1.21.11.zip`

## 7. Source trên GitHub
Repo nguồn mở: https://github.com/archclientdev/catlean

Tải zip trực tiếp (luôn bản mới nhất):
```
https://github.com/archclientdev/catlean/releases/latest/download/catlean-open-1.21.11.zip
```
MD5: `97acc7d7c63c6e5bf2b7edf41202a50c` (134,758,706 bytes, 1417 file)
