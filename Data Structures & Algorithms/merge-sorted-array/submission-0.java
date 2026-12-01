class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int i=nums1.length-1, j=i-n;

        for( ;j>=0; j--)
        {
            nums1[i--] = nums1[j];
        }

         i=0;
        j = nums2.length;
        int k=0;
        for( ; i<nums2.length || j<nums1.length; )
        {
            if(i<nums2.length && j<nums1.length)
            {
                if(nums2[i]<nums1[j])
                {
                    nums1[k++] = nums2[i++];
                }
                else
                {
                    nums1[k++] = nums1[j++];
                }
            }
            else if(i<nums2.length)
            {
                nums1[k++] = nums2[i++];
            }
            else
            {
                nums1[k++] = nums1[j++];
            }
        }
        System.out.println(Arrays.toString(nums1));
    }
}