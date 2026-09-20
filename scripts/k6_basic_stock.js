import http from 'k6/http';

export const options = {
  vus: 100,
  iterations: 500,
};

export default function () {
  http.post('http://localhost:8080/basic/stock');
}
