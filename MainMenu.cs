using System.Collections;
using System.Collections.Generic;
using UnityEngine;
using UnityEngine.SceneManagement;

public class MainMenu : MonoBehaviour
{
    
    
    // Start is called before the first frame update
    void Start()
    {
        
    }

    // Update is called once per frame
    void Update()
    {
        if (Input.GetKey("escape"))
        {
            Application.Quit();
        }
    }

    void OnGUI()
    {   
        

        
        
        if (GUI.Button(new Rect((Screen.width / 2) - 75, (Screen.height / 2) + 50, 150, 50), "START"))
        {
            SceneManager.LoadScene("Level01");
        }

        
        if (GUI.Button(new Rect((Screen.width / 2) - 75, (Screen.height / 2) + 110, 150, 50), "QUIT"))
        {
            Application.Quit();
        }   
    }
}