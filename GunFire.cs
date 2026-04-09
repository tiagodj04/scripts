using System.Collections;
using System.Collections.Generic;
using UnityEngine;

public class GunFire : MonoBehaviour
{

    public Rigidbody projectile;
    private float bulletSpeed = 10f;

    // Start is called before the first frame update
    void Start()
    {
        
    }

    // Update is called once per frame
    void Update()
    {

        if (Input.GetButtonDown("Fire1"))
        {
            Rigidbody MyBullet;
            MyBullet = Instantiate(projectile, transform.position, transform.rotation);
            MyBullet.velocity = transform.TransformDirection(Vector3.forward * bulletSpeed);
        }

    }
}
