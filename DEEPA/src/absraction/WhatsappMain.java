package absraction;
interface Interact
{
	void type();
}

class Chat implements Interact
{
	public void type()
	{
		System.out.println("Chatting");
	}
}

class AudioCall implements Interact
{
	public void type()
	{
		System.out.println("Audio call");
	}
}

class VideoCall implements Interact
{
	public void type()
	{
		System.out.println("Video call");
	}
}

class Whatsapp
{
	static void interact(Interact i)
	{
		i.type();
	}
}
public class WhatsappMain {

	public static void main(String[] args) {
		

		Chat c = new Chat();
		AudioCall a = new AudioCall();
		VideoCall v = new VideoCall();
		Whatsapp.interact(c);
		Whatsapp.interact(a);
		Whatsapp.interact(v);
	}

}
