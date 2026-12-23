package net.badlion.a;
import mc.*;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public enum MT {
   OPEN_SANS_BOLD(
      0,
      Arrays.asList(
         "/assets/minecraft/blc/font/ttf/bold/OpenSans-Bold.ttf",
         "/assets/minecraft/blc/font/otf/NotoSansJP-Bold.otf",
         "/assets/minecraft/blc/font/otf/NotoSansKR-Bold.otf",
         "/assets/minecraft/blc/font/otf/NotoSansTC-Bold.otf",
         "/assets/minecraft/blc/font/ttf/bold/Cairo-Bold.ttf",
         "/assets/minecraft/blc/font/ttf/bold/Rubik-Bold.ttf",
         "/assets/minecraft/blc/font/ttf/bold/KurintoSans-Bd.ttf"
      ),
      Arrays.asList(
         "/assets/minecraft/blc/font/ttf/bold/OpenSans-ExtraBold.ttf",
         "/assets/minecraft/blc/font/ttf/bold/Rubik-ExtraBold.ttf",
         "/assets/minecraft/blc/font/ttf/bold/KurintoSans-Bd.ttf"
      ),
      Arrays.asList(
         "/assets/minecraft/blc/font/ttf/italic/OpenSans-BoldItalic.ttf",
         "/assets/minecraft/blc/font/ttf/italic/Rubik-BoldItalic.ttf",
         "/assets/minecraft/blc/font/ttf/italic/KurintoSans-BdIt.ttf"
      ),
      Arrays.asList(
         "/assets/minecraft/blc/font/ttf/italic/OpenSans-ExtraBoldItalic.ttf",
         "/assets/minecraft/blc/font/ttf/italic/Rubik-ExtraBoldItalic.ttf",
         "/assets/minecraft/blc/font/ttf/italic/KurintoSans-BdIt.ttf"
      )
   ),
   OPEN_SANS_SEMIBOLD(
      0,
      Arrays.asList(
         "/assets/minecraft/blc/font/ttf/OpenSans-SemiBold.ttf",
         "/assets/minecraft/blc/font/otf/NotoSansJP-Medium.otf",
         "/assets/minecraft/blc/font/otf/NotoSansKR-Medium.otf",
         "/assets/minecraft/blc/font/otf/NotoSansTC-Medium.otf",
         "/assets/minecraft/blc/font/ttf/Cairo-SemiBold.ttf",
         "/assets/minecraft/blc/font/ttf/Rubik-Medium.ttf",
         "/assets/minecraft/blc/font/ttf/KurintoSans-SemBd.ttf"
      ),
      Arrays.asList(
         "/assets/minecraft/blc/font/ttf/bold/OpenSans-Bold.ttf",
         "/assets/minecraft/blc/font/ttf/bold/Rubik-Bold.ttf",
         "/assets/minecraft/blc/font/ttf/bold/KurintoSans-Bd.ttf"
      ),
      Arrays.asList(
         "/assets/minecraft/blc/font/ttf/italic/OpenSans-SemiBoldItalic.ttf",
         "/assets/minecraft/blc/font/ttf/italic/Rubik-MediumItalic.ttf",
         "/assets/minecraft/blc/font/ttf/italic/KurintoSans-SemBdIt.ttf"
      ),
      Arrays.asList(
         "/assets/minecraft/blc/font/ttf/italic/OpenSans-BoldItalic.ttf",
         "/assets/minecraft/blc/font/ttf/italic/Rubik-BoldItalic.ttf",
         "/assets/minecraft/blc/font/ttf/italic/KurintoSans-BdIt.ttf"
      )
   ),
   OPEN_SANS_REGULAR(
      0,
      Arrays.asList("/assets/minecraft/blc/font/ttf/OpenSans-Regular.ttf", "/assets/minecraft/blc/font/ttf/KurintoSans-Rg.ttf"),
      Arrays.asList("/assets/minecraft/blc/font/ttf/bold/OpenSans-SemiBold.ttf", "/assets/minecraft/blc/font/ttf/KurintoSans-SemBd.ttf"),
      Arrays.asList("/assets/minecraft/blc/font/ttf/italic/OpenSans-Italic.ttf", "/assets/minecraft/blc/font/ttf/italic/KurintoSans-It.ttf"),
      Arrays.asList("/assets/minecraft/blc/font/ttf/italic/OpenSans-SemiBoldItalic.ttf", "/assets/minecraft/blc/font/ttf/italic/KurintoSans-SemBdIt.ttf")
   ),
   ROBOTO_LIGHT(
      0,
      Arrays.asList("/assets/minecraft/blc/font/ttf/roboto/Roboto-Light.ttf", "/assets/minecraft/blc/font/ttf/KurintoSans-Rg.ttf"),
      Arrays.asList("/assets/minecraft/blc/font/ttf/roboto/Roboto-Medium.ttf", "/assets/minecraft/blc/font/ttf/KurintoSans-Rg.ttf"),
      Arrays.asList("/assets/minecraft/blc/font/ttf/roboto/Roboto-LightItalic.ttf", "/assets/minecraft/blc/font/ttf/italic/KurintoSans-It.ttf"),
      Arrays.asList("/assets/minecraft/blc/font/ttf/roboto/Roboto-MediumItalic.ttf", "/assets/minecraft/blc/font/ttf/italic/KurintoSans-SemBdIt.ttf")
   ),
   ROBOTO_REGULAR(
      0,
      Arrays.asList("/assets/minecraft/blc/font/ttf/roboto/Roboto-Regular.ttf", "/assets/minecraft/blc/font/ttf/KurintoSans-Rg.ttf"),
      Arrays.asList("/assets/minecraft/blc/font/ttf/roboto/Roboto-Bold.ttf", "/assets/minecraft/blc/font/ttf/KurintoSans-Bd.ttf"),
      Arrays.asList("/assets/minecraft/blc/font/ttf/roboto/Roboto-Italic.ttf", "/assets/minecraft/blc/font/ttf/italic/KurintoSans-It.ttf"),
      Arrays.asList("/assets/minecraft/blc/font/ttf/roboto/Roboto-BoldItalic.ttf", "/assets/minecraft/blc/font/ttf/italic/KurintoSans-BdIt.ttf")
   ),
   ROBOTO_BOLD(
      0,
      Arrays.asList("/assets/minecraft/blc/font/ttf/roboto/Roboto-Bold.ttf", "/assets/minecraft/blc/font/ttf/KurintoSans-Bd.ttf"),
      Collections.emptyList(),
      Collections.emptyList(),
      Collections.emptyList()
   ),
   MINECRAFT(
      0, Collections.singletonList("/assets/minecraft/blc/font/ttf/minecraft.ttf"), Collections.emptyList(), Collections.emptyList(), Collections.emptyList()
   ),
   FJALLA_ONE(
      0,
      Collections.singletonList("/assets/minecraft/blc/font/ttf/FjallaOne-Regular.ttf"),
      Collections.emptyList(),
      Collections.emptyList(),
      Collections.emptyList()
   );

   private final List<String> paths;
   private final List<String> boldPaths;
   private final List<String> italicPaths;
   private final List<String> boldItalicPaths;
   private final int renderLoadOptions;

   private MT(int var3, List<String> var4, List<String> var5, List<String> var6, List<String> var7) {
      this.paths = var4;
      this.boldPaths = var5;
      this.italicPaths = var6;
      this.boldItalicPaths = var7;
      this.renderLoadOptions = var3;
   }

   public List<String> getPaths() {
      return this.paths;
   }

   public List<String> getBoldPaths() {
      return this.boldPaths;
   }

   public List<String> getItalicPaths() {
      return this.italicPaths;
   }

   public List<String> getBoldItalicPaths() {
      return this.boldItalicPaths;
   }

   public int getRenderLoadOptions() {
      return this.renderLoadOptions;
   }
}
