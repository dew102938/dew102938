using System.Collections;
using System.Collections.Generic;
using UnityEngine;

[System.Serializable]
public class NPCMove
{
    [Tooltip("NPCMove를 체크하면 NPC가 움직임")]
    public bool NPCmove;
    public string[] direction;
    [Range(1, 5)] [Tooltip("1 = 천천히, 2 = 조금 천천히. 3 = 보통, 4 = 빠르게, 5 = 연속적으로")]
    public int frequency;
}

public class NPCManager : MovingObject
{
    [SerializeField]
    public NPCMove npc;

    // Start is called before the first frame update
    void Start()
    {
        StartCoroutine(MoveCoroutine());
    }

    public void SetMove()
    {

    }

    public void SetNotMove()
    {

    }

    IEnumerator MoveCoroutine()
    {
        if(npc.direction.Length != 0)
        {
            for(int i = 0; i < npc.direction.Length; i++)
            {
           
                yield return new WaitUntil(() => npcCanMove);
                base.Move(npc.direction[i], npc.frequency);

                if (i == npc.direction.Length - 1)   
                    i = -1;
                
            }
        }
    }
}
