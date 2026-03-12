# Fly System Plugin - Minecraft

## ✈️ Descriere
Sistem profesional de zbor pentru Minecraft 1.21+. **Stai 1 oră pe server și primești 1 oră de fly!** 

**Autor:** matei  
**Versiune:** 1.0.0 TARE RAU  
**Status:** SUPER COOL ✈️

## 🎯 Cum Funcționează

1. **Te conectezi pe server**
2. **Stai 1 oră** ⏱️
3. **Primești automat 1 oră de zbor** 🎉
4. **Folosești `/fly` pentru a activa zborul**
5. **Zburezi până se termină 1 ora**

## 🕹️ Comenzi

| Comandă | Descriere |
|---------|-----------|
| `/fly` | Activează/Dezactivează zborul |
| `/flystatus` | Afișează status complet |
| `/f` | Alias scurt pentru /fly |

## ⚙️ Mecanica

- **Playtime Tracker:** Urmărește sunt 1h pe server
- **Automatic Reward:** Primești 1h de fly automat
- **Status Bar:** Afișează timp rămas în actionbar
- **Auto Decrement:** Scade timp de zbor în timp real
- **Expiry System:** Zborul se dezactivează când se termină

## 📊 Configurație

```yaml
fly:
  timp_necesar_ore: 3600    # 1 oră în secunde
  durata_fly_ore: 3600      # 1 oră de zbor
  viteza_zbor: 0.5          # Viteza (1.0 = normal)
```

## 💾 Instalare

```bash
cd FlySystemPlugin
mvn clean package
cp target/FlySystemPlugin-1.0.0.jar /server/plugins/
```

Apoi repornește serverul!

## 🔄 Workflow

```
Jucător conectare
    ↓
Playtime tracking (1h)
    ↓
Reward earned (1h fly)
    ↓
/fly pentru a activa
    ↓
Zbor activ (1h)
    ↓
Timp expirat → Zbor dezactivat
    ↓
Asteaptă 1h playtime pentru alt fly
```

## 📁 Structură

```
FlySystemPlugin/
├── FlySystemPlugin.java (Core + Tasks)
├── manager/
│   ├── FlyManager.java (Logica zbor)
│   └── PlaytimeManager.java (Tracking timp)
├── listener/
│   └── PlayerListener.java (Events)
└── util/
    ├── ColorUtil.java
    └── TimeUtil.java
```

## ✨ Caracteristici

✅ Sistem playtime automtic  
✅ Recompense automate de fly  
✅ Status actionbar în timp real  
✅ Cooldown pe zbor  
✅ Configurație flexibilă  
✅ Mesaje în limba română  
✅ Decrement automat timp zbor  

## 🔐 Permisiuni

```
fly.use   - Folosire fly (default: true)
fly.admin - Admin commands (default: op)
```

---

**Creat de matei - Sistem fly SUPER BUN** ✈️🚀
