# Состояние проверок Awakening Of The Titans

## 1 января 2027 года. Авторская 1.8.5 заблокирована до загрузки мира

CurseForge 1535260/10011298, SHA256 клиентского ZIP `5786a70fa1f39d6011491f4ef509e9ca6d312ab09dd873bc339a42a9540a6e51`. Minecraft 1.21.1, Fabric Loader 0.19.5, Java 21. Воспроизведение на отдельной установке с проектным overlay и авторским набором модов.

1. Fabric Loader отклоняет Shifter Locator (shifterlocate 2.0.0). Требуется Fabric API от 0.116.17+1.21.1, в поставке 0.116.15+1.21.1.
2. В повторном запуске заменён только Fabric API на 0.116.17+1.21.1, Modrinth Mys3P7lK, SHA256 `79ac44b40780acbd884b34c50be1e39af682847e5f5cb3b1fddeeaa768dce800`. Разрешение модов проходит. Клиент завершается во время инициализации. В atakanshift.mixins.json обработчик ModNetworkingMixin.onStealthToggle из Stronger Shifters (8711093) не соответствует сигнатуре с CartAttachmentPlacePayload в Danny’s AOT 2.6.0 (9881308). Отдельно Eldian NPCs 0.2.2 (9197005) требует неизменённый Danny’s AOT 2.5.2.
3. Экран игры, новый и прежний миры, управление и подключение к хосту на 1.8.5 не проверены. Обе попытки отклонены. Не включать замену Fabric API в поставку 1.8.1.

## 29 ноября 2026: восстановление загрузки MCEF

Основа `b34efe9`, Minecraft 1.21.1, Fabric 0.19.5, Java 21, клиентский helper 1.0.4 с SHA256 `41a9ee98884e07e7d426a0d5205e983bc23cb16cbe099ca64766e2dca85a81e8`. В отдельном Windows x64 экземпляре с оригинальным MCEF 2.1.6-1.21.1 перед запуском оставлены полный checksum и первые 4096 байт архива. Клиент распознал обрыв, заново скачал официальный архив, инициализировал CEF и вошёл в новый Парадиз. После распаковки проверены размеры всех 71 файлов. Личный экземпляр и личные миры в проверке не участвовали.

Автопроверки helper проходят для остатка архива, недописанного ресурса, отсутствующего DLL и готового кеша. Применение клиентского Mixin проверено на оригинальном MCEF JAR и Minecraft 1.21.1. Dedicated server того же состава достиг `Done` и завершился по `stop`. Прошли 75 тестов упаковки. Подключение гостя через Steam в этой проверке не воспроизводилось.

## 16 ноября 2026: предупреждение о сторонних серверах

В Minecraft 1.21.1 кнопка «Сетевая игра» открывает предупреждение при выключенном `skipMultiplayerWarning`. Поставка задаёт `true` в обоих шаблонах инициализации options.txt. Проверка охватывает только файлы, манифест и обновление проекции при импорте автора. Штатный YOSBR использует шаблон при отсутствии личного файла, а проверки доступа к сетевой игре принадлежат Minecraft.

## 16 ноября 2026: предупреждение при повторном открытии мира

На оригинальном классе загрузки Minecraft 1.21.1 проверены обе ветки после применения поставляемого Mixin. Для экспериментального мира callback продолжения выполнен ровно один раз. Ветка изменённого мира дошла до штатной попытки показать окно. Проверка выполнялась с тестовыми callback без клиента и сохранения. Прежние снимки библиотеки и клавиш сохраняют даты захвата. В них обновлён pin helper 1.0.3 после проверки идентификатора мода и отсутствия изменений регистрации клавиш.

## 8 ноября 2026: публичный shortcut в главном меню

Удалён один полный элемент FancyMenu с прямым подключением к публичному серверу
автора. Остальные байты этого меню, обычный multiplayer, моды, настройки и миры
сохранены. Затронуты только layout и точный pack-owned список. 75 адресных тестов
источника PASS, включая четыре проверки новой политики; восстановление полной
поставки и повторная проверка всех активных файлов выполняются выпускным CI.
Живой клиент после этой правки NOT RUN; прежние результаты ниже относятся к своим
историческим ревизиям. После обновления автора обязательная политика проверяет все
меню, а смена SHA исходного layout требует явного переноса замены.

