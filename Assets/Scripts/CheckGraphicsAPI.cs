using System.Collections;
using System.Collections.Generic;
using UnityEngine;
using UnityEngine.UI;

public class CheckGraphicsAPI : MonoBehaviour
{
    [SerializeField] Text mText;


    

    // Update is called once per frame
    void Update()
    {
        if (mText != null)
        {
            mText.text = "Device Name : " + SystemInfo.deviceName + "\n" +  "Device Model : " + SystemInfo.deviceModel + "\n" +"Graphics Device Name: " + SystemInfo.graphicsDeviceName + "\n" +"Graphics API:" + SystemInfo.graphicsDeviceType.ToString() + "\n" + "Version:" + SystemInfo.graphicsDeviceVersion.ToString();
        }
    }
}
