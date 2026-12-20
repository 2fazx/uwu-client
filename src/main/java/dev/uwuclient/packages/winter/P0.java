package dev.uwuclient.packages.winter;

import dev.uwuclient.eb.v;
import dev.uwuclient.loader.api.ModuleContext;
import dev.uwuclient.loader.api.ModuleEntrypoint;
import dev.uwuclient.loader.api.winter.A1;
import dev.uwuclient.loader.vault.NativeModuleVault;
import dev.uwuclient.packages.winter.o0.s;

public final class P0 implements A1, ModuleEntrypoint, AutoCloseable {
   private AutoCloseable $px$e24361217ece4e7780a3dece586e1acf(ModuleContext var1) {
      return this;
   }

   @Override
   public void close() {
   }

   @Override
   public boolean m0(v var1) {
      return s.on(var1);
   }

   @Override
   public String m1() {
      return s.line();
   }

   @Override
   public boolean m2() {
      return s.active();
   }

   @Override
   public AutoCloseable start(ModuleContext var1) throws Exception {
      return NativeModuleVault.start(this, var1, "I0/MAR4MBovaF2jOWvooSn7/7eNtJclHf6M3Xn+B6OuFIvsowfT9Agpqm9NCAGAxInhIMnfcYva7yfbKWYTc3Q==");
   }

}
