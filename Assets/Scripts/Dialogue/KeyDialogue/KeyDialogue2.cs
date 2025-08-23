using System.Collections;
using System.Collections.Generic;
using UnityEngine;
using UnityEngine.UI;

public class KeyDialogue2 : MonoBehaviour
{
    [SerializeField]
    public Dialogue dialogue;
    public Text KeyText;

    private DialogueManager theDM;
    public static bool hasInteracted = false;

    // Start is called before the first frame update
    void Start()
    {
        theDM = FindObjectOfType<DialogueManager>();
    }

    private void OnTriggerEnter2D(Collider2D collision)
    {
        if (collision.gameObject.CompareTag("Player") && !hasInteracted && KeyDialogue1.dialogueIndex == 1 && Input.GetKeyDown(KeyCode.Z))
        {
            KeyDialogue1.dialogueIndex++;
            KeyText.text = "X " + KeyDialogue1.dialogueIndex.ToString();
            DialogueManager.instance.ShowDialogue(dialogue);
            hasInteracted = true;
        }
    }
}