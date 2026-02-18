# OpenOPs

A lightweight, server-side NeoForge mod for Minecraft 1.21.1 that logs operator commands and sends them to a Discord webhook.

## Features

- Logs every command executed by operators (permission level 2+)
- Sends rich embeds to a Discord webhook with player name, command, dimension, and timestamp
- Optional server console logging
- Server-side only — clients do not need the mod installed

## Configuration

After first server launch, edit `config/openops-common.toml`:

```toml
# Discord webhook URL to send operator command logs to. Leave empty to disable.
webhookUrl = "https://discord.com/api/webhooks/..."

# Whether to also log operator commands to the server console
logToConsole = true
```

## Installation

Drop the built JAR into your server's `mods/` folder. Requires NeoForge for Minecraft 1.21.1.

## Building

```
./gradlew build
```

The output JAR will be in `build/libs/`.
