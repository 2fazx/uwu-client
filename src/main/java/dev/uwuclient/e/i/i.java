package dev.uwuclient.e.i;

public sealed interface i permits i.w, i.o, i.c, i.e, i.p, i.r, i.h, i.s, i.n, i.a {
   public record a(boolean muted) implements i {
   }

   public record c() implements i {
   }

   public record e() implements i {
   }

   public record h(boolean on) implements i {
   }

   public record n(float level) implements i {
   }

   public record o() implements i {
   }

   public record p() implements i {
   }

   public record r(long positionMs) implements i {
   }

   public record s(f.b mode) implements i {
   }

   public record w() implements i {
   }
}