Дата: 4 ноября 2026 года. Основа: Awakening Of The Titans 1.8.1, CurseForge project `1535260` / file `9427704`, Minecraft 1.21.1 / Fabric 0.19.5 / Java 21. Live публичный API CurseForge на дату проверки по-прежнему ставит 1.8.1 первым файлом; дата публикации 3 ноября, 21:47 UTC. Поисковый кеш страницы Files отстаёт от API.

## Проверенные входы

Архив автора: 78,417,346 байт, SHA256 `a6343f7272933f332ecd7436c83ca200b3d49cf59b69898858d2c3c1dac74989`. Исторический upstream сохраняет все115 manifest entries и457 overrides. Его JAR/конфиги/ресурсы не подменены производными файлами. Сохранены Danny’s AOT и пять аддонов, Burnt и You’re in Grave Danger; второго мода могил нет.

Итоговые игровые входы:579 файлов,110 JAR,9 операций overlay. Helper1.0.2:36,159 байт, SHA256 `af418ee72bf91f46af654d34cc3f4e7a3d0dc723c178aaceaf1daa2339117f02`; полный inventory SHA256 `7bb81fe7df8563b921a1ff978d9b1ce261df803a3ede972f9a5f4b5d23d5db02`. Образ финального клиента `final-06` зарегистрировал253 Fabric records. После исключения Minecraft/Java/Fabric Loader и управляемого транспорта e4steam библиотека содержит249 фактических mod ID. Все110 исходных JAR побайтно совпали со снимком и экземпляром работающего клиента; `library/loaded-mods.json` снят с реального клиента, не исправлен по догадке.

Author JAR не заменялись. Helper меняет BASE runtime в двух компонентах: безопасное fallback-возрождение GlobalSpawn и каталоги native/browser cache MCEF. Точные SHA, caller/site, guards и последствия раскрыты в SAFETY.md и tools/world-type-lock/README.md. Файлы авторских модов и их конфиги остаются прежними; это не утверждение о неизменном runtime-поведении.

## Выполнено

