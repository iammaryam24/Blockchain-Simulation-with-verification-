// BlockchainVerify.java
import java.security.*; import java.util.*;
class BlockV {
    String prevHash, data, hash; long ts;
    BlockV(String data, String prevHash) throws Exception { this.data=data;this.prevHash=prevHash; this.ts=System.currentTimeMillis(); this.hash=calc(); }
    String calc() throws Exception { MessageDigest md=MessageDigest.getInstance("SHA-256"); byte[] b=md.digest((prevHash+ts+data).getBytes("UTF-8")); StringBuilder sb=new StringBuilder(); for(byte x:b){ sb.append(String.format("%02x", x)); } return sb.toString(); }
}
public class BlockchainVerify {
    public static boolean verify(List<BlockV> chain) throws Exception {
        for(int i=1;i<chain.size();i++){
            if(!chain.get(i).prevHash.equals(chain.get(i-1).hash)) return false;
            if(!chain.get(i).hash.equals(chain.get(i).calc())) return false;
        }
        return true;
    }
    public static void main(String[] args) throws Exception {
        List<BlockV> chain = new ArrayList<>(); chain.add(new BlockV("Genesis","0"));
        chain.add(new BlockV("A->B 10", chain.get(0).hash)); chain.add(new BlockV("B->C 5", chain.get(1).hash));
        System.out.println("Verified: " + verify(chain));
    }
}
