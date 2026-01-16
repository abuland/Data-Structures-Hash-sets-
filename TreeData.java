package CrossRef;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
import com.sun.corba.se.impl.orbutil.graph.NodeData;
import javax.swing.tree.TreeNode;

/**
 *
 * @author Leicester Ow Buland
 */



public class TreeData {
    
    NodeData data;
    TreeNode left, right;
    
    TreeData(NodeData d)
    {
        data=d;
        left=right=null;
        
    }
    
    
    
    
    
}//end of TreeData class
