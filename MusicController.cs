using System.Collections;
using System.Collections.Generic;
using UnityEngine;
using UnityEngine.Audio;

public class MusicController : MonoBehaviour
{
    public static AudioClip hitSound;
    static AudioSource audioSrc;

    void Start()
    {
        hitSound = Resources.Load<AudioClip>("hit");
        audioSrc = GetComponent<AudioSource>();
    }

    public static void PlaySound(string clip)
    {
        switch (clip)
        {
            case ("hit"):
                audioSrc.PlayOneShot(hitSound);
                break;
        }
    }
}
