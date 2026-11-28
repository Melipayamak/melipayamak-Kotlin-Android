package ir.mp.java.mpjava

import android.os.AsyncTask
import android.os.StrictMode
import android.text.TextUtils
import android.util.Log
import android.util.LongSparseArray

import org.kobjects.base64.Base64
import org.ksoap2.SoapEnvelope
import org.ksoap2.SoapFault
import org.ksoap2.serialization.SoapObject
import org.ksoap2.serialization.SoapSerializationEnvelope
import org.ksoap2.transport.HttpResponseException
import org.ksoap2.transport.HttpTransportSE
import org.xmlpull.v1.XmlPullParserException

import java.io.IOException
import java.io.StringReader
import java.sql.Date
import java.util.Collections


class SoapClient//constructor
(private val Username: String, private val Password: String) {


    protected fun getXMLResult(
        url: String?,
        soapAction: String?,
        request: SoapObject
    ): SoapObject? {
        request.addProperty("username", Username)
        request.addProperty("password", Password)

        try {
            return getServiceResult(url, soapAction, request)
        } catch (e: SoapFault) {
            e.printStackTrace()
            return null
        } catch (e: HttpResponseException) {
            e.printStackTrace()
            return null
        } catch (e: XmlPullParserException) {
            e.printStackTrace()
            return null
        } catch (e: IOException) {
            e.printStackTrace()
            return null
        }
    }

    //send webservice
    fun SendSimpleSMS2(to: String?, from: String?, text: String?, isFlash: Boolean): Any? {
        val METHOD_NAME = "SendSimpleSMS2"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        //Use this to add parameters
        request.addProperty("from", from)
        request.addProperty("to", to)
        request.addProperty("text", text)
        request.addProperty("isflash", isFlash.toString())

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(SEND_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun SendByBaseNumber(text: Array<String?>?, to: String?, bodyId: Long): Any? {
        val METHOD_NAME = "SendByBaseNumber"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        val _text = "<string>" + TextUtils.join("</string><string>", text) + "</string>"
        //Use this to add parameters
        request.addProperty("text", _text)
        request.addProperty("to", to)
        request.addProperty("bodyId", bodyId.toString())

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(SEND_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun SendByBaseNumber2(text: String?, to: String?, bodyId: Long): Any? {
        val METHOD_NAME = "SendByBaseNumber2"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        //Use this to add parameters
        request.addProperty("text", text)
        request.addProperty("to", to)
        request.addProperty("bodyId", bodyId.toString())

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(SEND_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun GetCredit(): Any? {
        val METHOD_NAME = "GetCredit"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        //Use this to add parameters
        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(SEND_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun GetDeliveries(recIds: LongArray?): Any? {
        val METHOD_NAME = "GetDeliveries"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        val _recIds =
            "<long>" + TextUtils.join("</long><long>", mutableSetOf<T?>(recIds)) + "</long>"
        //Use this to add parameters
        request.addProperty("recIds", _recIds)

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(SEND_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun GetSmsPrice(irancellCount: Int, mtnCount: Int, from: String?, text: String?): Any? {
        val METHOD_NAME = "GetSmsPrice"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        //Use this to add parameters
        request.addProperty("irancellCount", irancellCount)
        request.addProperty("mtnCount", mtnCount)
        request.addProperty("from", from)
        request.addProperty("text", text)

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(SEND_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun SendSimpleSMS(to: Array<String?>?, from: String?, text: String?, isFlash: Boolean): Any? {
        val METHOD_NAME = "SendSimpleSMS"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        val _to = "<string>" + TextUtils.join("</string><string>", to) + "</string>"
        //Use this to add parameters
        request.addProperty("from", from)
        request.addProperty("to", _to)
        request.addProperty("text", text)
        request.addProperty("isflash", isFlash.toString())

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(SEND_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun SendSms(
        to: String?,
        from: String?,
        text: String?,
        isFlash: Boolean,
        udh: String?,
        recIds: LongArray?,
        status: Base64?
    ): Any? {
        val METHOD_NAME = "SendSms"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        val _recIds =
            "<long>" + TextUtils.join("</long><long>", mutableSetOf<T?>(recIds)) + "</long>"
        //Use this to add parameters
        request.addProperty("from", from)
        request.addProperty("to", to)
        request.addProperty("text", text)
        request.addProperty("isflash", isFlash.toString())
        request.addProperty("udh", udh)
        request.addProperty("recId", _recIds)
        request.addProperty("status", status)

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(SEND_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun getMessages(location: Int, from: String?, index: Int, count: Int): Any? {
        val METHOD_NAME = "getMessages"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        //Use this to add parameters
        request.addProperty("from", from)
        request.addProperty("location", location)
        request.addProperty("index", index)
        request.addProperty("count", count)

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(SEND_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }


    //receive webservice
    fun GetMessagesReceptions(msgId: Int, fromRows: Int): Any? {
        val METHOD_NAME = "GetMessagesReceptions"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        //Use this to add parameters
        request.addProperty("msgId", msgId)
        request.addProperty("fromRows", fromRows)

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(RECEIVE_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun RemoveMessages2(location: Int, msgIds: String?): Any? {
        val METHOD_NAME = "RemoveMessages2"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        //Use this to add parameters
        request.addProperty("location", location)
        request.addProperty("msgIds", msgIds)

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(RECEIVE_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun GetMessagesByDate(
        location: Int,
        from: String?,
        index: Int,
        count: Int,
        dateFrom: Date?,
        dateTo: Date?
    ): Any? {
        val METHOD_NAME = "GetMessagesByDate"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        //Use this to add parameters
        request.addProperty("location", location)
        request.addProperty("from", from)
        request.addProperty("index", index)
        request.addProperty("count", count)
        request.addProperty("dateFrom", dateFrom)
        request.addProperty("dateTo", dateTo)

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(RECEIVE_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun GetUsersMessagesByDate(
        location: Int,
        from: String?,
        index: Int,
        count: Int,
        dateFrom: Date?,
        dateTo: Date?
    ): Any? {
        val METHOD_NAME = "GetUsersMessagesByDate"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        //Use this to add parameters
        request.addProperty("location", location)
        request.addProperty("from", from)
        request.addProperty("index", index)
        request.addProperty("count", count)
        request.addProperty("dateFrom", dateFrom)
        request.addProperty("dateTo", dateTo)

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(RECEIVE_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }


    //users webservice
    fun GetUserNumbers(): Any? {
        val METHOD_NAME = "GetUserNumbers"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        //Use this to add parameters
        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(USERS_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun GetUserTransactions(
        targetUsername: String?,
        creditType: String?,
        keyword: String?,
        dateFrom: Date?,
        dateTo: Date?
    ): Any? {
        val METHOD_NAME = "GetUserTransactions"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        //Use this to add parameters
        request.addProperty("targetUsername", targetUsername)
        request.addProperty("creditType", creditType)
        request.addProperty("keyword", keyword)
        request.addProperty("dateFrom", dateFrom)
        request.addProperty("dateTo", dateTo)

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(USERS_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun GetUsers(): Any? {
        val METHOD_NAME = "GetUsers"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        //Use this to add parameters
        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(USERS_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun HasFilter(text: String?): Any? {
        val METHOD_NAME = "HasFilter"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        //Use this to add parameters
        request.addProperty("text", text)

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(USERS_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun RemoveUser(targetUsername: String?): Any? {
        val METHOD_NAME = "RemoveUser"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        //Use this to add parameters
        request.addProperty("targetUsername", targetUsername)

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(USERS_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun GetProvinces(): Any? {
        val METHOD_NAME = "GetProvinces"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        //Use this to add parameters
        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(USERS_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun GetCities(provinceId: Int): Any? {
        val METHOD_NAME = "GetCities"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        //Use this to add parameters
        request.addProperty("provinceId", provinceId)

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(USERS_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun GetExpireDate(): Any? {
        val METHOD_NAME = "GetExpireDate"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        //Use this to add parameters
        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(USERS_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun AddPayment(
        name: String?,
        family: String?,
        bankName: String?,
        code: String?,
        amount: Double,
        cardNumber: String?
    ): Any? {
        val METHOD_NAME = "AddPayment"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        //Use this to add parameters
        request.addProperty("name", name)
        request.addProperty("family", family)
        request.addProperty("bankName", bankName)
        request.addProperty("code", code)
        request.addProperty("amount", amount)
        request.addProperty("cardNumber", cardNumber)

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(USERS_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun AuthenticateUser(): Any? {
        val METHOD_NAME = "AuthenticateUser"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        //Use this to add parameters
        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(USERS_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun ChangeUserCredit(
        amount: Double,
        description: String?,
        targetUsername: String?,
        GetTax: Boolean
    ): Any? {
        val METHOD_NAME = "ChangeUserCredit"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        //Use this to add parameters
        request.addProperty("targetUsername", targetUsername)
        request.addProperty("description", description)
        request.addProperty("amount", amount)
        request.addProperty("GetTax", GetTax.toString())

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(USERS_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun AuthenticateUser(
        mobileNumber: String?,
        emailAddress: String?,
        targetUsername: String?
    ): Any? {
        val METHOD_NAME = "AuthenticateUser"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        //Use this to add parameters
        request.addProperty("mobileNumber", mobileNumber)
        request.addProperty("emailAddress", emailAddress)
        request.addProperty("targetUsername", targetUsername)

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(USERS_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun GetUserBasePrice(targetUsername: String?): Any? {
        val METHOD_NAME = "GetUserBasePrice"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        //Use this to add parameters
        request.addProperty("targetUsername", targetUsername)

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(USERS_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun GetUserCredit(targetUsername: String?): Any? {
        val METHOD_NAME = "GetUserCredit"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        //Use this to add parameters
        request.addProperty("targetUsername", targetUsername)

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(USERS_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun GetUserDetails(targetUsername: String?): Any? {
        val METHOD_NAME = "GetUserDetails"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        //Use this to add parameters
        request.addProperty("targetUsername", targetUsername)

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(USERS_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun GetUserDetails(
        targetUsername: String?,
        creditType: String?,
        dateFrom: Date?,
        dateTo: Date?,
        keyword: String?
    ): Any? {
        val METHOD_NAME = "GetUserDetails"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        //Use this to add parameters
        request.addProperty("targetUsername", targetUsername)
        request.addProperty("creditType", creditType)
        request.addProperty("dateFrom", dateFrom)
        request.addProperty("dateTo", dateTo)
        request.addProperty("keyword", keyword)


        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(USERS_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }


    //contacts webservice
    fun AddGroup(groupName: String?, Descriptions: String?, showToChilds: Boolean): Any? {
        val METHOD_NAME = "AddGroup"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        //Use this to add parameters
        request.addProperty("groupName", groupName)
        request.addProperty("Descriptions", Descriptions)
        request.addProperty("showToChilds", showToChilds.toString())

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(CONTACTS_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun CheckMobileExistInContact(mobileNumber: String?): Any? {
        val METHOD_NAME = "CheckMobileExistInContact"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        //Use this to add parameters
        request.addProperty("mobileNumber", mobileNumber)

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(CONTACTS_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun GetContacts(groupId: Int, keyword: String?, from: Int, count: Int): Any? {
        val METHOD_NAME = "GetContacts"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        //Use this to add parameters
        request.addProperty("from", from)
        request.addProperty("groupId", groupId)
        request.addProperty("keyword", keyword)
        request.addProperty("count", count)

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(CONTACTS_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun GetGroups(): Any? {
        val METHOD_NAME = "GetGroups"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        //Use this to add parameters
        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(CONTACTS_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun RemoveContact(mobilenumber: String?): Any? {
        val METHOD_NAME = "RemoveContact"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        //Use this to add parameters
        request.addProperty("mobilenumber", mobilenumber)

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(CONTACTS_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun GetContactEvents(contactId: Int): Any? {
        val METHOD_NAME = "GetContactEvents"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        //Use this to add parameters
        request.addProperty("contactId", contactId)

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(CONTACTS_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }


    //actions webservice
    fun GetBranchs(owner: Int): Any? {
        val METHOD_NAME = "GetBranchs"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        //Use this to add parameters
        request.addProperty("owner", owner)

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(ACTIONS_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun AddBranch(owner: Int, branchName: String?): Any? {
        val METHOD_NAME = "AddBranch"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        //Use this to add parameters
        request.addProperty("owner", owner)
        request.addProperty("branchName", branchName)

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(ACTIONS_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun AddNumber(branchId: Int, mobileNumbers: Array<String?>?): Any? {
        val METHOD_NAME = "AddNumber"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        val _numbers = "<string>" + TextUtils.join("</string><string>", mobileNumbers) + "</string>"
        //Use this to add parameters
        request.addProperty("branchId", branchId)
        request.addProperty("mobileNumbers", _numbers)

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(ACTIONS_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun RemoveBranch(branchId: Int): Any? {
        val METHOD_NAME = "RemoveBranch"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        //Use this to add parameters
        request.addProperty("branchId", branchId)

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(ACTIONS_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun AddBulk(
        from: String?, branch: Int, bulkType: Byte?, title: String?, message: String?,
        rangeFrom: String?, rangeTo: String?, DateToSend: Date?, requestCount: Int, rowFrom: Int
    ): Any? {
        val METHOD_NAME = "AddBulk"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        //Use this to add parameters
        request.addProperty("from", from)
        request.addProperty("branch", branch)
        request.addProperty("bulkType", bulkType)
        request.addProperty("title", title)
        request.addProperty("message", message)
        request.addProperty("rangeFrom", rangeFrom)
        request.addProperty("rangeTo", rangeTo)
        request.addProperty("DateToSend", DateToSend)
        request.addProperty("requestCount", requestCount)
        request.addProperty("rowFrom", rowFrom)

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(ACTIONS_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun GetBulkCount(branch: Int, rangeFrom: String?, rangeTo: String?): Any? {
        val METHOD_NAME = "GetBulkCount"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        //Use this to add parameters
        request.addProperty("branch", branch)
        request.addProperty("rangeFrom", rangeFrom)
        request.addProperty("rangeTo", rangeTo)

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(ACTIONS_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun GetBulkReceptions(bulkId: Int, fromRows: Int): Any? {
        val METHOD_NAME = "GetBulkReceptions"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        //Use this to add parameters
        request.addProperty("bulkId", bulkId)
        request.addProperty("fromRows", fromRows)

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(ACTIONS_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun GetBulkStatus(bulkId: Int, sent: Int, failed: Int, status: Byte): Any? {
        val METHOD_NAME = "GetBulkStatus"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        //Use this to add parameters
        request.addProperty("bulkId", bulkId)
        request.addProperty("sent", sent)
        request.addProperty("failed", failed)
        request.addProperty("status", status)

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(ACTIONS_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun GetTodaySent(): Any? {
        val METHOD_NAME = "GetTodaySent"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        //Use this to add parameters
        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(ACTIONS_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun GetTotalSent(): Any? {
        val METHOD_NAME = "GetTotalSent"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        //Use this to add parameters
        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(ACTIONS_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun RemoveBulk(bulkId: Int): Any? {
        val METHOD_NAME = "RemoveBulk"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        //Use this to add parameters
        request.addProperty("bulkId", bulkId)

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(ACTIONS_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun SendMultipleSMS(
        to: Array<String?>?, from: String?, text: Array<String?>?, isflash: Boolean, udh: String?,
        recIds: LongArray?
    ): Any? {
        val METHOD_NAME = "SendMultipleSMS"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        val _to = "<string>" + TextUtils.join("</string><string>", to) + "</string>"
        val _text = "<string>" + TextUtils.join("</string><string>", text) + "</string>"
        val _recIds =
            "<long>" + TextUtils.join("</long><long>", mutableSetOf<T?>(recIds)) + "</long>"
        //Use this to add parameters
        request.addProperty("to", _to)
        request.addProperty("from", from)
        request.addProperty("text", _text)
        request.addProperty("isflash", isflash.toString())
        request.addProperty("udh", udh)
        request.addProperty("recId", _recIds)

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(ACTIONS_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun UpdateBulkDelivery(bulkId: Int): Any? {
        val METHOD_NAME = "UpdateBulkDelivery"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        //Use this to add parameters
        request.addProperty("bulkId", bulkId)

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(ACTIONS_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }


    //schedule webservice
    fun AddSchedule(
        to: String?, from: String?, text: String?, isFlash: Boolean, scheduleDateTime: Date?,
        period: String?
    ): Any? {
        val METHOD_NAME = "AddSchedule"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        //Use this to add parameters
        request.addProperty("from", from)
        request.addProperty("to", to)
        request.addProperty("text", text)
        request.addProperty("isflash", isFlash.toString())
        request.addProperty("scheduleDateTime", scheduleDateTime)
        request.addProperty("period", period)

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(SCHEDULE_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun AddMultipleSchedule(
        to: Array<String?>?,
        from: String?,
        text: Array<String?>?,
        isFlash: Boolean,
        scheduleDateTime: Array<Date?>?,
        period: String?
    ): Any? {
        val METHOD_NAME = "AddMultipleSchedule"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        val _to = "<string>" + TextUtils.join("</string><string>", to) + "</string>"
        val _text = "<string>" + TextUtils.join("</string><string>", text) + "</string>"
        val _date =
            "<dateTime>" + TextUtils.join("</dateTime><dateTime>", scheduleDateTime) + "</dateTime>"
        //Use this to add parameters
        request.addProperty("from", from)
        request.addProperty("to", _to)
        request.addProperty("text", _text)
        request.addProperty("isflash", isFlash.toString())
        request.addProperty("scheduleDateTime", _date)
        request.addProperty("period", period)

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(SCHEDULE_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun AddNewUsance(
        to: String?, from: String?, text: String?, isFlash: Boolean, countrepeat: Int,
        scheduleEndDateTime: Date?, periodType: String?
    ): Any? {
        val METHOD_NAME = "AddNewUsance"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        //Use this to add parameters
        request.addProperty("from", from)
        request.addProperty("to", to)
        request.addProperty("text", text)
        request.addProperty("isflash", isFlash.toString())
        request.addProperty("countrepeat", countrepeat)
        request.addProperty("scheduleEndDateTime", scheduleEndDateTime)
        request.addProperty("periodType", periodType)

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(SCHEDULE_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun GetScheduleStatus(scheduleId: Int): Any? {
        val METHOD_NAME = "GetScheduleStatus"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        //Use this to add parameters
        request.addProperty("scheduleId", scheduleId)

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(SCHEDULE_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun RemoveSchedule(scheduleId: Int): Any? {
        val METHOD_NAME = "RemoveSchedule"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        //Use this to add parameters
        request.addProperty("scheduleId", scheduleId)

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(SCHEDULE_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }


    //voice webservice
    fun GetSendSMSWithSpeechTextStatus(recId: Long): Any? {
        val METHOD_NAME = "GetSendSMSWithSpeechTextStatus"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        //Use this to add parameters
        request.addProperty("recId", recId)

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(VOICE_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun SendBulkSpeechText(
        title: String?,
        body: String?,
        receivers: String?,
        DateToSend: String?,
        repeatCount: Int
    ): Any? {
        val METHOD_NAME = "SendBulkSpeechText"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        //Use this to add parameters
        request.addProperty("title", title)
        request.addProperty("body", body)
        request.addProperty("receivers", receivers)
        request.addProperty("DateToSend", DateToSend)
        request.addProperty("repeatCount", repeatCount)

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(VOICE_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun SendBulkVoiceSMS(
        title: String?,
        voiceFileId: Int,
        receivers: String?,
        DateToSend: String?,
        repeatCount: Int
    ): Any? {
        val METHOD_NAME = "SendBulkVoiceSMS"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        //Use this to add parameters
        request.addProperty("title", title)
        request.addProperty("voiceFileId", voiceFileId)
        request.addProperty("receivers", receivers)
        request.addProperty("DateToSend", DateToSend)
        request.addProperty("repeatCount", repeatCount)

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(VOICE_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun SendSMSWithSpeechText(
        smsBody: String?,
        speechBody: String?,
        from: String?,
        to: String?
    ): Any? {
        val METHOD_NAME = "SendSMSWithSpeechText"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        //Use this to add parameters
        request.addProperty("from", from)
        request.addProperty("to", to)
        request.addProperty("smsBody", smsBody)
        request.addProperty("speechBody", speechBody)

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(VOICE_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun SendSMSWithSpeechTextBySchduleDate(
        smsBody: String?, speechBody: String?, from: String?, to: String?,
        scheduleDate: Date?
    ): Any? {
        val METHOD_NAME = "SendSMSWithSpeechTextBySchduleDate"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        //Use this to add parameters
        request.addProperty("from", from)
        request.addProperty("to", to)
        request.addProperty("smsBody", smsBody)
        request.addProperty("speechBody", speechBody)
        request.addProperty("scheduleDate", scheduleDate)

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(VOICE_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun UploadVoiceFile(title: String?, base64StringFile: String?): Any? {
        val METHOD_NAME = "UploadVoiceFile"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        //Use this to add parameters
        request.addProperty("title", title)
        request.addProperty("base64StringFile", base64StringFile)

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(VOICE_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }


    // v2
    fun SendByBaseNumber3(text: String?, to: String?): Any? {
        val METHOD_NAME = "SendByBaseNumber3"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        request.addProperty("text", text)
        request.addProperty("to", to)

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(SEND_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun SendByBaseNumber4(text: String?, to: String?, bodyId: Int, smsPrice: Double): Any? {
        val METHOD_NAME = "SendByBaseNumber4"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        request.addProperty("text", text)
        request.addProperty("to", to)
        request.addProperty("bodyId", bodyId.toString())
        request.addProperty("smsPrice", smsPrice.toString())

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(SEND_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun SendOtp2(to: String?, from: String?, code: String?): Any? {
        val METHOD_NAME = "SendOtp2"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        request.addProperty("to", to)
        request.addProperty("from", from)
        request.addProperty("code", code)

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(SEND_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun SendSms2(
        to: Array<String?>?,
        from: String?,
        text: String?,
        isflash: Boolean,
        udh: String?
    ): Any? {
        val METHOD_NAME = "SendSms2"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        val _to = "<string>" + TextUtils.join("</string><string>", to) + "</string>"
        //Use this to add parameters
        request.addProperty("to", _to)
        request.addProperty("from", from)
        request.addProperty("text", text)
        request.addProperty("udh", udh)
        request.addProperty("isflash", isflash.toString())

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(SEND_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun AddContact2(
        groupIds: String?,
        firstname: String?,
        lastname: String?,
        gender: String?,
        corporation: String?,
        mobilenumber: String?
    ): Any? {
        val METHOD_NAME = "AddContact2"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        request.addProperty("groupIds", groupIds)
        request.addProperty("firstname", firstname)
        request.addProperty("lastname", lastname)
        request.addProperty("gender", gender)
        request.addProperty("corporation", corporation)
        request.addProperty("mobilenumber", mobilenumber)

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(CONTACTS_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun AddContactEvents(
        contactId: Int,
        eventName: String?,
        eventType: String?,
        eventDate: String?
    ): Any? {
        val METHOD_NAME = "AddContactEvents"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        request.addProperty("eventName", eventName)
        request.addProperty("eventType", eventType)
        request.addProperty("eventDate", eventDate)
        request.addProperty("contactId", contactId.toString())

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(CONTACTS_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun ChangeContact2(
        contactId: Int,
        mobilenumber: String?,
        firstname: String?,
        lastname: String?,
        nickname: String?,
        corporation: String?,
        phone: String?,
        fax: String?,
        email: String?,
        gender: String?,
        province: Int,
        city: Int,
        address: String?,
        postalCode: String?,
        descriptions: String?,
        contactStatus: Int,
        birthdate: String?
    ): Any? {
        val METHOD_NAME = "ChangeContact2"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        request.addProperty("mobilenumber", mobilenumber)
        request.addProperty("firstname", firstname)
        request.addProperty("lastname", lastname)
        request.addProperty("nickname", nickname)
        request.addProperty("corporation", corporation)
        request.addProperty("phone", phone)
        request.addProperty("fax", fax)
        request.addProperty("email", email)
        request.addProperty("gender", gender)
        request.addProperty("address", address)
        request.addProperty("postalCode", postalCode)
        request.addProperty("descriptions", descriptions)
        request.addProperty("birthdate", birthdate)
        request.addProperty("contactId", contactId.toString())
        request.addProperty("province", province.toString())
        request.addProperty("city", city.toString())
        request.addProperty("contactStatus", contactStatus.toString())

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(CONTACTS_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun ChangeGroup(
        groupId: Int,
        groupName: String?,
        Descriptions: String?,
        showToChilds: Boolean,
        groupStatus: String?
    ): Any? {
        val METHOD_NAME = "ChangeGroup"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        request.addProperty("groupName", groupName)
        request.addProperty("Descriptions", Descriptions)
        request.addProperty("groupStatus", groupStatus)
        request.addProperty("groupId", groupId.toString())
        request.addProperty("showToChilds", showToChilds.toString())

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(CONTACTS_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun RemoveContact2(contactId: Int, groupId: Int): Any? {
        val METHOD_NAME = "RemoveContact2"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        request.addProperty("contactId", contactId.toString())
        request.addProperty("groupId", groupId.toString())

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(CONTACTS_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun RemoveGroup(groupId: Int): Any? {
        val METHOD_NAME = "RemoveGroup"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        request.addProperty("groupId", groupId.toString())

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(CONTACTS_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun GetOutBoxCount(): Any? {
        val METHOD_NAME = "GetOutBoxCount"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(RECEIVE_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun GetMultipleSMS3Deliveries(ids: LongArray?): Any? {
        val METHOD_NAME = "GetMultipleSMS3Deliveries"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        val _ids = "<long>" + TextUtils.join("</long><long>", ids) + "</long>"
        request.addProperty("Id", _ids)

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(ACTIONS_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun GetSendBulk(): Any? {
        val METHOD_NAME = "GetSendBulk"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(ACTIONS_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun AddNewUsance(
        to: String?,
        from: String?,
        text: String?,
        isflash: Boolean,
        scheduleStartDateTime: String?,
        countrepeat: Int,
        scheduleEndDateTime: String?,
        periodType: String?
    ): Any? {
        val METHOD_NAME = "AddNewUsance"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        request.addProperty("scheduleStartDateTime", scheduleStartDateTime)
        request.addProperty("scheduleEndDateTime", scheduleEndDateTime)
        request.addProperty("periodType", periodType)
        request.addProperty("to", to)
        request.addProperty("from", from)
        request.addProperty("text", text)
        request.addProperty("countrepeat", countrepeat.toString())
        request.addProperty("isflash", isflash.toString())

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(SCHEDULE_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun AddScheduleSendByBaseNumber2(
        text: String?,
        to: String?,
        bodyId: Int,
        scheduleDate: String?
    ): Any? {
        val METHOD_NAME = "AddScheduleSendByBaseNumber2"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        request.addProperty("scheduleDate", scheduleDate)
        request.addProperty("text", text)
        request.addProperty("to", to)
        request.addProperty("bodyId", bodyId.toString())

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(SCHEDULE_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun GetScheduleDetails(scheduleId: Int): Any? {
        val METHOD_NAME = "GetScheduleDetails"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        request.addProperty("scheduleId", scheduleId.toString())

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(SCHEDULE_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun RemoveScheduleList(scheduleIdList: IntArray?): Any? {
        val METHOD_NAME = "RemoveScheduleList"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        val ids = "<int>" + TextUtils.join("</int><int>", scheduleIdList) + "</int>"
        request.addProperty("scheduleIdList", ids)

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(SCHEDULE_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun GetSendSpeechTextStatus(recId: Long): Any? {
        val METHOD_NAME = "GetSendSpeechTextStatus"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        request.addProperty("recId", recId.toString())

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(VOICE_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun GetSendSpeechTextStatuses(recIds: LongArray?): Any? {
        val METHOD_NAME = "GetSendSpeechTextStatuses"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        val ids = "<long>" + TextUtils.join("</long><long>", recIds) + "</long>"
        request.addProperty("recIds", ids)

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(VOICE_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun SendSpeechText(text: String?, to: String?): Any? {
        val METHOD_NAME = "SendSpeechText"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        request.addProperty("text", text)
        request.addProperty("to", to)

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(VOICE_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun SendVoiceOtp(code: String?, to: String?): Any? {
        val METHOD_NAME = "SendVoiceOtp"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        request.addProperty("to", to)
        request.addProperty("code", code)

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(VOICE_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun AddNumberBulk(
        from: String?,
        title: String?,
        message: String?,
        receivers: String?,
        DateToSend: String?
    ): Any? {
        val METHOD_NAME = "AddNumberBulk"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        request.addProperty("from", from)
        request.addProperty("title", title)
        request.addProperty("message", message)
        request.addProperty("DateToSend", DateToSend)

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(NEWBULKS_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun AddNumberBulk2(to: Array<String?>?, from: String?, body: String?): Any? {
        val METHOD_NAME = "AddNumberBulk2"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        val _to = "<string>" + TextUtils.join("</string><string>", to) + "</string>"
        //Use this to add parameters
        request.addProperty("body", body)
        request.addProperty("from", from)
        request.addProperty("to", _to)

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(NEWBULKS_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun GetBulkDeliveries(recIds: LongArray?): Any? {
        val METHOD_NAME = "GetBulkDeliveries"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        val _recIds = "<long>" + TextUtils.join("</long><long>", recIds) + "</long>"
        //Use this to add parameters
        request.addProperty("recIds", _recIds)

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(NEWBULKS_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun GetBulkDeliveries2(recId: String?): Any? {
        val METHOD_NAME = "GetBulkDeliveries2"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        request.addProperty("recId", recId)

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(NEWBULKS_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun GetBulkDetails(bulkdId: Int): Any? {
        val METHOD_NAME = "GetBulkDetails"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        request.addProperty("bulkdId", bulkdId.toString())

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(NEWBULKS_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun SendSmsToContact(
        message: String?,
        title: String?,
        from: String?,
        groupId: String?,
        dateToSend: String?
    ): Any? {
        val METHOD_NAME = "SendSmsToContact"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        request.addProperty("message", message)
        request.addProperty("title", title)
        request.addProperty("from", from)
        request.addProperty("groupId", groupId)
        request.addProperty("dateToSend", dateToSend)


        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(NEWBULKS_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun GetSmartSMSDeliveries(ids: LongArray?): Any? {
        val METHOD_NAME = "GetSmartSMSDeliveries"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        val _ids = "<long>" + TextUtils.join("</long><long>", ids) + "</long>"
        //Use this to add parameters
        request.addProperty("Id", _ids)

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(SMART_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun GetSmartSMSDetails(id: Long): Any? {
        val METHOD_NAME = "GetSmartSMSDetails"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        request.addProperty("Id", id.toString())

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(SMART_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun SendMultipleSmartSMS(
        text: Array<String?>?,
        to: Array<String?>?,
        from: String?,
        fromSupportOne: String?,
        fromSupportTwo: String?
    ): Any? {
        val METHOD_NAME = "SendMultipleSmartSMS"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        val _text = "<string>" + TextUtils.join("</string><string>", text) + "</string>"
        val _to = "<string>" + TextUtils.join("</string><string>", to) + "</string>"
        //Use this to add parameters
        request.addProperty("from", from)
        request.addProperty("fromSupportOne", fromSupportOne)
        request.addProperty("fromSupportTwo", fromSupportTwo)
        request.addProperty("text", _text)
        request.addProperty("to", _to)

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(SMART_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun SendSmartSMS(
        text: String?,
        to: String?,
        from: String?,
        fromSupportOne: String?,
        fromSupportTwo: String?
    ): Any? {
        val METHOD_NAME = "SendSmartSMS"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        request.addProperty("from", from)
        request.addProperty("fromSupportOne", fromSupportOne)
        request.addProperty("fromSupportTwo", fromSupportTwo)
        request.addProperty("text", text)
        request.addProperty("to", to)

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(SMART_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun AddBlackList(number: String?, _type: Int): Any? {
        val METHOD_NAME = "AddBlackList"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        request.addProperty("number", number)
        request.addProperty("type", _type.toString())

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(BLACKLIST_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun AddMobile(
        listId: Int,
        _type: Int,
        mobileNumbers: Array<String?>?,
        addBySms: Boolean
    ): Any? {
        val METHOD_NAME = "AddMobile"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        val _numbers = "<string>" + TextUtils.join("</string><string>", mobileNumbers) + "</string>"
        //Use this to add parameters
        request.addProperty("mobileNumbers", _numbers)
        request.addProperty("listId", listId.toString())
        request.addProperty("type", _type.toString())
        request.addProperty("addBySms", addBySms.toString())

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(BLACKLIST_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun GetBlackLists(): Any? {
        val METHOD_NAME = "GetBlackLists"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(BLACKLIST_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun GetEnExpireDate(): Any? {
        val METHOD_NAME = "GetEnExpireDate"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(USERS_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    fun GetUserCredit2(): Any? {
        val METHOD_NAME = "GetUserCredit2"
        val request: SoapObject = SoapObject(NAMESPACE, METHOD_NAME)

        val SOAP_ACTION: String = NAMESPACE + METHOD_NAME
        val response: SoapObject? = getXMLResult(USERS_URL, SOAP_ACTION, request)

        return if (response == null) null else response.getProperty(0)
    }

    companion object {
        private const val NAMESPACE = "http://tempuri.org/"
        private const val SEND_URL = "http://api.payamak-panel.com/post/send.asmx"
        private const val RECEIVE_URL = "http://api.payamak-panel.com/post/receive.asmx"
        private const val USERS_URL = "http://api.payamak-panel.com/post/Users.asmx"
        private const val CONTACTS_URL = "http://api.payamak-panel.com/post/contacts.asmx"
        private const val ACTIONS_URL = "http://api.payamak-panel.com/post/actions.asmx"
        private const val SCHEDULE_URL = "http://api.payamak-panel.com/post/Schedule.asmx"
        private const val VOICE_URL = "http://api.payamak-panel.com/post/Voice.asmx"
        private const val NEWBULKS_URL = "https://api.payamak-panel.com/post/newbulks.asmx"
        private const val SMART_URL = "https://api.payamak-panel.com/post/Smartsms.asmx"
        private const val BLACKLIST_URL = "https://api.payamak-panel.com/post/blacklist.asmx"

        private const val TAG = "melipayamak"


        @Throws(XmlPullParserException::class, IOException::class)
        private fun getServiceResult(
            strURL: String?,
            strSoapAction: String?,
            request: SoapObject?
        ): SoapObject? {
            // Create envelope
            //Declare the version of the SOAP request


            val envelope: SoapSerializationEnvelope = SoapSerializationEnvelope(SoapEnvelope.VER11)
            envelope.dotNet = true

            // Set output SOAP object
            envelope.setOutputSoapObject(request)

            // Create HTTP call object
            val androidHttpTransport: HttpTransportSE = HttpTransportSE(strURL)
            androidHttpTransport.debug = true

            val response: SoapObject?

            // StringBuffer result = null;
            System.setProperty("http.keepAlive", "false")

            try {
                // Invoke web service
                androidHttpTransport.call(strSoapAction, envelope)

                // Get the response
                response = envelope.bodyIn as SoapObject?
                if (response != null) Log.d(TAG, response.toString())
            } catch (e: SoapFault) {
                Log.e(TAG, "SoapFaultException")
                throw e
            } catch (e: HttpResponseException) {
                Log.e(TAG, "HttpResponseException")
                throw e
            } catch (e: XmlPullParserException) {
                Log.e(TAG, "XmlPullParserException")
                throw e
            } catch (e: IOException) {
                Log.e(TAG, "IOException")
                throw e
            }
            return response
        }
    }


}