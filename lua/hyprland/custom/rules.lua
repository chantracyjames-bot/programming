local window_rules = {
    { -- floating chrome welcome window
        match = {
            title = "Welcome to.*"
        },
        float = true
    },
    { -- floating equibop QuickCSS
        match = { 
            title = "Equicord QuickCSS Editor" 
        }, 
        float = true,
        center = true
    },
    { -- floating heidisql session manager
        match = { 
            title = ".*Session manager:.*" 
        }, 
        float = true,
        center = true,
        size = { 
            1067, 
            567 
        }
    },
    {
        match = {
            class = "org.gnome.TextEditor"
        },
        float = true,
        center = true,
        size = {
            800,
            600
        }
    },
    { -- floating jetbrains agreement windows
        match = {
            class = "jetbrains.*",
            title = ".*(.*Data Sharing.*|.*User Agreement.*).*"
        },
        float = true,
        center = true
    },
    { -- floating jetbrains plugin windows
        match = {
            class = "jetbrains.*",
            title = ".*(.*Plugins.*|.*Error.*|Commit|Git).*"
        },
        float = true,
        center = true,
        size = {
            800,
            600
        }
    },
    { -- floating java programs
        match = { 
            class = ".*(exercises|projects|tarcy|tracy|java-lang-Thread).*" 
        }, 
        float = true,
        center = true
    },
    { -- floating nemo file picker
        match = { 
            class = "xdg-desktop-portal-gtk", 
            title = ".*(Create|Open|Select).*" 
        }, 
        float = true,
        center = true,
        size = {
            800,
            600
        }
    },
    { -- floating netbeans SwingGUI
        match = { 
            class = "Apache NetBeans IDE 30", 
            title = "negative:Apache NetBeans IDE 30" 
        }, 
        float = true
    },
    { -- floating obsidian sub-windows
        match = { 
            class = "md.obsidian.Obsidian" ,
            title = ".*(Community.*|Settings.*).*"
        }, 
        float = true 
    },
    { -- floating openrgb
        match = {
            class = "org.openrgb.OpenRGB"
        },
        float = true
    },
    { -- floating thinkfan-ui
        match = { 
            class = "thinkfan-ui" 
        }, 
        float = true
    },
    { -- floating python Tk windows
        match = {
            class = "(Tkinter-gui|Tk)"
        },
        float = true
    },
    { -- floating vscodium projects
        match = {
            title = ".*(Projects).*"
        },
        float = true
    },
    { -- floating volume controls
        match = { 
            class = ".*(org.pulseaudio.pavucontrol|com.saivert.pwvucontrol|pavucontrol-qt).*" 
        }, 
        float = true,
        size = { 
            700, 
            400 
        }
    }
}

for _, rule in ipairs(window_rules) do
    hl.window_rule(rule)
end
