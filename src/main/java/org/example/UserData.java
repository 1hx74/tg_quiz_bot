package org.example;

class UserData {
    public UserData() {}
    public UserData(String chatId, boolean isMenu, String nameQuiz,
                String statusQuiz, int indexQuiz, long[] allScore) {
        this.chatId = chatId;
        this.isMenu = isMenu;
        this.nameQuiz = nameQuiz;
        this.statusQuiz = statusQuiz;
        this.indexQuiz = indexQuiz;
        this.allScore = allScore;
    }

    private String chatId;
    private boolean isMenu;
    private String nameQuiz;
    private String statusQuiz;
    private int indexQuiz;
    private long[] allScore;

    public String getChatId() {
        return chatId;
    }

    public void setChatId(String chatId) {
        this.chatId = chatId;
    }

    public boolean isMenu() {
        return isMenu;
    }

    public void setMenu(boolean isMenu) {
        this.isMenu = isMenu;
    }

    public String getNameQuiz() {
        return nameQuiz;
    }

    public void setNameQuiz(String nameQuiz) {
        this.nameQuiz = nameQuiz;
    }

    public String getStatusQuiz() {
        return statusQuiz;
    }

    public void setStatusQuiz(String statusQuiz) {
        this.statusQuiz = statusQuiz;
    }

    public int getIndexQuiz() {
        return indexQuiz;
    }

    public void setIndexQuiz(int indexQuiz) {
        this.indexQuiz = indexQuiz;
    }

    public long[] getAllScore() {
        return allScore;
    }

    public void setAllScore(long[] allScore) {
        this.allScore = allScore;
    }
}