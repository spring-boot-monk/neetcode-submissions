class Solution:
    def isAnagram(self, s: str, t: str) -> bool:
        if len(s) != len(t):
            return False
        
        bitArr = [0]*26

        for ch in s:
            bitArr[ord(ch)-ord("a")] += 1
        
        for ch in t:
            bitArr[ord(ch)-ord("a")] -= 1

        return all(count == 0 for count in bitArr)