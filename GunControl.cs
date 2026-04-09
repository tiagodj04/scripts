using System.Collections;
using System.Collections.Generic;
using UnityEngine;

public class GunControl : MonoBehaviour
{
    public Rigidbody projectile;
    private float bulletSpeed = 10f;

    // Update is called once per frame
    void Update()
    {
        if (Input.GetButtonDown("Fire1"))
        {
            Rigidbody MyBullet;
            MyBullet = Instantiate(projectile, transform.position, transform.rotation);
            MyBullet.velocity = transform.TransformDirection(Vector3.up * bulletSpeed);
        }
    }
}
