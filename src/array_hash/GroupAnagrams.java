package array_hash;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/*LC 49
* 给你一个字符串数组，请你将 字母异位词 组合在一起。可以按任意顺序返回结果列表。
示例 1:

输入: strs = ["eat", "tea", "tan", "ate", "nat", "bat"]

输出: [["bat"],["nat","tan"],["ate","eat","tea"]]

解释：

在 strs 中没有字符串可以通过重新排列来形成 "bat"。
字符串 "nat" 和 "tan" 是字母异位词，因为它们可以重新排列以形成彼此。
字符串 "ate" ，"eat" 和 "tea" 是字母异位词，因为它们可以重新排列以形成彼此。
示例 2:

输入: strs = [""]

输出: [[""]]

示例 3:

输入: strs = ["a"]

输出: [["a"]]*/
public class GroupAnagrams {
    public List<List<String>> groupAnagrams(String[] strs){
        HashMap<String,List<String>> map = new HashMap<>();
        for(String s : strs){
            char[] tmp = s.toCharArray();
            Arrays.sort(tmp);
            //bug1:这里转字符串之后用方法拼成带顺序的字符
//            String key = tmp.toString();
            //bug2:不能直接转字符，这样得到的是地址值
            String key = new String(tmp);

            if(!map.containsKey(key)) {
                map.put(key,new ArrayList<>());
//                map.get(key).add(s);
                //bug3:添加不能放进if循环里面
            }
            map.get(key).add(s);
        }
        return new ArrayList<>(map.values());
    }

    public static void main(String[] args){
        GroupAnagrams ga = new GroupAnagrams();
        String[] strs = {"ate","eat","cat","tac"};
        System.out.println(ga.groupAnagrams(strs));
    }
}
