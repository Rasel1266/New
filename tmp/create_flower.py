import math
import subprocess

# Generate SVG of the green & white chrysanthemum dahlia flower on black background
# Matches the reference image:
# - Black background (#000000)
# - Flower blooming from mid-left radiating outward to right and down
# - Inner petals: intense lime & emerald green (#22c55e, #16a34a, #4ade80, #15803d)
# - Mid petals: white with distinct green pinstripes/veins and lime-green tips
# - Outer petals: large milky-white petals (#f8fafc) with subtle soft green gradients and shadows

W = 1080
H = 1920

svg_parts = []
svg_parts.append(f'<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 {W} {H}" width="{W}" height="{H}">')
svg_parts.append('<defs>')

# Gradients
svg_parts.append('''
  <radialGradient id="bgGlow" cx="20%" cy="45%" r="60%">
    <stop offset="0%" stop-color="#041a0d" stop-opacity="0.8"/>
    <stop offset="50%" stop-color="#020a05" stop-opacity="0.5"/>
    <stop offset="100%" stop-color="#000000" stop-opacity="1.0"/>
  </radialGradient>

  <linearGradient id="innerGreenGrad" x1="0%" y1="100%" x2="0%" y2="0%">
    <stop offset="0%" stop-color="#064e3b"/>
    <stop offset="30%" stop-color="#059669"/>
    <stop offset="70%" stop-color="#10b981"/>
    <stop offset="100%" stop-color="#84cc16"/>
  </linearGradient>

  <linearGradient id="limeVeinGrad" x1="0%" y1="100%" x2="0%" y2="0%">
    <stop offset="0%" stop-color="#10b981" stop-opacity="0.9"/>
    <stop offset="50%" stop-color="#4ade80" stop-opacity="0.8"/>
    <stop offset="100%" stop-color="#a3e635" stop-opacity="0.9"/>
  </linearGradient>

  <linearGradient id="outerWhiteGrad" x1="20%" y1="80%" x2="80%" y2="20%">
    <stop offset="0%" stop-color="#143422" stop-opacity="0.6"/>
    <stop offset="25%" stop-color="#ecfdf5" stop-opacity="0.95"/>
    <stop offset="85%" stop-color="#ffffff" stop-opacity="1.0"/>
    <stop offset="100%" stop-color="#86efac" stop-opacity="0.9"/>
  </linearGradient>
''')
svg_parts.append('</defs>')

# Pure black background + soft ambient emerald glow
svg_parts.append(f'<rect width="{W}" height="{H}" fill="#000000"/>')
svg_parts.append(f'<rect width="{W}" height="{H}" fill="url(#bgGlow)"/>')

# Flower center coordinates (in left-center area matching the photo)
cx = 120
cy = 820

def draw_petal(angle_deg, length, width, curve_deg, color_fill, stroke_color=None, stroke_w=1, veins=True, tip_green=True):
    rad = math.radians(angle_deg)
    c_rad = math.radians(angle_deg + curve_deg)
    
    # Base point
    bx = cx + 40 * math.cos(rad)
    by = cy + 40 * math.sin(rad)
    
    # Tip point
    tx = cx + length * math.cos(c_rad)
    ty = cy + length * math.sin(c_rad)
    
    # Control points for left and right curves of petal
    perp_rad1 = rad + math.pi / 2
    perp_rad2 = c_rad + math.pi / 2
    
    w1 = width * 0.4
    w2 = width * 1.0
    w3 = width * 0.3
    
    mid_dist = length * 0.55
    mx1 = cx + mid_dist * math.cos(rad + math.radians(curve_deg * 0.4)) + w2 * math.cos(perp_rad1)
    my1 = cy + mid_dist * math.sin(rad + math.radians(curve_deg * 0.4)) + w2 * math.sin(perp_rad1)
    
    mx2 = cx + mid_dist * math.cos(rad + math.radians(curve_deg * 0.6)) - w2 * math.cos(perp_rad2)
    my2 = cy + mid_dist * math.sin(rad + math.radians(curve_deg * 0.6)) - w2 * math.sin(perp_rad2)
    
    path = f"M {bx},{by} Q {mx1},{my1} {tx},{ty} Q {mx2},{my2} {bx},{by} Z"
    stroke_attr = f'stroke="{stroke_color}" stroke-width="{stroke_w}"' if stroke_color else 'stroke="none"'
    svg_parts.append(f'<path d="{path}" fill="{color_fill}" {stroke_attr}/>')
    
    # If veins requested, draw 3-5 delicate longitudinal green pinstripes
    if veins:
        for offset in [-0.5, -0.2, 0.0, 0.2, 0.5]:
            vx1 = bx + (w1 * offset * 0.5) * math.cos(perp_rad1)
            vy1 = by + (w1 * offset * 0.5) * math.sin(perp_rad1)
            vmx = (mx1 + mx2)/2 + (w2 * offset * 0.6) * math.cos((perp_rad1 + perp_rad2)/2)
            vmy = (my1 + my2)/2 + (w2 * offset * 0.6) * math.sin((perp_rad1 + perp_rad2)/2)
            vtx = tx - (5 * offset)
            vty = ty - (5 * offset)
            opacity = 0.85 - abs(offset) * 0.35
            svg_parts.append(f'<path d="M {vx1},{vy1} Q {vmx},{vmy} {vtx},{vty}" stroke="#22c55e" stroke-width="2.5" fill="none" opacity="{opacity}"/>')
            svg_parts.append(f'<path d="M {vx1},{vy1} Q {vmx},{vmy} {vtx},{vty}" stroke="#86efac" stroke-width="1.0" fill="none" opacity="{opacity * 0.8}"/>')

    if tip_green:
        # Subtle lime green tip glow
        svg_parts.append(f'<circle cx="{tx}" cy="{ty}" r="{width*0.22}" fill="#84cc16" opacity="0.6"/>')

