-- main monitor
hl.monitor({
    output = "eDP-1",
    bitdepth = 8,
    mode = "1920x1080@60",
    scale = 1,
})

-- mirror video output over HDMI
hl.monitor({
    output = "HDMI-A-2",
    mode = "preferred",
    position = "auto",
    scale = 1,
    mirror = "eDP-1"
})

