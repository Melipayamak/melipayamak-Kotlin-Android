package ir.mp.java.mpjava

import java.io.BufferedReader
import java.io.IOException
import java.io.InputStreamReader
import java.io.OutputStreamWriter
import java.net.HttpURLConnection
import java.net.URL
import java.util.Enumeration
import java.util.Hashtable

class RestClient(private val UserName: String, private val Password: String) {

    private const val SEND_EP = "https://rest.payamak-panel.com/api/SendSMS/"
    private const val SMART_EP = "https://rest.payamak-panel.com/api/SmartSMS/"
    private const val SHARED_EP = "https://rest.payamak-panel.com/api/ShareService/"
    private const val VOICE_EP = "https://rest.payamak-panel.com/api/Voice/"


    @Throws(IOException::class)
    private fun makeRequest(url: URL, values: Hashtable<String?, Any?>): String? {
        values.put("username", UserName)
        values.put("password", Password)

        val conn = url.openConnection() as HttpURLConnection
        conn.setRequestMethod("POST")

        val result = StringBuilder()
        var line: String?

        try {
            conn.setDoOutput(true)
            conn.setChunkedStreamingMode(0)
            conn.setRequestProperty("Content-Type", "application/json; charset=utf-8")
            //consider encoding
            val writer = OutputStreamWriter(conn.getOutputStream())
            // writer.write(getPostParamString(values));
            writer.write(JSONObject(values).toString())
            writer.flush()
            writer.close()

            //you can deserialize response as it is json
            val r = BufferedReader(InputStreamReader(conn.getInputStream()))
            while ((r.readLine().also { line = it }) != null) {
                result.append(line).append('\n')
            }
        } finally {
            conn.disconnect()
        }

        return result.toString()
    }


    // private static String getPostParamString(Hashtable<String, Object> params) {
    //     if(params.size() == 0)
    //         return "";
    //     StringBuffer buf = new StringBuffer();
    //     Enumeration<String> keys = params.keys();
    //     while(keys.hasMoreElements()) {
    //         buf.append(buf.length() == 0 ? "" : "&");
    //         String key = keys.nextElement();
    //         buf.append(key).append("=").append(String.valueOf(params.get(key)));
    //     }
    //     return buf.toString();
    // }
    @Throws(IOException::class)
    fun Send(to: String?, from: String?, message: String?, isflash: Boolean): String? {
        val values = Hashtable<String?, Any?>()
        values.put("to", to)
        values.put("from", from)
        values.put("text", message)
        values.put("isFlash", isflash)

        val url = URL(SEND_EP + "SendSMS")
        return makeRequest(url, values)
    }

    @Throws(IOException::class)
    fun SendByBaseNumber(text: String?, to: String?, bodyId: Long): String? {
        val values = Hashtable<String?, Any?>()
        values.put("to", to)
        values.put("text", text)
        values.put("bodyId", bodyId)

        val url = URL(SEND_EP + "BaseServiceNumber")
        return makeRequest(url, values)
    }

    @Throws(IOException::class)
    fun GetDelivery(recid: Long): String? {
        val values = Hashtable<String?, Any?>()
        values.put("recID", recid)

        val url = URL(SEND_EP + "GetDeliveries2")
        return makeRequest(url, values)
    }


    @Throws(IOException::class)
    fun GetMessages(location: Int, from: String?, index: String?, count: Int): String? {
        val values = Hashtable<String?, Any?>()
        values.put("Location", location)
        values.put("From", from)
        values.put("Index", index)
        values.put("Count", count)

        val url = URL(SEND_EP + "GetMessages")
        return makeRequest(url, values)
    }

    @Throws(IOException::class)
    fun GetCredit(): String? {
        val values = Hashtable<String?, Any?>()

        val url = URL(SEND_EP + "GetCredit")
        return makeRequest(url, values)
    }

