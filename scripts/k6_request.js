import http from 'k6/http';

export const options = {
  vus: 100,
  iterations: 100,
};

export default function () {
  http.post('http://localhost:8080/variable/stock');
}
