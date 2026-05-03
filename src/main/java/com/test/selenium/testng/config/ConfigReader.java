package com.test.selenium.testng.config;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.concurrent.locks.ReentrantReadWriteLock;

import org.apache.commons.configuration2.PropertiesConfiguration;
import org.apache.commons.configuration2.builder.FileBasedConfigurationBuilder;
import org.apache.commons.configuration2.builder.fluent.Parameters;
import org.apache.commons.configuration2.convert.DefaultListDelimiterHandler;
import org.apache.commons.configuration2.ex.ConfigurationException;

import com.test.selenium.testng.utils.Log;

public class ConfigReader {
    
    private static final String rootPath = "src/test/resources/";

    private static final ReentrantReadWriteLock lock = new ReentrantReadWriteLock();

    private static final FileBasedConfigurationBuilder<PropertiesConfiguration> generalBuilder;
    
    static {
        generalBuilder = createBuilder(Config.CONFIG_URL);   
    }

    private static FileBasedConfigurationBuilder<PropertiesConfiguration> createBuilder(String path) {
        try {
            File file = getConfigFile(path);
            Parameters params = new Parameters();
            FileBasedConfigurationBuilder<PropertiesConfiguration> builder = 
                new FileBasedConfigurationBuilder<>(PropertiesConfiguration.class)
                .configure(params.fileBased()
                    .setFile(file)
                    .setListDelimiterHandler(new DefaultListDelimiterHandler(',')));
            // ÖNEMLI: AutoSave kapatıldı, manuel kontrol sağlanıyor
            builder.setAutoSave(false);
            return builder;
        } catch (Exception e) {
            throw new RuntimeException("Config builder başlatılamadı: " + path, e);
        }
    }

    private static File getConfigFile(String path) throws Exception {
        File srcTestFile = new File(rootPath + path);
        if (srcTestFile.exists()) {
            return srcTestFile;
        }

        File srcMainFile = new File(rootPath + path);
        if (srcMainFile.exists()) {
            return srcMainFile;
        }

        URL resourceUrl = ConfigReader.class.getClassLoader().getResource(path);
        if (resourceUrl != null && "file".equals(resourceUrl.getProtocol())) {
            return new File(resourceUrl.toURI());
        }

        File physicalFile = new File(path);
        if (!physicalFile.exists()) {
            if (physicalFile.getParentFile() != null) {
                physicalFile.getParentFile().mkdirs();
            }
            physicalFile.createNewFile();
        }
        return physicalFile;
    }

    private static void setInternal(FileBasedConfigurationBuilder<PropertiesConfiguration> builder, String key, Object value) {   
        lock.writeLock().lock();
        File targetFile = null;
        File backupFile = null;
        try {
            PropertiesConfiguration config = builder.getConfiguration();
            targetFile = builder.getFileHandler().getFile();
            if (targetFile.exists() && targetFile.length() > 0) {
                backupFile = new File(targetFile.getAbsolutePath() + ".backup");
                Files.copy(targetFile.toPath(), backupFile.toPath(), 
                          StandardCopyOption.REPLACE_EXISTING);
            }
            config.setProperty(key, value);
            builder.save();
            builder.resetResult();
            if (backupFile != null && backupFile.exists()) {
                backupFile.delete();
            }
            Log.info("KAYIT BAŞARILI! [" + key + " = " + value + "] -> DİZİN: " + targetFile.getAbsolutePath());
        } catch (ConfigurationException | IOException e) {
            Log.error("KAYIT HATASI: " + key, e);
            if (backupFile != null && backupFile.exists() && targetFile != null) {
                restoreFromBackup(backupFile, targetFile);
            }
            throw new RuntimeException("Dosya yazılamadı! Key: " + key, e);
        } finally {
            lock.writeLock().unlock();
        }
    }

    private static void restoreFromBackup(File backupFile, File targetFile) {
        try {
            if (backupFile.exists()) {
                Files.copy(backupFile.toPath(), targetFile.toPath(), StandardCopyOption.REPLACE_EXISTING);
                Log.info("Backup'tan geri yükleme başarılı: " + targetFile.getName());
            }
        } catch (IOException restoreError) {
            Log.error("Backup geri yükleme hatası!", restoreError);
        }
    }

    private static String getInternal(FileBasedConfigurationBuilder<PropertiesConfiguration> builder, String key) {
    	String systemValue = System.getProperty(key);
        if (systemValue != null) {
            return systemValue;
        }
        lock.readLock().lock();
        try {
            Object val = builder.getConfiguration().getProperty(key);
            return (val != null) ? String.valueOf(val) : null;
        } catch (ConfigurationException e) {
            Log.error("OKUMA HATASI: " + key, e);
            return null;
        } finally {
            lock.readLock().unlock();
        }
    }

    public static String getProperty(String key) { 
        return getInternal(generalBuilder, key); 
    }
    
    public static void setProperty(String key, Object value) { 
        setInternal(generalBuilder, key, value); 
    }
      
    public static void cleanupBackups() {
        cleanupBackupForBuilder(generalBuilder);
    }
    
    private static void cleanupBackupForBuilder(
            FileBasedConfigurationBuilder<PropertiesConfiguration> builder) {
        try {
            File configFile = builder.getFileHandler().getFile();
            File backupFile = new File(configFile.getAbsolutePath() + ".backup");
            if (backupFile.exists()) {
                backupFile.delete();
                Log.info("Backup temizlendi: " + backupFile.getName());
            }
        } catch (Exception e) {
            Log.error("Backup temizleme hatası", e);
        }
    }
    
    public static void reloadAll() {
        lock.writeLock().lock();
        try {
            generalBuilder.resetResult();
            Log.info("Config cache resetlendi (reloadAll)");
        } finally {
            lock.writeLock().unlock();
        }
    }
}