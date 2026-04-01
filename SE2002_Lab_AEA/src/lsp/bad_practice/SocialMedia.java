interface Chatable {
    void chat();
}

interface StoryCapable {
    void postStory();
}

class Instagram implements Chatable, StoryCapable {
    public void chat() { System.out.println("Instagram chatting..."); }
    public void postStory() { System.out.println("Instagram story posted!"); }
}

class WhatsApp implements Chatable {
    public void chat() { System.out.println("WhatsApp chatting..."); }
}