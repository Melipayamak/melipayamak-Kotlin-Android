package ir.mp.java.mpjava

import android.os.AsyncTask

import java.io.BufferedReader
import java.io.IOException
import java.io.InputStreamReader
import java.io.OutputStreamWriter
import java.net.HttpURLConnection
import java.net.ProtocolException
import java.net.URL
import java.util.Enumeration
import java.util.HashSet
import java.util.Hashtable

class RestClientAsync(private val UserName: String, private val Password: String) : AsyncTask<MPRestTaskParams, Int, String>() {

    private val SEND_EP = "https://rest.payamak-panel.com/api/SendSMS/"
    private val SMART_EP = "https://rest.payamak-panel.com/api/SmartSMS/"
    private val SHARED_EP = "https://rest.payamak-panel.com/api/ShareService/"
    private val VOICE_EP = "https://rest.payamak-panel.com/api/Voice/"


    protected override fun doInBackground(vararg params: MPRestTaskParams?): String? {
        var conn: HttpURLConnection? = null
        try {
            conn = params[0]!!.url.openConnection() as HttpURLConnection?
        } catch (e: IOException) {
            e.printStackTrace()
        }
        try {
            conn!!.setRequestMethod("POST")
        } catch (e: ProtocolException) {
            e.printStackTrace()
        }

        val result = StringBuilder()
        var line: String?

        try {
            conn!!.setDoOutput(true)
            conn.setChunkedStreamingMode(0)
            conn.setRequestProperty("Content-Type", "application/json; charset=utf-8")

            //consider encoding
            val writer = OutputStreamWriter(conn.getOutputStream())
            // writer.write(getPostParamString(params[0].values));
            val values = Hashtable<String?, Any?>(params[0]!!.values)
            values.put("username", UserName)
            values.put("password", Password)

            writer.write(JSONObject(values).toString())
            writer.flush()
            writer.close()

            //you can deserialize response as it is json
            val r = BufferedReader(InputStreamReader(conn.getInputStream()))
            while ((r.readLine().also { line = it }) != null) {
                result.append(line).append('\n')
            }
        } catch (e: IOException) {
            e.printStackTrace()
        } finally {
            conn!!.disconnect()
        }

        return result.toString()
    }


    // private static String getPostParamString(Hashtable<String, String> params) {
    //     if(params.size() == 0)
    //         return "";
    //     StringBuffer buf = new StringBuffer();
    //     Enumeration<String> keys = params.keys();
    //     while(keys.hasMoreElements()) {
    //         buf.append(buf.length() == 0 ? "" : "&");
    //         String key = keys.nextElement();
    //         buf.append(key).append("=").append(params.get(key));
    //     }
    //     return buf.toString();
    // }
    @Throws(IOException::class)
    fun Send(to: String?, from: String?, message: String?, isflash: Boolean) {
        val values = Hashtable<String?, Any?>()
        values.put("to", to)
        values.put("from", from)
        values.put("text", message)
        values.put("isFlash", isflash.toString())

        val url = URL(SEND_EP + "SendSMS")
        execute(arrayOf<MPRestTaskParams>(MPRestTaskParams(url, values)))
    }

    @Throws(IOException::class)
    fun SendByBaseNumber(text: String?, to: String?, bodyId: Long) {
        val values = Hashtable<String?, Any?>()
        values.put("to", to)
        values.put("text", text)
        values.put("bodyId", bodyId.toString())

        val url = URL(SEND_EP + "BaseServiceNumber")
        execute(arrayOf<MPRestTaskParams>(MPRestTaskParams(url, values)))
    }

    @Throws(IOException::class)
    fun GetDelivery(recid: Long) {
        val values = Hashtable<String?, Any?>()
        values.put("recID", recid.toString())

        val url = URL(SEND_EP + "GetDeliveries2")
        execute(arrayOf<MPRestTaskParams>(MPRestTaskParams(url, values)))
    }


    @Throws(IOException::class)
    fun GetMessages(location: Int, from: String?, index: String?, count: Int) {
        val values = Hashtable<String?, Any?>()
        values.put("Location", location.toString())
        values.put("From", from)
        values.put("Index", index)
        values.put("Count", count.toString())

        val url = URL(SEND_EP + "GetMessages")
        execute(arrayOf<MPRestTaskParams>(MPRestTaskParams(url, values)))
    }

    @Throws(IOException::class)
    fun GetCredit() {
        val values = Hashtable<String?, Any?>()

        val url = URL(SEND_EP + "GetCredit")
        execute(arrayOf<MPRestTaskParams>(MPRestTaskParams(url, values)))
    }

