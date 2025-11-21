package entity;

/**
 * 下载任务分块信息
 */
public class DownloadTask {
    private int taskId;   //任务ID
    private long startPos;   //开始位置
    private long endPos;  //结束位置
    private long downloadedSize;  //已下载大小
    private boolean completed;    //是否完成

    public DownloadTask () {}

    public DownloadTask(int taskId, long startPos, long endPos) {
        this.taskId = taskId;
        this.startPos = startPos;
        this.endPos = endPos;
    }

    public int getTaskId() {
        return taskId;
    }

    public void setTaskId(int taskId) {
        this.taskId = taskId;
    }

    public long getStartPos() {
        return startPos;
    }

    public void setStartPos(long startPos) {
        this.startPos = startPos;
    }

    public long getEndPos() {
        return endPos;
    }

    public void setEndPos(long endPos) {
        this.endPos = endPos;
    }

    public long getDownloadedSize() {
        return downloadedSize;
    }

    public void setDownloadedSize(long downloadedSize) {
        this.downloadedSize = downloadedSize;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }
    /**
     * 获取任务总大小
     */
    public long getTaskSize() {
        return endPos -startPos +1;
    }
    /**
     * 获取任务进度百分比
     */
    public double getProgress() {
        return (double)downloadedSize  / getTaskSize() *100;
    }
}
