class Solution(object):
    def lengthOfLastWord(self, s):
        s = s.rstrip()[::-1]
        b=0
        
        for i in s:
            
            if i==" ":
                break
            b+=1 
        return b

        