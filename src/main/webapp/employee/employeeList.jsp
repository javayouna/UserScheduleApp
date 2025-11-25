<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<meta charset="UTF-8">

<h2>사원 목록</h2>

<table border="1">
	<tr>
		<th>사원번호</th>
		<th>성명</th>
		<th>부서</th>
		<th>근태구분</th>
		<th>수정</th>
		<th>시작일시</th>
		<th>종료일시</th>
		<th>시수</th>
		<th>목적</th>
		<th>출근</th>
		<th>퇴근</th>	
	</tr>
	<c:forEach var="e" items="${list}">
<tr>
    <td>${e.empNo}</td>
    <td>${e.empName}</td> 
    <td>${e.dept}</td>
    <td>${e.workKind}</td>
   
    <td><button onclick="openEditPopup('${e.attId}')">수정</button> </td>
    <td>${e.startTime}</td>
    <td>${e.endTime}</td>
    <td>${e.workHours}</td>
     <td>${e.workKindPurpose}</td>

	  <td >
	    <c:choose>
	        <c:when test="${empty e.clockIn}">
	            미등록
	        </c:when>
	        <c:otherwise>
	            ${e.clockIn}
	        </c:otherwise>
	    </c:choose>
	</td>
	
	<td>
	    <c:choose>
	        <c:when test="${empty e.clockOut}">
	            <button onclick="saveClockOut('${e.attId}')">퇴근 입력</button>
	        </c:when>
	        <c:otherwise>
	           <button onclick="saveClockOut('${e.attId}')">${e.clockOut}</button>
	        </c:otherwise>
	    </c:choose>
	</td>

</tr>
</c:forEach>
</table>



<!-- 수정 -->
<div id="editModal" style="display:none; position:fixed; top:0; left:0; width:100%; height:100%; 
    background:rgba(0,0,0,0.6); justify-content:center; align-items:center;">
    <div style="background:white; padding:20px; border-radius:5px; width:380px;">
        <h3>근태 수정</h3>
        <form id="editForm">
            <input type="hidden" name="attId" id="attId">
            시수: <input type="text" id="workHours" name="workHours"  oninput="this.value = this.value.replace(/[^0-9.]/g,'');"><br><br>
            목적: <input type="text" id="workKindPurpose" name="workKindPurpose"><br><br>
            출근: <input type="text" id="clockIn" name="clockIn" readonly placeholder="출근시간은 수정 불가합니다."><br><br>
            퇴근: <input type="text" id="clockOut" name="clockOut" readonly onclick="setClockOutNow()"><br><br>

            <button type="button" onclick="updateAttendance()">저장</button>
            <button type="button" onclick="closeModal()">닫기</button>
        </form>
    </div>
</div>

<script>

//퇴근 입력
function saveClockOut(attId) {
	
    // 현재 시각 HH:mm 형식
    let now = new Date();
    let hh = String(now.getHours()).padStart(2, '0');
    let mm = String(now.getMinutes()).padStart(2, '0');
    let timeStr = hh + ":" + mm;

    
    if (confirm("퇴근 시간을 현재 시간으로 변경하시겠습니까?")) {
	    
	    fetch('updateClockOut', {
	        method: 'POST',
	        headers: { 'Content-Type': 'application/x-www-form-urlencoded' },
	        body: 'attId=' + attId + '&clockOut=' + timeStr
	    })
	    .then(r => r.text())
	    .then(res => {
	        if (res === 'success') {
	            alert("퇴근 시간 등록 완료: " + timeStr);
	            location.reload();
	        } else {
	            alert("등록 실패");
	        }
	    });
 
    } else {

        alert("취소했습니다.");
    }
}

//수정 팝업
function openEditPopup(attId) {

	    fetch("getAttendance?attId=" + attId)
	        .then(resp => resp.json())
	        .then(data => {
	            // 값 세팅
	            document.getElementById("attId").value = data.attId;
	            document.getElementById("workHours").value = data.workHours  || "";
	            document.getElementById("workKindPurpose").value = data.workKindPurpose  || "";
	            document.getElementById("clockIn").value = data.clockIn  || "";
	            document.getElementById("clockOut").value = data.clockOut  || "";
	            document.getElementById("editModal").style.display = "flex";
	        });

    
}
//팝업 닫기
function closeModal() {
    document.getElementById("editModal").style.display = "none";
}

//업데이트
function updateAttendance() {
   const form = document.getElementById("editForm");
   // const formData = new FormData(form);
   const data = new URLSearchParams(new FormData(form));
   if (confirm("수정하시겠습니까?")) {
	    fetch("updateAttendance", {
	        method: "POST",
	        headers: { 'Content-Type': 'application/x-www-form-urlencoded' },
	        body: data
	    })
	    .then(resp => resp.text())
	    .then(result => {
	        alert(result === "success" ? "수정 완료" : "수정 실패");
	        if(result === "success") location.reload();
	    });
	   
   }
   else{
	   alert("취소했습니다"); 
	   
   }
   
}

//퇴근 현재시간 세팅
function setClockOutNow() {
	  const now = new Date();
	    const hh = String(now.getHours()).padStart(2, '0');
	    const mm = String(now.getMinutes()).padStart(2, '0');
	    const ss = String(now.getSeconds()).padStart(2, '0');
    document.getElementById("clockOut").value = hh + ":" + mm +  ":" + ss;
}


</script>