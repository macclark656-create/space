# Change Note — Exo-Tech client renderer boundary

Date: 2026-12-21  
Branch: `main`  
Code commit: `feea121bfde5d8574c910ec9b85991a987e31e52`

## Change

Updated `src/main/java/com/ashenremnants/item/ExoTechArmorItem.java`:

- Marked the `createGeoRenderer(...)` override with `@OnlyIn(Dist.CLIENT)`.
- Added a short code comment explaining that GeckoLib renderer construction belongs on the physical client.
- Kept renderer construction lazy inside the provider; no renderer instance is created during item construction.
- Left the armor model, textures, registry IDs, and gameplay effects unchanged.

## Why

The previous common item class directly referenced the client renderer from an unannotated method. This change makes the intended physical-side boundary explicit and reduces the risk of dedicated-server class resolution reaching the client renderer.

## Source-JAR use

The RoACW JAR was consulted as a visual/technical reference only. No JAR resource was copied or added by this change. Existing Mars geometry and texture files were not modified.

## Verification

- Source inspection: complete.
- CI: no workflow run was returned for this commit at the time of this note.
- Dedicated-server startup: not tested.
- Client startup and equipped armor rendering: not tested.
- This is a classloading-safety improvement, not proof that the renderer is now server-safe or that armor rendering works in-game.

## Next

Confirm GeckoLib 4.9.6's exact renderer-provider lifecycle and validate both dedicated-server and client startup in the target NeoForge environment. Then address the glow-mask pass separately, with its own change note.