    @Throws(IOException::class)
    fun GetBasePrice() {
        val values = Hashtable<String?, Any?>()

        val url = URL(SEND_EP + "GetBasePrice")
        execute(arrayOf<MPRestTaskParams>(MPRestTaskParams(url, values)))
    }

    @Throws(IOException::class)
    fun GetUserNumbers() {
        val values = Hashtable<String?, Any?>()

        val url = URL(SEND_EP + "GetUserNumbers")
        execute(arrayOf<MPRestTaskParams>(MPRestTaskParams(url, values)))
    }


    // v2
    @Throws(IOException::class)
    fun SendOTP(to: String?, from: String?, code: String?) {
        val values = Hashtable<String?, Any?>()
        values.put("to", to)
        values.put("From", from)
        values.put("code", code)

        val url = URL(SEND_EP + "SendOTP")
        execute(arrayOf<MPRestTaskParams>(MPRestTaskParams(url, values)))
    }

    @Throws(IOException::class)
    fun SendMultipleSMS(from: String?, to: Array<String?>?, text: Array<String?>?) {
        val values = Hashtable<String?, Any?>()
        values.put("text", text)
        values.put("From", from)
        values.put("to", to)

        val url = URL(SEND_EP + "SendMultipleSMS")
        execute(arrayOf<MPRestTaskParams>(MPRestTaskParams(url, values)))
    }

    @Throws(IOException::class)
    fun SendSchedule(
        text: String?,
        to: String?,
        from: String?,
        scheduleDate: String?,
        period: Int
    ) {
        val values = Hashtable<String?, Any?>()
        values.put("text", text)
        values.put("to", to)
        values.put("from", from)
        values.put("scheduleDate", scheduleDate)
        values.put("period", period)

        val url = URL(SEND_EP + "SendSchedule")
        execute(arrayOf<MPRestTaskParams>(MPRestTaskParams(url, values)))
    }

    @Throws(IOException::class)
    fun GetSchedule(scheduleId: Int) {
        val values = Hashtable<String?, Any?>()
        values.put("scheduleId", scheduleId)

        val url = URL(SEND_EP + "GetSchedule")
        execute(arrayOf<MPRestTaskParams>(MPRestTaskParams(url, values)))
    }

    @Throws(IOException::class)
    fun GetDeliveries(recID: String?) {
        val values = Hashtable<String?, Any?>()
        values.put("recID", recID)

        val url = URL(SEND_EP + "GetDeliveries")
        execute(arrayOf<MPRestTaskParams>(MPRestTaskParams(url, values)))
    }

    @Throws(IOException::class)
    fun GetNewDeliveries(recIDs: Array<String?>?) {
        val values = Hashtable<String?, Any?>()
        values.put("recID", recIDs)

        val url = URL(SEND_EP + "GetNewDeliveries")
        execute(arrayOf<MPRestTaskParams>(MPRestTaskParams(url, values)))
    }

    @Throws(IOException::class)
    fun GetDeliveries2(recID: String?) {
        val values = Hashtable<String?, Any?>()
        values.put("recID", recID)

        val url = URL(SEND_EP + "GetDeliveries2")
        execute(arrayOf<MPRestTaskParams>(MPRestTaskParams(url, values)))
    }

    @Throws(IOException::class)
    fun GetInboxCount(isRead: Boolean) {
        val values = Hashtable<String?, Any?>()
        values.put("isRead", isRead)

        val url = URL(SEND_EP + "GetInboxCount")
        execute(arrayOf<MPRestTaskParams>(MPRestTaskParams(url, values)))
    }

    @Throws(IOException::class)
    fun GetCredit2() {
        val values = Hashtable<String?, Any?>()

        val url = URL(SEND_EP + "GetCredit2")
        execute(arrayOf<MPRestTaskParams>(MPRestTaskParams(url, values)))
    }

    @Throws(IOException::class)
    fun GetSmsPrice(irancellCount: Int, mciCount: Int, from: String?, text: String?) {
        val values = Hashtable<String?, Any?>()
        values.put("text", text)
        values.put("From", from)
        values.put("irancellCount", irancellCount)
        values.put("mciCount", mciCount)

        val url = URL(SEND_EP + "GetSmsPrice")
        execute(arrayOf<MPRestTaskParams>(MPRestTaskParams(url, values)))
    }