# 1. LAYER 1: Deep Background Large Outer Petals (Spreading into right and downward)
outer_angles = [-65, -45, -30, -15, 0, 15, 30, 45, 60, 75, 90, 105, 120, 135]
for a in outer_angles:
    for sub in [-4, 4]:
        ang = a + sub
        length = 750 + 180 * math.cos(math.radians(ang * 0.7))
        width = 110 + 20 * math.sin(math.radians(ang))
        draw_petal(ang, length, width, curve_deg=-15, color_fill="#e2e8f0", stroke_color="#1e293b", stroke_w=1.5, veins=True, tip_green=True)

# 2. LAYER 2: Middle Outer Broad White Petals with Green Striations
mid_outer_angles = [-55, -38, -22, -8, 8, 22, 38, 52, 68, 82, 98, 112, 128]
for a in mid_outer_angles:
    length = 620 + 130 * math.cos(math.radians(a * 0.8))
    width = 95
    draw_petal(a, length, width, curve_deg=-10, color_fill="#ffffff", stroke_color="#94a3b8", stroke_w=1, veins=True, tip_green=True)

# 3. LAYER 3: Middle Petals with more prominent green-white transition
mid_angles = [-50, -35, -20, -5, 10, 25, 40, 55, 70, 85, 100, 115]
for a in mid_angles:
    for offset in [-3, 3]:
        ang = a + offset
        length = 480 + 90 * math.cos(math.radians(ang))
        width = 80
        draw_petal(ang, length, width, curve_deg=-5, color_fill="#f0fdf4", stroke_color="#15803d", stroke_w=1.2, veins=True, tip_green=True)

# 4. LAYER 4: Inner Vibrant Green Chrysanthemum Petals (dense, tightly curled)
inner_angles = range(-70, 130, 8)
for a in inner_angles:
    length = 260 + 80 * math.sin(math.radians(a * 1.5))
    width = 50
    draw_petal(a, length, width, curve_deg=10, color_fill="url(#innerGreenGrad)", stroke_color="#14532d", stroke_w=1.5, veins=True, tip_green=True)

# 5. Core center dense green buds and tightly clustered florets
core_angles = range(-80, 140, 6)
for a in core_angles:
    length = 130 + 40 * math.sin(math.radians(a * 2.0))
    width = 32
    draw_petal(a, length, width, curve_deg=18, color_fill="#15803d", stroke_color="#4ade80", stroke_w=1.2, veins=False, tip_green=True)

# Subtle vignette / lighting overlay
svg_parts.append(f'''
<radialGradient id="vignette" cx="20%" cy="45%" r="75%">
  <stop offset="0%" stop-color="#ffffff" stop-opacity="0.12"/>
  <stop offset="60%" stop-color="#000000" stop-opacity="0.0"/>
  <stop offset="100%" stop-color="#000000" stop-opacity="0.85"/>
</radialGradient>
<rect width="{W}" height="{H}" fill="url(#vignette)"/>
''')

svg_parts.append('</svg>')

with open("/tmp/flower_render.svg", "w") as f:
    f.write("\n".join(svg_parts))

print("SVG generated successfully at /tmp/flower_render.svg")
