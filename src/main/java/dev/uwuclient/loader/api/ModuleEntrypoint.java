package dev.uwuclient.loader.api;

public interface ModuleEntrypoint {
   AutoCloseable start(ModuleContext var1) throws Exception;
}
