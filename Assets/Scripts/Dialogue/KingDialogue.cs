using System.Collections;
using System.Collections.Generic;
using UnityEngine;

public class KingDialogue : MonoBehaviour
{
    [SerializeField]
    public Dialogue dialogue;
    public SpriteRenderer door2;
    //public SpriteRenderer door_block;
    public SpriteRenderer king;

    private DialogueManager theDM;


    // Start is called before the first frame update
    void Start()
    {
        theDM = FindObjectOfType<DialogueManager>();
    }


    private void OnTriggerEnter2D(Collider2D collision)
    {
        if (collision.gameObject.CompareTag("Player") && Input.GetKeyDown(KeyCode.Z))
        {
            DialogueManager.instance.ShowDialogue(dialogue);
            Destroy(door2);
            Destroy(king);
            //Destroy(door_block);
            oxygenBarSlider.slider.value = 1f;
        }
    }
}
