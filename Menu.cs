using System.Collections;
using System.Collections.Generic;
using UnityEngine;
using UnityEngine.SceneManagement;

public class Menu : MonoBehaviour
{

    public Texture2D LogoShooter;

    // Start is called before the first frame update
    void Start()
    {
        
    }

    // Update is called once per frame
    void Update()
    {
        
    }

    void OnGUI()
    {

        GUI.Label(new Rect(((Screen.width / 2)-250), 50, 480, 200), LogoShooter);

        if (GUI.Button(new Rect(((Screen.width / 2) - 100), 300, 150, 40), "START GAME"))
        {
            //Debug.Log("Pressionou no botao: START");
            SceneManager.LoadScene(1);
        }

        if (GUI.Button(new Rect(((Screen.width / 2) - 100), 350, 150, 40), "QUIT GAME"))
        {
            Application.Quit();
        }

    }

}
