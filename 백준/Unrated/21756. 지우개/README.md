# [Unrated] 지우개 - 21756 

[문제 링크](https://acmicpc.net/problem/21756) 

### 성능 요약

메모리: 14656 KB, 시간: 101 ms, 언어: Java 11, 점수: 100점

### 분류

분류 없음

### 제출 일자

2026년 12월 29일 12:16:16

### 문제 설명

<p>$N$개의 칸에 $1$ 부터 $N$ 까지의 수들이 왼쪽부터 순서대로 저장되어 있다. 또, 각 칸은 왼쪽부터 $1$ 부터 $N$까지 순서대로 번호가 붙어 있다. 즉, 처음에는 각 칸의 번호와 각 칸에 저장된 수가 같다.</p>

<p>아래 그림은 $N = 7$일 때의 예이다.</p>

<p style="text-align: center;"><img alt="" src="https://upload.acmicpc.net/1587dd00-130c-42a0-af6e-68b3b484a1b8/-/preview/" style="width: 361px; height: 90px;"></p>

<p>다음 작업을 수가 정확히 하나가 남을 때 까지 반복한다.</p>

<p>(A) 홀수번 칸의 수들을 모두 지운다 (B) 남은 수들을 왼쪽으로 모은다.</p>

<p>제일 첫 작업의 (A) 단계가 끝나면 칸들의 상태는 다음과 같을 것이다.</p>

<p style="text-align: center;"><img alt="" src="https://upload.acmicpc.net/1bedbcf7-ee56-4bb0-a83b-d6abbb34ae46/-/preview/" style="width: 361px; height: 90px;"></p>

<p>(B) 단계가 끝나면 다음과 같을 것이다.</p>

<p style="text-align: center;"><img alt="" src="https://upload.acmicpc.net/7f311585-5dd0-4033-ada3-5fb9aa0df18b/-/preview/" style="width: 361px; height: 90px;"></p>

<p>두번째 작업이 진행되면 칸들은 아래 두 그림과 같이 바뀔 것이다.</p>

<p style="text-align: center;"><img alt="" src="https://upload.acmicpc.net/e070dc76-59fc-4fa6-a0b3-bf310f78dccd/-/preview/" style="width: 361px; height: 90px;"></p>

<p style="text-align: center;"><img alt="" src="https://upload.acmicpc.net/e7c0cbf8-ab7d-4b7c-bdac-28b433c83c95/-/preview/" style="width: 361px; height: 90px;"></p>

<p>이제 수가 하나 남았으므로 작업은 더 이상 진행되지 않는다.</p>

<p>$N$을 입력으로 받아 위와 같이 작업을 진행했을 때 마지막으로 남는 수를 계산하는 프로그램을 작성하라.</p>

### 입력 

 <p>첫 번째 줄에 정수 $N$이 주어진다.</p>

### 출력 

 <p>마지막으로 남는 수를 한 줄에 출력한다.</p>

### 서브태스크

<div class="table-responsive"><table class="table table-bordered td-middle subtask-table" style="width: 100%;"><thead><tr><th style="width: 5%;">번호</th><th style="width: 5%;">배점</th><th style="width: 90%;">제한</th></tr></thead><tbody><tr data-subtask-id="1"><td>1</td><td>5</td><td class="subtask-body"><p>입출력 예제만이 주어짐.</p>
</td></tr><tr data-subtask-id="2"><td>2</td><td>15</td><td class="subtask-body"><p>$N \le 8$</p>
</td></tr><tr data-subtask-id="3"><td>3</td><td>30</td><td class="subtask-body"><p>$N$은 1, 2, 4, 8, 16, 32, 64 중 하나이다. 즉, $N$은 1이거나, 2이거나, 2를 여러 번 곱한 수 중 하나이다.</p>
</td></tr><tr data-subtask-id="4"><td>4</td><td>50</td><td class="subtask-body"><p>&nbsp;추가 제약 조건 없음</p>
</td></tr></tbody></table></div>