    @Throws(IOException::class)
    fun GetBasePrice(): String? {
        val values = Hashtable<String?, Any?>()

        val url = URL(SEND_EP + "GetBasePrice")
        return makeRequest(url, values)
    }

    @Throws(IOException::class)
    fun GetUserNumbers(): String? {
        val values = Hashtable<String?, Any?>()

        val url = URL(SEND_EP + "GetUserNumbers")
        return makeRequest(url, values)
    }

    // v2
    @Throws(IOException::class)
    fun SendOTP(to: String?, from: String?, code: String?): String? {
        val values = Hashtable<String?, Any?>()
        values.put("to", to)
        values.put("From", from)
        values.put("code", code)

        val url = URL(SEND_EP + "SendOTP")
        return makeRequest(url, values)
    }

    @Throws(IOException::class)
    fun SendMultipleSMS(from: String?, to: Array<String?>?, text: Array<String?>?): String? {
        val values = Hashtable<String?, Any?>()
        values.put("text", text)
        values.put("From", from)
        values.put("to", to)

        val url = URL(SEND_EP + "SendMultipleSMS")
        return makeRequest(url, values)
    }

    @Throws(IOException::class)
    fun SendSchedule(
        text: String?,
        to: String?,
        from: String?,
        scheduleDate: String?,
        period: Int
    ): String? {
        val values = Hashtable<String?, Any?>()
        values.put("text", text)
        values.put("to", to)
        values.put("from", from)
        values.put("scheduleDate", scheduleDate)
        values.put("period", period)

        val url = URL(SEND_EP + "SendSchedule")
        return makeRequest(url, values)
    }

    @Throws(IOException::class)
    fun GetSchedule(scheduleId: Int): String? {
        val values = Hashtable<String?, Any?>()
        values.put("scheduleId", scheduleId)

        val url = URL(SEND_EP + "GetSchedule")
        return makeRequest(url, values)
    }

    @Throws(IOException::class)
    fun GetDeliveries(recID: String?): String? {
        val values = Hashtable<String?, Any?>()
        values.put("recID", recID)

        val url = URL(SEND_EP + "GetDeliveries")
        return makeRequest(url, values)
    }

    @Throws(IOException::class)
    fun GetNewDeliveries(recIDs: Array<String?>?): String? {
        val values = Hashtable<String?, Any?>()
        values.put("recID", recIDs)

        val url = URL(SEND_EP + "GetNewDeliveries")
        return makeRequest(url, values)
    }

    @Throws(IOException::class)
    fun GetDeliveries2(recID: String?): String? {
        val values = Hashtable<String?, Any?>()
        values.put("recID", recID)

        val url = URL(SEND_EP + "GetDeliveries2")
        return makeRequest(url, values)
    }

    @Throws(IOException::class)
    fun GetInboxCount(isRead: Boolean): String? {
        val values = Hashtable<String?, Any?>()
        values.put("isRead", isRead)

        val url = URL(SEND_EP + "GetInboxCount")
        return makeRequest(url, values)
    }

    @Throws(IOException::class)
    fun GetCredit2(): String? {
        val values = Hashtable<String?, Any?>()

        val url = URL(SEND_EP + "GetCredit2")
        return makeRequest(url, values)
    }

    @Throws(IOException::class)
    fun GetSmsPrice(irancellCount: Int, mciCount: Int, from: String?, text: String?): String? {
        val values = Hashtable<String?, Any?>()
        values.put("text", text)
        values.put("From", from)
        values.put("irancellCount", irancellCount)
        values.put("mciCount", mciCount)

        val url = URL(SEND_EP + "GetSmsPrice")
        return makeRequest(url, values)
    }

    @Throws(IOException::class)
    fun BaseServiceNumber(text: String?, to: String?, bodyId: Int): String? {
        val values = Hashtable<String?, Any?>()
        values.put("text", text)
        values.put("to", to)
        values.put("bodyId", bodyId)

        val url = URL(SEND_EP + "BaseServiceNumber")
        return makeRequest(url, values)
    }

