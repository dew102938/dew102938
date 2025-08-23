using System.Collections;
using System.Collections.Generic;
using UnityEngine;

public class DoorDialogue : MonoBehaviour
{
    [SerializeField]
    public Dialogue dialogue;

    private DialogueManager theDM;


    // Start is called before the first frame update
    void Start()
    {
        theDM = FindObjectOfType<DialogueManager>();
    }


    private void OnTriggerEnter2D(Collider2D collision)
    {
        if (collision.gameObject.CompareTag("Player") && Input.GetKeyDown(KeyCode.Z) && KeyDialogue1.dialogueIndex <= 4)
        {
            DialogueManager.instance.ShowDialogue(dialogue);
        }
    }
}