    @Throws(IOException::class)
    fun BaseServiceNumber(text: String?, to: String?, bodyId: Int) {
        val values = Hashtable<String?, Any?>()
        values.put("text", text)
        values.put("to", to)
        values.put("bodyId", bodyId)

        val url = URL(SEND_EP + "BaseServiceNumber")
        execute(arrayOf<MPRestTaskParams>(MPRestTaskParams(url, values)))
    }

    @Throws(IOException::class)
    fun BaseServiceNumberSchedule(text: String?, to: String?, bodyId: Int, scheduleDate: String?) {
        val values = Hashtable<String?, Any?>()
        values.put("text", text)
        values.put("to", to)
        values.put("bodyId", bodyId)
        values.put("scheduleDate", scheduleDate)

        val url = URL(SEND_EP + "BaseServiceNumberSchedule")
        execute(arrayOf<MPRestTaskParams>(MPRestTaskParams(url, values)))
    }

    @Throws(IOException::class)
    fun SendSmartSms(
        to: String?,
        text: String?,
        from: String?,
        fromSupportOne: String?,
        fromSupportTwo: String?
    ) {
        val values = Hashtable<String?, Any?>()
        values.put("to", to)
        values.put("text", text)
        values.put("from", from)
        values.put("fromSupportOne", fromSupportOne)
        values.put("fromSupportTwo", fromSupportTwo)

        val url = URL(SMART_EP + "Send")
        execute(arrayOf<MPRestTaskParams>(MPRestTaskParams(url, values)))
    }

    @Throws(IOException::class)
    fun SendMultipleSmartSms(
        to: Array<String?>?,
        text: Array<String?>?,
        from: String?,
        fromSupportOne: String?,
        fromSupportTwo: String?
    ) {
        val values = Hashtable<String?, Any?>()
        values.put("to", to)
        values.put("text", text)
        values.put("from", from)
        values.put("fromSupportOne", fromSupportOne)
        values.put("fromSupportTwo", fromSupportTwo)

        val url = URL(SMART_EP + "SendMultiple")
        execute(arrayOf<MPRestTaskParams>(MPRestTaskParams(url, values)))
    }

    @Throws(IOException::class)
    fun GetDeliveries2SmartSms(Id: Int) {
        val values = Hashtable<String?, Any?>()
        values.put("Id", Id)

        val url = URL(SMART_EP + "GetDeliveries2")
        execute(arrayOf<MPRestTaskParams>(MPRestTaskParams(url, values)))
    }

    @Throws(IOException::class)
    fun GetDeliveriesSmartSms(ids: IntArray?) {
        val values = Hashtable<String?, Any?>()
        values.put("Ids", ids)

        val url = URL(SMART_EP + "GetDeliveries")
        execute(arrayOf<MPRestTaskParams>(MPRestTaskParams(url, values)))
    }

    @Throws(IOException::class)
    fun AddBody(title: String?, body: String?) {
        val values = Hashtable<String?, Any?>()
        values.put("title", title)
        values.put("body", body)

        val url = URL(SHARED_EP + "AddBody")
        execute(arrayOf<MPRestTaskParams>(MPRestTaskParams(url, values)))
    }

    @Throws(IOException::class)
    fun EditBody(title: String?, body: String?, bodyId: Int) {
        val values = Hashtable<String?, Any?>()
        values.put("title", title)
        values.put("body", body)
        values.put("bodyId", bodyId)

        val url = URL(SHARED_EP + "EditBody")
        execute(arrayOf<MPRestTaskParams>(MPRestTaskParams(url, values)))
    }

    @Throws(IOException::class)
    fun DeleteBody(bodyId: Int) {
        val values = Hashtable<String?, Any?>()
        values.put("bodyId", bodyId)

        val url = URL(SHARED_EP + "DeleteBody")
        execute(arrayOf<MPRestTaskParams>(MPRestTaskParams(url, values)))
    }

    @Throws(IOException::class)
    fun GetBodies(keyword: String?, status: Int) {
        val values = Hashtable<String?, Any?>()
        values.put("keyword", keyword)
        values.put("status", status)

        val url = URL(SHARED_EP + "GetBodies")
        execute(arrayOf<MPRestTaskParams>(MPRestTaskParams(url, values)))
    }

    @Throws(IOException::class)
    fun SendSpeechText(text: String?, to: String?) {
        val values = Hashtable<String?, Any?>()
        values.put("text", text)
        values.put("to", to)

        val url = URL(VOICE_EP + "SendSpeechText")
        execute(arrayOf<MPRestTaskParams>(MPRestTaskParams(url, values)))
    }

