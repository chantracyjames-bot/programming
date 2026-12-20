require("custom.variables")

local keybinds = {
    applications_binds = { -- applications
        {
            "SUPER + T", 
            hl.dsp.exec_cmd(
                terminal
            ), 
            { 
                description = "App: Terminal" 
            }
        },
        {
            "SUPER + E", 
            hl.dsp.exec_cmd(
                fileManager
            ), 
            { 
                description = "App: File manager" 
            }
        },
        {
            "SUPER + C", 
            hl.dsp.exec_cmd(
                browserNormal
            ), 
            { 
                description = "App: Web browser" 
            }
        },
        {
            "SUPER + ALT + C", 
            hl.dsp.exec_cmd(
                browserPrivate
            ), 
            { 
                description = "App: Web browser (incognito)" 
            }
        },
        {
            "SUPER + CTRL + C", 
            hl.dsp.exec_cmd(
                codeEditor
            ), 
            { 
                description = "App: Code editor" 
            }
        },
        {
            "SUPER + O", 
            hl.dsp.exec_cmd(
                mdEditor
            ), 
            { 
                description = "App: Markdown editor" 
            }
        },
        {
            "SUPER + ALT + T", 
            hl.dsp.exec_cmd(
                textEditor
            ), 
            { 
                description = "App: Text editor" 
            }
        },
        {
            "SUPER + ALT + V", 
            hl.dsp.exec_cmd(
                volumeMixer
            ), 
            { 
                description = "App: Volume mixer" 
            }
        },
        {
            "SUPER + I", 
            hl.dsp.exec_cmd(
                settingsApp
            ), 
            { 
                description = "App: Settings app" 
            }
        }
    },
    utilities_binds = { -- utilities
        {  
            "SUPER + B", 
            function()
                hl.dispatch(
                    hl.dsp.exec_cmd(
                        "~/.local/bin/auto_pair combined 22:22:A4:53:73:4E"
                    )
                ) 
            end,
            {
                description = "Bluetooth: Connect to device"
            }
        },
        {
            "SUPER + ALT + B", 
            function()
                hl.dispatch(
                        hl.dsp.exec_cmd(
                            "~/.local/bin/auto_pair disconnect 22:22:A4:53:73:4E"
                        )
                )
            end,
            {
                description = "Bluetooth: Disconnect to device"
            }
        },
        {
            "ALT + F3",
            hl.dsp.exec_cmd(
                qsIpcCall .. " brightness increment || brightnessctl s 5%+"
            ),
            { 
                locked = true, 
                repeating = true,
                description = "Utilities: Raise Brightness"
            }
        },
        {
            "ALT + F2",
            hl.dsp.exec_cmd(
                qsIpcCall .. " brightness decrement || brightnessctl s 5%-"  
            ),
            {
                locked = true, 
                repeating = true,
                description = "Utilities: Lower Brightness"
            } 
        },
        {
            "CTRL + F2",
            hl.dsp.exec_cmd(
                "wpctl set-volume @DEFAULT_AUDIO_SINK@ 5%-"
            ),
            {
                locked = true, 
                repeating = true,
                description = "Utilities: Lower Volume"
            } 
        },
        {
            "CTRL + F3",
            hl.dsp.exec_cmd(
                "wpctl set-volume @DEFAULT_AUDIO_SINK@ 5%+ -l 1.5"
            ),
            {
                locked = true, 
                repeating = true,
                description = "Utilities: Raise Volume"
            } 
        }
    },
    window_binds = { -- window controls
        {
            "ALT + Tab", 
            hl.dsp.window.cycle_next(), 
            { 
                repeating = true, 
                description = "Window: Window cycling" 
            }
        },
        {
            "ALT + SHIFT + Tab", 
            hl.dsp.window.cycle_next(
                { 
                    next = false 
                }
            ), 
            { 
                repeating = true, 
                description = "Window: Window cycling (reversed)" 
            }
        },
        {
            "CTRL + Tab", 
            hl.dsp.group.next(), 
            { 
                repeating = true, 
                description = "Window: group cycling" 
            }
        },
        {
            "SUPER + Comma", 
            hl.dsp.group.toggle(), 
            { 
                description = "Window: Toggle window grouping" 
            }
        },
        {
            "SUPER + U", 
            hl.dsp.window.move(
                { 
                    out_of_group = true 
                }
            ), 
            {
                description = "Window: Ungroup current window" 
            }
        }
    },
    workspace_binds = { -- workspaces
        {
            "CTRL + SHIFT + Escape", 
            functions.toggle(
                "sysmon"
            ), 
            { 
                description = "Workplace: Open system monitor workplace" 
            }
        },
        {
            "SUPER + Z", 
            functions.toggle(
                "music"
            ), 
            { 
                description = "Workplace: Open music workplace" 
            }
        },
        {
            "SUPER + W", 
            functions.toggle(
                "communication"
            ), 
            { 
                description = "Workplace: Open communication workplace" 
            }
        },
        {
            "SUPER + R", 
            functions.toggle(
                "todo"
            ), 
            { 
                description = "Workplace: Open Todo workplace" 
            }
        },
        {
            "SUPER + S", 
            functions.toggle(
                "specialws"
            ), 
            { 
                description = "Workplace: Open scratchpad" 
            }
        },
        {
            "SUPER + ALT + S",
            hl.dsp.window.move(
                { 
                    workspace = "special:special", 
                    follow = false 
                }
            ), 
            { 
                description = "Workplace: Send to scratchpad" 
            }
        },
        {
            "SUPER + ALT + R",
            hl.dsp.window.move(
                { 
                    workspace = "special:todo", 
                    follow = false 
                }
            ), 
            { 
                description = "Workplace: Todo workplace" 
            }
        },
        {
            "SUPER + ALT + W",
            hl.dsp.window.move(
                { 
                    workspace = "special:communication", 
                    follow = false 
                }
            ), 
            { 
                description = "Workplace: Send to communication workplace" 
            }
        },
        {
            "SUPER + ALT + Z",
            hl.dsp.window.move(
                { 
                    workspace = "special:music", 
                    follow = false 
                }
            ), 
            { 
                description = "Workplace: Send to music workplace" 
            }
        }
    }
}


for _, binds in pairs(keybinds) do
    for _, bind in ipairs(binds) do
        hl.bind(bind[1], bind[2], bind[3] or {})
    end
end

-- idk what this is (from end4)
--hl.bind("CTRL+SUPER+ALT+Slash",
    --hl.dsp.exec_cmd("xdg-open ~/.config/hypr/custom/keybinds.lua"),  
    --{
        --description = "Edit user keybinds"   
    --}  
--)
