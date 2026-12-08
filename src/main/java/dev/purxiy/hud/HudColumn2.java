package dev.purxiy.hud;

import dev.purxiy.core.setting.StringSetting;
import dev.purxiy.core.setting.ModeSetting;
import dev.purxiy.gfx.GfxHelper_L;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class HudColumn2 extends HudElement {
   static final int SLOTS = 8;
   static final String ROW = "Row";
   static final String COLUMN = "Column";
   final StringSetting members;
   final ModeSetting axis;
   final List<HudElement> list = new ArrayList<>();
   private float[] offsetX = new float[4];
   private float[] offsetY = new float[4];
   private float[] slotStart = new float[4];
   private float[] slotLength = new float[4];
   private float sideChoice = -1.0F;
   private final dev.purxiy.core.asset.AssetHelper_O align = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);

   HudColumn2(int index) {
      super("hud_group_" + index, "Group", "Elements merged into one panel", "link", 0.0, 0.0, dev.purxiy.core.module.ModuleRegistry.HUD, "group" + index + "_", 0.6);
      this.members = dev.purxiy.core.module.ModuleRegistry.HUD.internal(new StringSetting("group" + index + "_members", "Members", null, "", 512));
      this.axis = dev.purxiy.core.module.ModuleRegistry.HUD.internal(new ModeSetting("group" + index + "_axis", "Direction", null, "Row", List.of("Row", "Column")));
      this.size.visibleWhen(() -> false);
      this.background.visibleWhen(() -> false);
      this.opacity.visibleWhen(() -> false);
   }

   boolean row() {
      return this.axis.is("Row");
   }

   boolean free() {
      return this.members.get().isEmpty();
   }

   void resolve(Map<String, HudElement> byId, Set<HudElement> claimed) {
      this.list.clear();
      String value = this.members.get();
      if (!value.isEmpty()) {
         for (String id : value.split(",")) {
            HudElement element = byId.get(id.trim());
            if (element != null && element.mergeable() && claimed.add(element)) {
               this.list.add(element);
            }
         }

         this.ensure(this.list.size());
      }
   }

   void setMembers(List<HudElement> elements) {
      List<HudElement> copy = List.copyOf(elements);
      StringBuilder ids = new StringBuilder();

      for (HudElement element : copy) {
         if (!ids.isEmpty()) {
            ids.append(',');
         }

         ids.append(element.id());
      }

      this.members.set(ids.toString());
      this.list.clear();
      this.list.addAll(copy);
      this.ensure(this.list.size());
   }

   void clear() {
      this.sideChoice = -1.0F;
      this.members.reset();
      this.axis.reset();
      this.list.clear();
      this.posX.reset();
      this.posY.reset();
      this.placed.reset();
      this.size.reset();
      this.background.reset();
      this.opacity.reset();
   }

   void appear() {
      float present = 0.0F;

      for (HudElement member : this.list) {
         present = Math.max(present, member.laidOut ? member.presence.value() : 0.0F);
      }

      this.presence.snap(present);
      this.positioned = false;
   }

   List<HudElement> present() {
      List<HudElement> out = new ArrayList<>();

      for (HudElement member : this.list) {
         if (member.laidOut && member.presence.value() > 0.3F) {
            out.add(member);
         }
      }

      return out;
   }

   @Override
   protected boolean shown() {
      for (HudElement member : this.list) {
         if (member.shown()) {
            return true;
         }
      }

      return false;
   }

   @Override
   protected boolean hasContent(HudHelper_W ctx) {
      for (HudElement member : this.list) {
         if (member.wanted) {
            return true;
         }
      }

      return false;
   }

   @Override
   protected boolean mergeable() {
      return true;
   }

   @Override
   protected float cornerRadius() {
      float h = this.contentHeight();
      return this.row() && h <= 26.0F ? h / 2.0F : 8.0F;
   }

   @Override
   protected void measure(HudHelper_W ctx, float[] out) {
      int n = this.list.size();
      this.ensure(n);
      boolean row = this.row();
      float along = 0.0F;
      float across = 0.0F;

      for (int i = 0; i < n; i++) {
         HudElement member = this.list.get(i);
         float p = member.laidOut ? ease(member.presence.value()) : 0.0F;
         float length = member.laidOut ? (row ? member.width : member.height) : 0.0F;
         this.slotStart[i] = along;
         this.slotLength[i] = length * p;
         along += length * p;
         if (member.laidOut) {
            across = Math.max(across, (row ? member.height : member.width) * p);
         }
      }

      float side = row ? 0.5F : this.side(ctx);

      for (int ix = 0; ix < n; ix++) {
         HudElement member = this.list.get(ix);
         if (member.laidOut) {
            float length = row ? member.width : member.height;
            float a = this.slotStart[ix] + (this.slotLength[ix] - length) / 2.0F;
            float b = (across - (row ? member.height : member.width)) * side;
            this.offsetX[ix] = row ? a : b;
            this.offsetY[ix] = row ? b : a;
         }
      }

      out[0] = row ? along : across;
      out[1] = row ? across : along;
   }

   private float side(HudHelper_W ctx) {
      float center = this.x + this.screenWidth() / 2.0F;
      float middle = ctx.width / 2.0F;
      float off = Math.abs(center - middle) / Math.max(1.0F, ctx.width);
      float next = this.sideChoice == 0.5F ? (off > 0.1F ? (float)(center > middle ? 1 : 0) : 0.5F) : (off < 0.06F ? 0.5F : (center > middle ? 1.0F : 0.0F));
      if (this.sideChoice < 0.0F) {
         this.align.snap(next);
      }

      this.sideChoice = next;
      return this.align.target(next).update(ctx.dt);
   }

   @Override
   protected void render(dev.purxiy.gfx.GfxAlphaDepth c, HudHelper_W ctx) {
      float w = this.contentWidth();
      float h = this.contentHeight();
      this.panel(c, 0.0F, 0.0F, w, h, this.cornerRadius());
      boolean row = this.row();
      float previous = -1.0F;

      for (int i = 0; i < this.list.size(); i++) {
         HudElement member = this.list.get(i);
         if (member.laidOut) {
            float p = Math.max(0.0F, Math.min(1.0F, member.presence.value()));
            if (previous >= 0.0F) {
               int color = GfxHelper_L.withAlpha(-1, 0.14F * Math.min(previous, p));
               float at = this.slotStart[i];
               if (row) {
                  float inset = Math.min(h * 0.28F, 8.0F);
                  c.roundRect(at - 0.5F, inset, 1.0F, h - inset * 2.0F, 0.5F, color);
               } else {
                  c.roundRect(7.0F, at - 0.5F, w - 14.0F, 1.0F, 0.5F, color);
               }
            }

            previous = p;
         }
      }
   }

   void placeMembers(HudHelper_W ctx) {
      float s = this.renderScale.value();
      float gx = this.renderX.value();
      float gy = this.renderY.value();
      float target = this.scale();

      for (int i = 0; i < this.list.size(); i++) {
         HudElement member = this.list.get(i);
         if (member.laidOut) {
            member.x = this.x + this.offsetX[i] * target;
            member.y = this.y + this.offsetY[i] * target;
            float bx = gx + this.offsetX[i] * s;
            float by = gy + this.offsetY[i] * s;
            if (!member.positioned) {
               member.dockX.snap(0.0F);
               member.dockY.snap(0.0F);
               member.dockScale.snap(0.0F);
               member.positioned = true;
            } else if (member.dockedTo != this || member.dockedSlot != i) {
               member.dockX.snap(member.renderX.value() - bx);
               member.dockY.snap(member.renderY.value() - by);
               member.dockScale.snap(member.renderScale.value() - s);
            }

            member.dockedTo = this;
            member.dockedSlot = i;
            member.renderX.snap(bx + member.dockX.target(0.0F).update(ctx.dt));
            member.renderY.snap(by + member.dockY.target(0.0F).update(ctx.dt));
            member.renderScale.snap(s + member.dockScale.target(0.0F).update(ctx.dt));
         }
      }
   }

   void slotRect(int i, float[] out) {
      float s = this.renderScale.value();
      boolean row = this.row();
      float start = this.slotStart[i] * s;
      float length = this.slotLength[i] * s;
      out[0] = this.renderX.value() + (row ? start : 0.0F);
      out[1] = this.renderY.value() + (row ? 0.0F : start);
      out[2] = row ? length : this.renderWidth();
      out[3] = row ? this.renderHeight() : length;
   }

   float boundary(int i) {
      return (this.row() ? this.renderX.value() : this.renderY.value()) + this.slotStart[i] * this.renderScale.value();
   }

   static void preferredSize(List<HudElement> elements, boolean row, float[] out) {
      float along = 0.0F;
      float across = 0.0F;

      for (HudElement element : elements) {
         if (element.laidOut) {
            along += row ? element.width : element.height;
            across = Math.max(across, row ? element.height : element.width);
         }
      }

      out[0] = row ? along : across;
      out[1] = row ? across : along;
   }

   private void ensure(int n) {
      if (this.offsetX.length < n) {
         int size = Math.max(n, this.offsetX.length * 2);
         this.offsetX = new float[size];
         this.offsetY = new float[size];
         this.slotStart = new float[size];
         this.slotLength = new float[size];
      }
   }

   private static float ease(float p) {
      p = Math.max(0.0F, Math.min(1.0F, p));
      return p * p * (3.0F - 2.0F * p);
   }
}