    @Throws(IOException::class)
    fun SendVoiceOtp(to: String?, code: String?) {
        val values = Hashtable<String?, Any?>()
        values.put("to", to)
        values.put("code", code)

        val url = URL(VOICE_EP + "SendVoiceOtp")
        execute(arrayOf<MPRestTaskParams>(MPRestTaskParams(url, values)))
    }

    @Throws(IOException::class)
    fun SendSMSWithSpeechText(smsBody: String?, speechBody: String?, from: String?, to: String?) {
        val values = Hashtable<String?, Any?>()
        values.put("smsBody", smsBody)
        values.put("speechBody", speechBody)
        values.put("from", from)
        values.put("to", to)

        val url = URL(VOICE_EP + "SendSMSWithSpeechText")
        execute(arrayOf<MPRestTaskParams>(MPRestTaskParams(url, values)))
    }

    @Throws(IOException::class)
    fun SendSMSWithSpeechTextBySchduleDate(
        smsBody: String?,
        speechBody: String?,
        from: String?,
        to: String?,
        scheduleDate: String?
    ) {
        val values = Hashtable<String?, Any?>()
        values.put("smsBody", smsBody)
        values.put("speechBody", speechBody)
        values.put("from", from)
        values.put("to", to)
        values.put("scheduleDate", scheduleDate)

        val url = URL(VOICE_EP + "SendSMSWithSpeechTextBySchduleDate")
        execute(arrayOf<MPRestTaskParams>(MPRestTaskParams(url, values)))
    }

    @Throws(IOException::class)
    fun GetSendSpeechTextStatus(recId: String?) {
        val values = Hashtable<String?, Any?>()
        values.put("recId", recId)

        val url = URL(VOICE_EP + "GetSendSpeechTextStatus")
        execute(arrayOf<MPRestTaskParams>(MPRestTaskParams(url, values)))
    }

    @Throws(IOException::class)
    fun GetSendSpeechTextStatuses(recIds: Array<String?>?) {
        val values = Hashtable<String?, Any?>()
        values.put("recIds", recIds)

        val url = URL(VOICE_EP + "GetSendSpeechTextStatuses")
        execute(arrayOf<MPRestTaskParams>(MPRestTaskParams(url, values)))
    }

    @Throws(IOException::class)
    fun GetSendSMSWithSpeechTextStatus(recId: String?) {
        val values = Hashtable<String?, Any?>()
        values.put("recId", recId)

        val url = URL(VOICE_EP + "GetSendSMSWithSpeechTextStatus")
        execute(arrayOf<MPRestTaskParams>(MPRestTaskParams(url, values)))
    }

    @Throws(IOException::class)
    fun SendBulkSpeechText(
        title: String?,
        body: String?,
        receivers: String?,
        DateToSend: String?,
        RepeatCount: Int
    ) {
        val values = Hashtable<String?, Any?>()
        values.put("title", title)
        values.put("body", body)
        values.put("receivers", receivers)
        values.put("DateToSend", DateToSend)
        values.put("RepeatCount", RepeatCount)

        val url = URL(VOICE_EP + "SendBulkSpeechText")
        execute(arrayOf<MPRestTaskParams>(MPRestTaskParams(url, values)))
    }

    @Throws(IOException::class)
    fun SendBulkVoiceSMS(
        title: String?,
        voiceFileId: Int,
        receivers: String?,
        DateToSend: String?,
        repeatCount: Int
    ) {
        val values = Hashtable<String?, Any?>()
        values.put("title", title)
        values.put("voiceFileId", voiceFileId)
        values.put("receivers", receivers)
        values.put("DateToSend", DateToSend)
        values.put("repeatCount", repeatCount)

        val url = URL(VOICE_EP + "SendBulkVoiceSMS")
        execute(arrayOf<MPRestTaskParams>(MPRestTaskParams(url, values)))
    }

    @Throws(IOException::class)
    fun UploadVoiceFile(title: String?, base64StringFile: String?) {
        val values = Hashtable<String?, Any?>()
        values.put("title", title)
        values.put("base64StringFile", base64StringFile)

        val url = URL(VOICE_EP + "UploadVoiceFile")
        execute(arrayOf<MPRestTaskParams>(MPRestTaskParams(url, values)))
    }

    @Throws(IOException::class)
    fun UploadVoiceFileByte(title: String?, file: String?) {
        val values = Hashtable<String?, Any?>()
        values.put("title", title)
        values.put("file", file)

        val url = URL(VOICE_EP + "UploadVoiceFileByte")
        execute(arrayOf<MPRestTaskParams>(MPRestTaskParams(url, values)))
    }


}


class MPRestTaskParams(var url: URL, var values: Hashtable<String, String>)