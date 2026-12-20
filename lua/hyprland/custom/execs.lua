-- [[ EXECS ]] --
hl.on(
    "hyprland.start", 
    function()
        -- bluetooth autopair
        hl.exec_cmd(
            "auto_pair connect 22:22:A4:53:73:4E"
        )

        -- kdeconnect stuff
        hl.exec_cmd(
            "kdeconnect-indicator"
        )

        -- thinkfan-ui stuff, currently not working
        --hl.exec_cmd("thinkfan-ui & sleep 3 && hyprctl dispatch closewindow class:^(thinkfan-ui)")
    end
)
