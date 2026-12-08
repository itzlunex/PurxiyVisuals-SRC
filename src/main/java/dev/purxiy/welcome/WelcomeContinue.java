package dev.purxiy.welcome;

import dev.purxiy.core.asset.AssetMode;

abstract class WelcomeContinue {
   final WelcomeScreen screen;
   final String eyebrow;
   final String title;
   final String subtitle;
   float enteredAt;

   WelcomeContinue(WelcomeScreen screen, String eyebrow, String title, String subtitle) {
      this.screen = screen;
      this.eyebrow = eyebrow;
      this.title = title;
      this.subtitle = subtitle;
   }

   void enter(float time) {
      this.enteredAt = time;
   }

   void leave() {
   }

   float in(float time, int order) {
      float t = (time - this.enteredAt - AssetMode.stagger(0.055F) * (float)order) * AssetMode.CASCADE.speed() / 0.55F;
      return dev.purxiy.core.asset.AssetListener_U.EMPHASIZED.apply(WelcomeHelper_T.clamp01(t));
   }

   boolean full() {
      return false;
   }

   String title() {
      return this.title;
   }

   String nextLabel() {
      return "Continue";
   }

   boolean ready() {
      return true;
   }

   float height(float w) {
      return 0.0F;
   }

   abstract void render(dev.purxiy.ui.canvas.UiCanvas var1, float var2, float var3, float var4, boolean var5);

   boolean mouseDown(float mx, float my, int button) {
      return false;
   }

   void mouseDrag(float mx, float my) {
   }

   void mouseUp(float mx, float my) {
   }

   boolean scroll(float mx, float my, double amount) {
      return false;
   }

   boolean keyPressed(int key) {
      return false;
   }

   boolean charTyped(int codepoint) {
      return false;
   }

   boolean capturesKeys() {
      return false;
   }
}
