let stompClient = null;

function connect() {
    const socket = new SockJS('/ws');
    stompClient = Stomp.over(socket);
    stompClient.connect({}, onConnected, onError);
}

function onConnected() {
    stompClient.subscribe('/topic/messages', onMessageReceived);
    document.getElementById('message').focus();
}

function onError(error) {
    console.log('Error: ' + error);
}

function sendMessage() {
    const messageContent = document.getElementById('message').value;
    stompClient.send('/app/chat', {}, JSON.stringify({'content': messageContent}));
}

function onMessageReceived(payload) {
    const message = JSON.parse(payload.body);
    const messageElement = document.createElement('li');
    messageElement.textContent = message.content + ' (' + new Date(message.timestamp) + ')';
    document.getElementById('messages').appendChild(messageElement);
}

connect();