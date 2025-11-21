package entity;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 下载信息实体类
 */
public class DownloadInfo implements Serializable {
    private static final long serialVersionUID = 1L;
    private String url;
    private String fileName;
    private String savePath;
    private long fileSize; //文件总大小
    private long downloadedSize;  //已下载大小
    private DownloadStatus status;  //下载状态
    private int threadCount; //线程数
    private LocalDateTime startTime; //开始时间
    private LocalDateTime endTime;   //结束时间
    private double speed;     //下载速度 KB/s

    public enum DownloadStatus {
        READY,DOWNLOADING,PAUSED,COMPLETED,ERROR,CANCELLED
    }
    public DownloadInfo(){}

    public DownloadInfo(String url, String fileName, String savePath, int threadCount) {
        this.url = url;
        this.fileName = fileName;
        this.savePath = savePath;
        this.threadCount = threadCount;
        this.status=DownloadStatus.READY;
        this.startTime = LocalDateTime.now();
        this.downloadedSize = 0;
        this.fileSize = 0;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getSavePath() {
        return savePath;
    }

    public void setSavePath(String savePath) {
        this.savePath = savePath;
    }

    public long getFileSize() {
        return fileSize;
    }

    public void setFileSize(long fileSize) {
        this.fileSize = fileSize;
    }

    public long getDownloadedSize() {
        return downloadedSize;
    }

    public void setDownloadedSize(long downloadedSize) {
        this.downloadedSize = downloadedSize;
    }

    public DownloadStatus getStatus() {
        return status;
    }

    public void setStatus(DownloadStatus status) {
        this.status = status;
    }

    public int getThreadCount() {
        return threadCount;
    }

    public void setThreadCount(int threadCount) {
        this.threadCount = threadCount;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }

    public double getSpeed() {
        return speed;
    }

    public void setSpeed(double speed) {
        this.speed = speed;
    }
    /**
     * 获取下载进度百分比
     */
    public double getProgress() {
        if (fileSize== 0) return 0;
        return (double) downloadedSize/fileSize * 100;
    }
    /**
     * 获取已用时间（秒）
     */
    public long getElapsedTime() {
        if (startTime == null) return 0;
        LocalDateTime end = (endTime !=null) ? endTime:LocalDateTime.now();
        return java.time.Duration.between(startTime,end).getSeconds();
    }

    /**
     * 获取剩余时间(秒)
     */
    public long getRemainingTime() {
        if (speed == 0 || fileSize == downloadedSize)  return 0;
        return (long) ((fileSize-downloadedSize)/(speed*1024));
    }
    @Override
    public String toString(){
        return String.format("文件： %s,进度： %.2f%%,状态： %s",fileName,getProgress(),status);
    }


}