| Проверка | Фактический результат и граница |
|---|---|
| Исходная основа до изменений | Полный клиент вошёл в новый независимый Paradis, сохранение/выход0. Отдельный dedicated Java 21:Done6.376s, обычный stop. Клиент и сервер оценивались отдельно. |
| Финальный полный клиент | `final-06`, helper1.0.2, оба production Java-agent, настоящий JVM argument pipeline и управляемый e4steam: загрузка существующего QA-мира Paradis, native save/quit, exit0. Личные миры не использовались. |
| Dedicated финального состава | Java 21, Minecraft 1.21.1/Fabric 0.19.5, helper1.0.2:Done7.157s, сохранение/stop/exit0. Подготовлены544 server files,18 явно client-only JAR исключены с записью SHA. Сервер не назначен пользователю производственной ролью. |
| Создание мира | Настоящий Minecraft codec/serializer, неизменные авторские Paradis/Paths и vanilla dimensions, единственный `attack_on_titan:paradis` в обычном/Shift списках. Native constructor и pre-create gate сохраняют seed/structures/bonus-chest и исправляют подставленный normal preset до allocation. |
| Полный datapack reload | Реальный асинхронный WorldLoader завершился с новым registry context; оба списка и выбор снова только Paradis, seed/flags сохранены. Это не один вызов setSettings. |
| «Создать заново» | Вызван конкретный native WorldListEntry.recreateWorld существующего закрытого QA-мира. Recreated flag=true, только Paradis, исходный level.dat не изменён; новое сохранение этой проверкой не создавалось. |
| Отсутствующий обязательный preset | Настоящий registry context клонирован без одного обязательного ID. Constructor и реальный onCreate отказали, показан Alert; save allocation/server отсутствуют. Физически испорченный JAR при startup отдельно не проверялся. |
| Появление и возрождение | Вход в родной Paradis. Свежая смерть без TP/config overrides выявила исходный fallback в Overworld из-за raw точки внутри stone. Helper1.0.1 исправил реальную смерть/возрождение:200 native server ticks игрок и клиент остаются в Paradis. Этот respawn-код в1.0.2 сохранён. |
| Личные bed/anchor и выключенный GlobalSpawn | Реальный native respawn-target method, author guard и validator сохранили персональные точки и disabled-global fallback; temporary fields/config/blocks восстановлены. Проверка target calculation использует alive=true; расход заряда якоря и смерть в каждой постели этим не заявлены. |
| Авторские порталы | Настоящие ParadisPortalBlock collision callbacks и cooldown дали наблюдаемый round-trip Paradis→Overworld→Paradis, без teleport-команд. Физическая ходьба и все Paths-способности не проверены. |
| Одно нажатие открытия мира | В production-profile клиенте нажат ровно native Open to LAN в pause menu; сервер published=true, возвращён pause menu, Share-screen Start не нажимался. SteamAPI в лабораторном процессе недоступен, поэтому опубликованный vanilla server не выдаётся за успешный Steam share. |
| Мир в native Multiplayer | `final-06`: настоящий `class_500`/server-list row `class_4267$class_4269`. Production Poll.apply получил санитарный synthetic World; native row renderer/narration использовали имя мира, ник и Steam label. Managed UDP скрыт, обычный UDP вне managed list сохранён, stale Steam join прерван до DNS, servers.dat не изменён, прежний экран восстановлен. Friendship/lobby checks до Poll.apply и настоящая сеть Steam этим fixture не подтверждены. |
| Скины своего игрока и реального пира | Два полноценных клиента с разными UUID/PNG. В обе стороны проверены реальные remote PlayerEntity, native URL/model и GPU64×64:0 несовпадающих непрозрачных RGB-пикселей (2259 slim/4096 classic). Повторено после смены LAN-хоста. Unknown profile не перенял локальный скин. Транспорт лаборатории — локальный TCP и настоящий SkinService protocol, не Steam. |
| Прогресс двух игроков | Native save/закрытие, новые ники при прежних разных UUID, затем production outgoing/received WorldPlayerProfileService и смена роли хоста. Обоим сохранены7/11 алмазов, XP13/17, Eldian, Attack/Armored. Исходный остановленный мир не изменён; data/ftbteams/ftbquests перенесены побайтно. |
| FTB Quests/Teams | Существующая manual biplane task79EEEC6BA7256200 изменена0→1 штатным механизмом без выдачи rewards. После перезапуска/смены ников/хоста оба task progress и personal/effective team UUID прежние. Соответствующего предмета не было, автоматическое повторное выполнение не подменяет сохранение. Все форматы прогресса всех модов исчерпывающе не проверялись. |
| Xaero Minimap | Реальная активная MinimapSession/FBO без recorded crash. Sentinel создан native API, сохранён, после нового production Prepare и reopen восстановился один раз с прежними координатами/набором/Paradis и SHA файла. Отдельный production resolver/provider/sync fixture подтвердил перенос native текста между изменёнными Steam-shaped session tokens и изоляцию чужого мира; это simulation, не настоящий Steam peer. |
| Первое лицо | Обычный human и реальные активные ODM hooks, превращение AttackTitan, author kneel/eject через payload+native sneak, возврат и respawn проверены программными native render probes. Human FP скрывает head/hat; third-person positive control их рисует. Attack FP:0 видимых head/mouth/hair quads; при kneel видимая часть hair plane прозрачна по perspective-correct UV raster. Реальный ResourceManager разрешил тот же attacktitan2.png (SHA256 c5f558d1fbdf5d1c3b3ba9e85543a7fbfd74102bb532973fa5cc5fd6ec157793), native renderType=entity_cutout_no_cull. Exact texel-cell proof проверил каждый непрозрачный texel против всего видимого UV polygon, включая glowmask:6 FP bone poses —0 opaque intersections, third-person positive control —больше0. Renderer не менялся; воспроизводимый QA-only stand находится в tools/runtime-qa/camera. Полный набор форм титанов/физическая визуальная сессия не заявлены. |
| You’re in Grave Danger | Финальный public-default QA3, fixed-06:обычная смерть и смерть в реально наблюдаемом own AttackTitan. Каждая дала ровно одну могилу; полный nested ODM_HARNESS→GEAR с Gas321 совпал, native claim восстановил именно носимый harness и оба actual hand grips, canister73/spares16; matching loose/nested gear drops0, grave CLAIMED. Предыдущий raw-gear fixture не выдаётся за этот результат. Законный unique Attack-power guard не обходился: использован отдельный новый QA-мир. |
| Burnt | Настоящее естественное дерево `dannys-aot:giant_forest`, родной генератор, без forced random ticks/config overrides. За130 native ticks/6s:57 Burnt blocks,54 новых позиции вне непосредственного ignition,61 изменение после него. Это короткий реальный сценарий, не стресс-тест пожара всего леса. |
| MCEF и личные настройки | Helper1.0.2 загрузил неизменённый CEF с исходными download/hash checks в `launcher-runtime/mcef`. Повторный реальный Prepare после нормального exit сохранил71 native file, browser profile и options.txt побайтно/по mtime; нового MCEF quarantine нет. Нативные кеши не стали pack-owned содержимым. |
| FancyMenu и ресурспаки | Авторский config/fancymenu/options.txt сохранён exact-hash:нет welcome/editor overlay. На свежем профиле выбраны ровно пять авторских ZIP и daotoc-content, Excalibur не включён. YOSBR template содержит только resourcePacks/incompatibleResourcePacks; существующие options bytes/mtime сохранены. |
| GPU/качество | В финальном клиенте прочитан hardware max16384 и14 реально загруженных atlases. Bounds/размеры совпали с GPU; blocks4096²/4158sprites/maxsprite1254². Текстуры не обрезались, качество/анимации/шейдерные guards не отключались, собственных distance caps нет. |
| Диагностика | Настоящий Log4j2.22.1/native `net.minecraft.class_2535` logger использует pack-owned XML; четыре caught Throwable сохраняются без общего DEBUG-потока пакетов. Это наблюдаемость, не исправление Steam connection. |
| Лаунчер | 440, commit14e83c8b98fb36b232d9b55a44f0e3eedc2e59b5:Release670/670,Adapters253/253,0 skipped. CI повторил670/670. Public EXE SHA58905861f12dc4c66a6396537c9d7a6b0ca6852b1976eaae9a121b860a27d34b совпал; read-only PE resource audit подтвердил оба приватных ASM и name snapshot. Native title factory возвращает только canonical pack name в menu/world/LAN. |
| Source pipeline |73 Python tests. Реальный author-input modeled update:нетаргетный OpenLoader change принят, все9 overlay ops повторены; FancyMenu/GlobalSpawn drift блокирует подготовку. Current source+locks не изменились; provenance fixture явно synthetic. Чистый checkout-index export150 source files:strict restore579 файлов/9 операций без изменения любого из150 committed source bytes;73 tests, воспроизводимый helper и stage116 assets/249 mod ID плюс независимая проверка всех116 assets —PASS. Публикация дополнительно проверяется tools/verify_published.py до изменения каталога. |

