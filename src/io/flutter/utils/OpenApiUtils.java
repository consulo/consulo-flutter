/*
 * Copyright 2025 The Chromium Authors. All rights reserved.
 * Use of this source code is governed by a BSD-style license that can be
 * found in the LICENSE file.
 */
package io.flutter.utils;

import consulo.application.Application;
import consulo.application.ApplicationManager;
import consulo.ui.ModalityState;
import consulo.module.Module;
import consulo.module.ModuleManager;
import consulo.project.Project;
import consulo.module.content.ModuleRootManager;
import consulo.content.library.LibraryTable;
import consulo.content.library.LibraryTablesRegistrar;
import consulo.util.lang.function.ThrowableSupplier;
import consulo.virtualFileSystem.VirtualFile;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.function.Predicate;
import java.util.function.Supplier;

public class OpenApiUtils {

  public static @NotNull VirtualFile @NotNull [] getContentRoots(@NotNull Module module) {
    var moduleRootManager = ModuleRootManager.getInstance(module);
    return moduleRootManager == null ? VirtualFile.EMPTY_ARRAY : moduleRootManager.getContentRoots();
  }

  public static @Nullable LibraryTable getLibraryTable(@NotNull Project project) {
    var registrar = LibraryTablesRegistrar.getInstance();
    return registrar == null ? null : registrar.getLibraryTable(project);
  }

  public static @NotNull Module @NotNull [] getModules(@NotNull Project project) {
    var modules = ModuleManager.getInstance(project).getModules();
    return modules == null ? Module.EMPTY_ARRAY : modules;
  }

  public static void safeExecuteOnPooledThread(@NotNull Runnable action) {
    var application = ApplicationManager.getApplication();
    if (application == null) return;
    application.executeOnPooledThread(action);
  }

  public static void safeRunReadAction(@NotNull Runnable runnable) {
    Application application = ApplicationManager.getApplication();
    if (application == null) return;
    application.runReadAction(runnable);
  }

  public static <T> @org.jspecify.annotations.Nullable T safeRunReadAction(@NotNull Supplier<T> computable) {
    Application application = ApplicationManager.getApplication();
    if (application == null) return null;
    return application.runReadAction(computable);
  }


  public static void safeInvokeLater(@NotNull Runnable runnable) {
    Application application = ApplicationManager.getApplication();
    if (application == null) return;
    application.invokeLater(runnable);
  }

  public static void safeInvokeLater(@NotNull Runnable runnable, @NotNull ModalityState state) {
    Application application = ApplicationManager.getApplication();
    if (application == null) return;
    application.invokeLater(runnable, state);
  }

  public static void safeInvokeLater(@NotNull Runnable runnable, @NotNull ModalityState state, @NotNull Predicate<?> disposed) {
    Application application = ApplicationManager.getApplication();
    if (application == null) return;
    // Consulo: invokeLater takes a BooleanSupplier for expiration
    @SuppressWarnings("unchecked") final Predicate<Object> condition = (Predicate<Object>)disposed;
    application.invokeLater(runnable, state, () -> condition.test(null));
  }


  public static void safeInvokeAndWait(@NotNull Runnable runnable) {
    Application application = ApplicationManager.getApplication();
    if (application == null) return;
    application.invokeAndWait(runnable);
  }

  public static <T, E extends Throwable> @org.jspecify.annotations.Nullable T safeRunWriteAction(@NotNull ThrowableSupplier<T, E> computation) throws E {
    Application application = ApplicationManager.getApplication();
    if (application == null) return null;
    return application.runWriteAction(computation);
  }

  public static void safeRunWriteAction(@NotNull Runnable runnable) {
    Application application = ApplicationManager.getApplication();
    if (application == null) return;
    application.runWriteAction(runnable);
  }
}
