package SocialMedia;
import  java.util.*;;

public class SocialMedia {
    private ArrayList<String> posts;

    public SocialMedia(String filename){
        posts = FileOperator.getStringData(filename);
    }

    public int postsWithLength(int minLength){
        int count = 0;

        // for (int i = 0; i<posts.size(); i++){
        //     String post = posts.get(i);
        //     if (post.length() >= minLength) {
        //         count++;
        //     }
        // }

        for (String post : posts){
            if (post.length() >= minLength) {
                count++;
            }
        }
        return count;
    }

    public ArrayList<String> postsWithHashtag(String hashtag){
        ArrayList<String> matching = new ArrayList<>();

        for (String post : posts) {
            // if (post.contains(hashtag)){
            if (post.indexOf(hashtag)!=-1){ // this is faster than .contains(). NOTE: indexOf() can take substring input, and a second parameter on override for starting index.
                matching.add(post);
            }
        }
        return matching;
    }

    public static void main(String[] args) {
        SocialMedia sample1 = new SocialMedia("sample1.txt");
        SocialMedia sample2 = new SocialMedia("sample2.txt");

        System.out.println("=== TESTING SAMPLE1.TXT ===");
        // Test postsWithLength 50  then 70 
        System.out.println(sample1.postsWithLength(50));
        System.out.println(sample1.postsWithLength(70));
        System.out.println(sample1.postsWithLength(25));
        // System.out.println(sample1.postsWithLength(15));
        // Test postsWithHashtag Java
        System.out.println(sample1.postsWithHashtag("#Java"));


        System.out.println("=== TESTING SAMPLE2.TXT ===");
        // Test postsWithLength 80 
        System.out.println(sample2.postsWithLength(80));
        // Test postsWithHashtag Marvel
        System.out.println(sample2.postsWithHashtag("#Marvel"));
        // Test postsWithHashtag EndgameHype
        System.out.println(sample2.postsWithHashtag("#EndgameHype"));
    }
}
