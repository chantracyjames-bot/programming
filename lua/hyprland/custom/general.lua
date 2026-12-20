-- Groupbar Header adjustments
hl.config({
    -- since i like packing windows
    group = {
        -- the actual groupbar
        groupbar = {
            height = 1,
            font_size = 2,
            gaps_out = 0,
            --gaps_in = 0,
            col = {
                active = "rgba(cba6f7ff)", 
                inactive = "rgba(313244cc)", 
                locked_active = "rgba(cba6f7ff)",
                locked_inactive = "rgba(313244cc)",
            },
        },
        -- the border around windows when grouped
        col = {
            border_active = "rgba(cba6f7ff)",
            border_inactive = "rgba(313244cc)",
            border_locked_active = "rgba(cba6f7ff)",
            border_locked_inactive = "rgba(313244cc)",
        },
    },

    -- i like transparency
    decoration = {
        active_opacity = 0.90,      
        inactive_opacity = 0.90,       
        fullscreen_opacity = 1.0,
    },
})

-- gestures stuff
local gestures = {
    {
        fingers = 3,
        direction = "pinch",
        action = "fullscreen"
    },
    {
        fingers = 3,
        direction = "horizontal",
        action = "workspace"
    },
    {
        fingers = 3,
        direction = "down",
        action = function()
            hl.dispatch(hl.dsp.global("quickshell:overviewWorkspacesToggle"))
        end
    },
    {
        fingers = 3,
        direction = "up",
        action = function()
            hl.dispatch(hl.dsp.global("quickshell:overviewWorkspacesToggle"))
        end
    }
}

for _, gesture in pairs(gestures) do
    hl.gesture(gesture)
end