## Оставшиеся ERROR и ограничения

Baseline полного клиента:208 `No data fixer registered for <entity ID>` и два offline-QA ERROR получения user properties/Realms. В `final-06` ровно212 ERROR:те же208 data-fixer ID, два baseline auth/Realms и два `Steam runtime failed` из SteamAPI_Init. Steam не авторизован в лабораторном процессе; сообщение требует запущенного Steam с входом и одинаковым уровнем привилегий. FATAL0, нормальный exit0. Финальный dedicated имеет208 ERROR data fixer, других ERROR0.

Отдельный финальный wearable-harness клиент `fixed-06` завершился с exit0/FATAL0 и215 ERROR:208 data fixer, два baseline auth/Realms, два Steam runtime, один Steam LAN share и два profile-key HTTP401 при offline QA publish. Это другое временное окно; оно не смешивается с212 ERROR клиента `final-06`. Новых неизвестных content/Mixin/CEF ERROR в нём нет.

В отдельной ранней integrated session были также `Could not start the Steam LAN share` и HTTP401 `/player/certificates` для offline сессий. Они не объявлены унаследованными только потому, что клиент продолжил работу. При одновременном shutdown двух TCP-клиентов один раз появился новый `Negative index in crash report handler (13/21)` рядом с Connection reset; оба exit0. Причина окончательно не установлена, это не baseline PASS. Повторный последовательный shutdown финального клиента этой ошибки не дал. Ранний `GL_INVALID_ENUM` встречался в baseline и раннем derived запуске; происхождение не установлено и не маскировалось отключением эффектов.

Реальные Steam friendship/discovery/P2P и визуальная оценка двух клиентов не выполнены. Computer Use был остановлен пользователем Esc; последующие проверки программные, без физического ввода/обходных снимков. Native provider fixture, TCP, метаданные и dedicated Done не подменяют эти ограничения. Непроверенные claim gates, способности всех аддонов, все виды смерти/инвентаря и все формы титанов не объявлены PASS.

Личные игровые экземпляры и миры не изменялись; все save/copy действия относятся к независимым одноразовым QA fixtures. Приватные paths/PNG/registry/raw logs не публикуются. Подробные воспроизводимые инструменты находятся в tools/runtime-qa и tools/identity-compat, Safety scope — в SAFETY.md.