    @Throws(IOException::class)
    fun BaseServiceNumberSchedule(
        text: String?,
        to: String?,
        bodyId: Int,
        scheduleDate: String?
    ): String? {
        val values = Hashtable<String?, Any?>()
        values.put("text", text)
        values.put("to", to)
        values.put("bodyId", bodyId)
        values.put("scheduleDate", scheduleDate)

        val url = URL(SEND_EP + "BaseServiceNumberSchedule")
        return makeRequest(url, values)
    }

    @Throws(IOException::class)
    fun SendSmartSms(
        to: String?,
        text: String?,
        from: String?,
        fromSupportOne: String?,
        fromSupportTwo: String?
    ): String? {
        val values = Hashtable<String?, Any?>()
        values.put("to", to)
        values.put("text", text)
        values.put("from", from)
        values.put("fromSupportOne", fromSupportOne)
        values.put("fromSupportTwo", fromSupportTwo)

        val url = URL(SMART_EP + "Send")
        return makeRequest(url, values)
    }

    @Throws(IOException::class)
    fun SendMultipleSmartSms(
        to: Array<String?>?,
        text: Array<String?>?,
        from: String?,
        fromSupportOne: String?,
        fromSupportTwo: String?
    ): String? {
        val values = Hashtable<String?, Any?>()
        values.put("to", to)
        values.put("text", text)
        values.put("from", from)
        values.put("fromSupportOne", fromSupportOne)
        values.put("fromSupportTwo", fromSupportTwo)

        val url = URL(SMART_EP + "SendMultiple")
        return makeRequest(url, values)
    }

    @Throws(IOException::class)
    fun GetDeliveries2SmartSms(Id: Int): String? {
        val values = Hashtable<String?, Any?>()
        values.put("Id", Id)

        val url = URL(SMART_EP + "GetDeliveries2")
        return makeRequest(url, values)
    }

    @Throws(IOException::class)
    fun GetDeliveriesSmartSms(ids: IntArray?): String? {
        val values = Hashtable<String?, Any?>()
        values.put("Ids", ids)

        val url = URL(SMART_EP + "GetDeliveries")
        return makeRequest(url, values)
    }

    @Throws(IOException::class)
    fun AddBody(title: String?, body: String?): String? {
        val values = Hashtable<String?, Any?>()
        values.put("title", title)
        values.put("body", body)

        val url = URL(SHARED_EP + "AddBody")
        return makeRequest(url, values)
    }

    @Throws(IOException::class)
    fun EditBody(title: String?, body: String?, bodyId: Int): String? {
        val values = Hashtable<String?, Any?>()
        values.put("title", title)
        values.put("body", body)
        values.put("bodyId", bodyId)

        val url = URL(SHARED_EP + "EditBody")
        return makeRequest(url, values)
    }

    @Throws(IOException::class)
    fun DeleteBody(bodyId: Int): String? {
        val values = Hashtable<String?, Any?>()
        values.put("bodyId", bodyId)

        val url = URL(SHARED_EP + "DeleteBody")
        return makeRequest(url, values)
    }

    @Throws(IOException::class)
    fun GetBodies(keyword: String?, status: Int): String? {
        val values = Hashtable<String?, Any?>()
        values.put("keyword", keyword)
        values.put("status", status)

        val url = URL(SHARED_EP + "GetBodies")
        return makeRequest(url, values)
    }

    @Throws(IOException::class)
    fun SendSpeechText(text: String?, to: String?): String? {
        val values = Hashtable<String?, Any?>()
        values.put("text", text)
        values.put("to", to)

        val url = URL(VOICE_EP + "SendSpeechText")
        return makeRequest(url, values)
    }

    @Throws(IOException::class)
    fun SendVoiceOtp(to: String?, code: String?): String? {
        val values = Hashtable<String?, Any?>()
        values.put("to", to)
        values.put("code", code)

        val url = URL(VOICE_EP + "SendVoiceOtp")
        return makeRequest(url, values)
    }

