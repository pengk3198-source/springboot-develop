const deleteBtn = document.querySelector('#deleteBtn');

if (deleteBtn) {
    deleteBtn.addEventListener('click', () => {

        const blogId = document.querySelector('#articleId').value;

        // 삭제 확인
        if (!confirm('정말 삭제하시겠습니까?')) {
            return;
        }

        fetch('/api/articles/' + blogId, {
            method: 'DELETE'
        }).then(response => {
            if (response.ok) {
                alert('삭제가 완료되었습니다.');
                location.replace('/articles');
            } else {
                alert('삭제 실패: ' + response.status);
            }
        });
    });
}
const modifyBtn = document.querySelector('#modify-btn');

if (modifyBtn) {
    modifyBtn.addEventListener('click', () => {

        const id = document.querySelector('#article-id').value;

        fetch('/api/articles/' + id, {
            method: 'PUT',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify({
                title: document.querySelector('#title').value,
                content: document.querySelector('#content').value
            })
        }).then(response => {
            if (response.ok) {
                alert('수정이 완료되었습니다.');
                location.replace('/articles/' + id);
            } else {
                alert('수정 실패: ' + response.status);
            }
        });
    });
}
const createBtn = document.querySelector('#create-btn');

if (createBtn) {
    createBtn.addEventListener('click', () => {

        fetch('/api/articles', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify({
                title: document.querySelector('#title').value,
                content: document.querySelector('#content').value
            })
        }).then(response => {
            if (response.ok) {
                alert('등록이 완료되었습니다.');
                location.replace('/articles');
            } else {
                alert('등록 실패: ' + response.status);
            }
        });
    });
}