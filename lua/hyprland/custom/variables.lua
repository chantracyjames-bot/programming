-- for custom functions
functions = require(
    "custom.utils.functions"
)

-- for qs ipc calls
qsIpcCall = "qs -c $qsConfig ipc call"

-- appication shortcuts
browserNormal = "google-chrome-stable --ozone-platform=wayland --enable-features=AcceleratedVideoDecodeLinuxZeroCopyGL,AcceleratedVideoDecodeLinuxGL,AcceleratedVideoEncoder --ignore-gpu-blocklist --enable-gpu-rasterization --enable-zero-copy"
browserPrivate = "google-chrome-stable --ozone-platform=wayland --enable-features=AcceleratedVideoDecodeLinuxZeroCopyGL,AcceleratedVideoDecodeLinuxGL,AcceleratedVideoEncoder --ignore-gpu-blocklist --enable-gpu-rasterization --enable-zero-copy --incognito"
codeEditor = "codium --ozone-platform=wayland --enable-features=WaylandWindowDecorations --ignore-gpu-blocklist --enable-gpu-rasterization"
fileManager = "nemo -t ~/ ~/Downloads ~/Documents ~/Documents/Projects ~/Documents/Projects/cs_notes ~/Documents/Projects/p_notes ~/Documents/Projects/programming ~/Pictures/Wallpapers ~/Pictures/Screenshots"
mdEditor = "obsidian --ozone-platform=wayland --enable-features=WaylandWindowDecorations --ignore-gpu-blocklist"
settingsApp = "qs -c end4-pC ipc call settings toggle"
terminal = "~/.config/hypr/hyprland/scripts/launch_first_available.sh 'kitty -1' 'alacritty' 'wezterm' 'konsole' 'kgx' 'uxterm' 'xterm'"
textEditor = "gtk-launch org.gnome.TextEditor"
volumeMixer = "gtk-launch com.saivert.pwvucontrol"