    @Throws(IOException::class)
    fun SendSMSWithSpeechText(
        smsBody: String?,
        speechBody: String?,
        from: String?,
        to: String?
    ): String? {
        val values = Hashtable<String?, Any?>()
        values.put("smsBody", smsBody)
        values.put("speechBody", speechBody)
        values.put("from", from)
        values.put("to", to)

        val url = URL(VOICE_EP + "SendSMSWithSpeechText")
        return makeRequest(url, values)
    }

    @Throws(IOException::class)
    fun SendSMSWithSpeechTextBySchduleDate(
        smsBody: String?,
        speechBody: String?,
        from: String?,
        to: String?,
        scheduleDate: String?
    ): String? {
        val values = Hashtable<String?, Any?>()
        values.put("smsBody", smsBody)
        values.put("speechBody", speechBody)
        values.put("from", from)
        values.put("to", to)
        values.put("scheduleDate", scheduleDate)

        val url = URL(VOICE_EP + "SendSMSWithSpeechTextBySchduleDate")
        return makeRequest(url, values)
    }

    @Throws(IOException::class)
    fun GetSendSpeechTextStatus(recId: String?): String? {
        val values = Hashtable<String?, Any?>()
        values.put("recId", recId)

        val url = URL(VOICE_EP + "GetSendSpeechTextStatus")
        return makeRequest(url, values)
    }

    @Throws(IOException::class)
    fun GetSendSpeechTextStatuses(recIds: Array<String?>?): String? {
        val values = Hashtable<String?, Any?>()
        values.put("recIds", recIds)

        val url = URL(VOICE_EP + "GetSendSpeechTextStatuses")
        return makeRequest(url, values)
    }

    @Throws(IOException::class)
    fun GetSendSMSWithSpeechTextStatus(recId: String?): String? {
        val values = Hashtable<String?, Any?>()
        values.put("recId", recId)

        val url = URL(VOICE_EP + "GetSendSMSWithSpeechTextStatus")
        return makeRequest(url, values)
    }

    @Throws(IOException::class)
    fun SendBulkSpeechText(
        title: String?,
        body: String?,
        receivers: String?,
        DateToSend: String?,
        RepeatCount: Int
    ): String? {
        val values = Hashtable<String?, Any?>()
        values.put("title", title)
        values.put("body", body)
        values.put("receivers", receivers)
        values.put("DateToSend", DateToSend)
        values.put("RepeatCount", RepeatCount)

        val url = URL(VOICE_EP + "SendBulkSpeechText")
        return makeRequest(url, values)
    }

    @Throws(IOException::class)
    fun SendBulkVoiceSMS(
        title: String?,
        voiceFileId: Int,
        receivers: String?,
        DateToSend: String?,
        repeatCount: Int
    ): String? {
        val values = Hashtable<String?, Any?>()
        values.put("title", title)
        values.put("voiceFileId", voiceFileId)
        values.put("receivers", receivers)
        values.put("DateToSend", DateToSend)
        values.put("repeatCount", repeatCount)

        val url = URL(VOICE_EP + "SendBulkVoiceSMS")
        return makeRequest(url, values)
    }

    @Throws(IOException::class)
    fun UploadVoiceFile(title: String?, base64StringFile: String?): String? {
        val values = Hashtable<String?, Any?>()
        values.put("title", title)
        values.put("base64StringFile", base64StringFile)

        val url = URL(VOICE_EP + "UploadVoiceFile")
        return makeRequest(url, values)
    }

    @Throws(IOException::class)
    fun UploadVoiceFileByte(title: String?, file: String?): String? {
        val values = Hashtable<String?, Any?>()
        values.put("title", title)
        values.put("file", file)

        val url = URL(VOICE_EP + "UploadVoiceFileByte")
        return makeRequest(url, values)
    }

}

